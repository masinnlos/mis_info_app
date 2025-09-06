package com.example.misinfo.viewModel;

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.misinfo.data.FileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import kotlin.random.Random

class FileViewModel(
    //here the repository being initialized to send the image from fileViewModel to the FileRepository
    private val repository: FileRepository= FileRepository()
): ViewModel() {
    // Expose screen UI state
    private val _inputUIState = MutableStateFlow("")
    private val _inputAnalysisResState = MutableStateFlow(0.00)
    val inputUIState: StateFlow<String> = _inputUIState.asStateFlow()
    val inputAnalysisResState: StateFlow<Double> = _inputAnalysisResState.asStateFlow()


    //this function is exposed to UI and can be used their to upload images from UI
    fun uploadImage(file: File){
        viewModelScope.launch {
            _inputUIState.value = ""
            _inputUIState.value =  repository.uploadImage(file)
            _inputAnalysisResState.value =  Random.nextDouble() * 100
            Log.e("VALUE",_inputUIState.value)
        }
    }


    //This function is used upload text in case the input is raw text
    fun updateText(text: String){
        viewModelScope.launch {
            _inputUIState.value =  text
            _inputAnalysisResState.value =  Random.nextDouble() * 100
        }
    }
}
