package id.go.bengkaliskab.dpmptsp.suyetno.viewandviewgroup

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.go.bengkaliskab.dpmptsp.suyetno.viewandviewgroup.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}