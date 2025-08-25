package com.example.raihan_perangkatmobileb2pert1_2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.raihan_perangkatmobileb2pert1_2.databinding.ActivityMainBinding
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var number: Int=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        setting binding inflate
        binding = ActivityMainBinding.inflate(layoutInflater)

//        setting content dari layar activity: MainActivity
        setContentView(binding.root)

        with(binding){
            txtNumber.text=number.toString()

//            Jika btCount diklik
            btnCount.setOnClickListener {
                number = number+1
                txtNumber.text=number.toString()
            }

            btnToast.setOnClickListener {
                Toast.makeText(this@MainActivity,
                    "Count $number",
                    Toast.LENGTH_SHORT)
                    .show()

            }
        }

    }
}