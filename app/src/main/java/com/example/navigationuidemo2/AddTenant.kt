package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.navigationuidemo2.databinding.AddtenantActivityBinding

class AddTenant : AppCompatActivity() {

    private lateinit var binding: AddtenantActivityBinding
    private val viewModel: TenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Bind the layout XML to this Kotlin class
        binding = DataBindingUtil.setContentView(this, R.layout.addtenant_activity)

        // Allow LiveData to automatically update UI
        binding.lifecycleOwner = this

        // Give the XML access to the ViewModel
        binding.viewModel = viewModel

        // When user clicks "Add Tenant"
        binding.button.setOnClickListener {
            val name = binding.fullName.text.toString()
            val unit = binding.unitNumber.text.toString()
            val rent = binding.fullRent.text.toString()

            // Add to the ViewModel
            viewModel.addTenant(name, unit, rent)

            // Clear the inputs
            binding.fullName.text.clear()
            binding.unitNumber.text.clear()
            binding.fullRent.text.clear()
        }

        // "Back" button returns to the main screen
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
