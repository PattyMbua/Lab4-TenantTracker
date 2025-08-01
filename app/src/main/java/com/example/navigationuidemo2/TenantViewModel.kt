package com.example.navigationuidemo2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map

class TenantViewModel : ViewModel() {

    private val _tenantInfo = MutableLiveData<String>("")
    val tenantInfo: LiveData<String> get() = _tenantInfo

    // Show tenant info in uppercase
    val capitalizedTenantInfo: LiveData<String> = tenantInfo.map {
        it.uppercase()
    }

    private val _tenantCount = MutableLiveData(0)
    val tenantCount: LiveData<Int> get() = _tenantCount

    fun addTenant(name: String, unit: String, rent: String) {
        val newEntry = "Name: $name\nUnit: $unit\nRent: $rent\n\n"
        _tenantInfo.value = (_tenantInfo.value ?: "") + newEntry
        _tenantCount.value = (_tenantCount.value ?: 0) + 1
    }
}
