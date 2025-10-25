package com.example.notesapplication.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.example.notesapplication.R
import com.example.notesapplication.core.AppKey
import com.example.notesapplication.data.local.Pref
import com.example.notesapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var pref: Pref
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        pref = Pref(this )
        AppKey.PREF_NAME
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val navHost:NavHostFragment=
            supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment

        val navGraph = navHost.navController.navInflater.inflate(R.navigation.nav_graph)



        navGraph.setStartDestination(
            if (pref.isOnBoardShown()){
                R.id.mainFragment
            }else{
                R.id.onBoardFragment
            }

        )
        navHost.navController.graph = navGraph

    }
}