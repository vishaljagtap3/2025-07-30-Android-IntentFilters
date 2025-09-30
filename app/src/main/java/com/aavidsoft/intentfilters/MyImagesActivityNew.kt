package com.aavidsoft.intentfilters

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aavidsoft.intentfilters.databinding.MyImagesActivityBinding
import com.aavidsoft.intentfilters.databinding.MyImagesActivityNewBinding

class MyImagesActivityNew : AppCompatActivity() {

    private lateinit var binding: MyImagesActivityNewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MyImagesActivityNewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //val uri = Uri.parse("file://" + intent.getStringExtra("image_path") )
        val uri = intent.data
        binding.img.setImageURI(uri)
    }
}