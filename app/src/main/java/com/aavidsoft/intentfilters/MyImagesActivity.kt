package com.aavidsoft.intentfilters

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aavidsoft.intentfilters.databinding.MyImagesActivityBinding

class MyImagesActivity : AppCompatActivity() {

    private lateinit var binding: MyImagesActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MyImagesActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //val uri = Uri.parse("file://" + intent.getStringExtra("image_path") )
        val uri = intent.data
        binding.img.setImageURI(uri)
    }
}