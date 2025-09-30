package com.aavidsoft.intentfilters

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.os.StrictMode
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.aavidsoft.intentfilters.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        StrictMode.setVmPolicy(
            StrictMode.VmPolicy.Builder().build()
        )

        binding.edtImagePath.setText(Environment.getExternalStorageDirectory().absolutePath + "/bitcode/flag.png")

        binding.btnViewImage.setOnClickListener {
            //val intent = Intent(this, MyImagesActivity::class.java)

            val intent = Intent("action.media.VIEW")
            intent.action = "action.media.VIEW"
            intent.addCategory("category.EDU")

            //intent.data = Uri.parse("file://${binding.edtImagePath.text.toString()}")
            //intent.putExtra("image_path", binding.edtImagePath.text.toString())

            intent.setDataAndType(
                Uri.parse("file://${binding.edtImagePath.text.toString()}"),
                "image/png"
            )

            startActivity(intent)
        }

        binding.btnViewImageNew.setOnClickListener {
            //val intent = Intent(this, MyImagesActivity::class.java)

            val intent = Intent("action.new.media.VIEW")
            intent.addCategory("category.EDU")
            intent.addCategory("category.EDU")

            intent.putExtra("image_path", binding.edtImagePath.text.toString())

            startActivity(intent)
        }

    }
}