package com.nammaraste.reporter.ui.report

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.material.snackbar.Snackbar
import com.nammaraste.reporter.NammaRasteApp
import com.nammaraste.reporter.databinding.ActivityReportIssueBinding
import com.nammaraste.reporter.util.SessionManager
import java.io.File
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class ReportIssueActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportIssueBinding
    private lateinit var sessionManager: SessionManager
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var cameraExecutor: ExecutorService

    private var imageCapture: ImageCapture? = null
    private var capturedImageUri: Uri? = null
    private var latitude = 0.0
    private var longitude = 0.0
    private var isCameraMode = false

    private val viewModel: ReportViewModel by viewModels {
        ReportViewModelFactory((application as NammaRasteApp).complaintRepository)
    }

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            capturedImageUri = it
            showCapturedImage(it)
        }
    }

    private val cameraPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.CAMERA] == true) startCamera()
        else Snackbar.make(binding.root, "Camera permission denied", Snackbar.LENGTH_SHORT).show()
    }

    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) fetchLocation() else {
            binding.tvLocation.text = "📍 Location unavailable"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportIssueBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        cameraExecutor = Executors.newSingleThreadExecutor()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupButtons()
        fetchLocation()
        observeSubmitState()
    }

    private fun setupButtons() {
        binding.btnTakePhoto.setOnClickListener { requestCameraAndStart() }
        binding.btnGallery.setOnClickListener { galleryLauncher.launch("image/*") }
        binding.btnCapture.setOnClickListener { takePhoto() }
        binding.btnSubmit.setOnClickListener { submitReport() }

        // Make placeholders clickable for intuitive use
        binding.ivPlaceholder.setOnClickListener { requestCameraAndStart() }
        binding.ivPreview.setOnClickListener { requestCameraAndStart() }
    }

    private fun requestCameraAndStart() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        } else {
            cameraPermissionLauncher.launch(arrayOf(Manifest.permission.CAMERA))
        }
    }

    private fun startCamera() {
        isCameraMode = true
        binding.previewView.visibility = View.VISIBLE
        binding.ivPreview.visibility = View.GONE
        binding.btnCapture.visibility = View.VISIBLE
        binding.ivPlaceholder.visibility = View.GONE

        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder().build()
                .also { it.setSurfaceProvider(binding.previewView.surfaceProvider) }
            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()
            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageCapture)
            } catch (e: Exception) {
                Snackbar.make(binding.root, "Camera failed: ${e.message}", Snackbar.LENGTH_SHORT).show()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun takePhoto() {
        val imageCapture = imageCapture ?: return
        val photoFile = File(filesDir.also { File(it, "images").mkdirs() }, "images/${System.currentTimeMillis()}.jpg")
        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        imageCapture.takePicture(outputOptions, cameraExecutor, object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                capturedImageUri = FileProvider.getUriForFile(
                    this@ReportIssueActivity,
                    "${packageName}.fileprovider",
                    photoFile
                )
                runOnUiThread { 
                    showCapturedImage(capturedImageUri!!)
                    Snackbar.make(binding.root, "📸 Photo captured!", Snackbar.LENGTH_SHORT).show()
                }
            }
            override fun onError(exc: ImageCaptureException) {
                runOnUiThread {
                    Snackbar.make(binding.root, "Photo capture failed", Snackbar.LENGTH_SHORT).show()
                }
            }
        })
    }

    private fun showCapturedImage(uri: Uri) {
        isCameraMode = false
        binding.previewView.visibility = View.GONE
        binding.btnCapture.visibility = View.GONE
        binding.ivPreview.visibility = View.VISIBLE
        binding.ivPlaceholder.visibility = View.GONE
        binding.ivPreview.setImageURI(uri)
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            return
        }
        binding.tvLocation.text = "📍 Fetching location..."
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                latitude = location.latitude
                longitude = location.longitude
                binding.tvLocation.text = "📍 ${String.format("%.4f", latitude)}, ${String.format("%.4f", longitude)}"
            } else {
                binding.tvLocation.text = "📍 Location unavailable"
            }
        }
    }

    private fun submitReport() {
        if (capturedImageUri == null) {
            Snackbar.make(binding.root, "Please capture or select an image", Snackbar.LENGTH_SHORT).show()
            return
        }
        val issueType = when (binding.rgIssueType.checkedRadioButtonId) {
            binding.rbPothole.id -> "Pothole"
            binding.rbStreetlight.id -> "Streetlight"
            binding.rbGarbage.id -> "Garbage"
            else -> null
        }
        if (issueType == null) {
            Snackbar.make(binding.root, "Please select an issue type", Snackbar.LENGTH_SHORT).show()
            return
        }
        val description = binding.etDescription.text.toString().takeIf { it.isNotBlank() }
        val userId = sessionManager.getUserId()

        viewModel.submitComplaint(
            imageUri = capturedImageUri.toString(),
            issueType = issueType,
            description = description,
            latitude = latitude,
            longitude = longitude,
            userId = userId
        )
    }

    private fun observeSubmitState() {
        viewModel.submitState.observe(this) { state ->
            when (state) {
                is ReportViewModel.SubmitState.Loading -> binding.progressBar.visibility = View.VISIBLE
                is ReportViewModel.SubmitState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    Snackbar.make(binding.root, "✅ Report submitted! Ticket: ${state.ticketId}", Snackbar.LENGTH_LONG).show()
                    binding.root.postDelayed({ finish() }, 1500)
                }
                is ReportViewModel.SubmitState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }
}
