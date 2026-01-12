package com.brnaime.acitivitylifecycle

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Toast
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import com.brnaime.acitivitylifecycle.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), TestFragment.TestFragmentListener {

    private lateinit var binding: ActivityMainBinding
    private val testFragment = TestFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonExit.setOnClickListener { showDialog() }
        onBackPressedDispatcher.addCallback { showDialog() }
        binding.buttonSave.setOnClickListener { saveMessage() }
        binding.buttonShowFragment.setOnClickListener { showFragment() }
        binding.buttonRemoveFragment.setOnClickListener { removeFragment() }
        binding.textViewMessagePreview.text = savedInstanceState?.getString("savedMessage")
    }

    private fun removeFragment() {
        supportFragmentManager.commit {
            remove(testFragment)
        }
    }

    private fun showFragment() {
        supportFragmentManager.commit {
            add(R.id.fragment_container, testFragment)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val savedViewMessage = binding.textViewMessagePreview.text
        outState.putString("savedMessage",savedViewMessage.toString())
    }

    private fun saveMessage() {
        val userMessage = binding.editTextMessage.text.toString()
        binding.textViewMessagePreview.text = "Your message has been successfully saved! \n\n Message Preview:\n $userMessage"
    }


    private fun showDialog(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Exit")
//            .setMessage("You are about to quit the app. Are you sure you want to exit?")
            .setView(R.layout.dialog_exit)
            .setPositiveButton("Yes"){ dialog, _ ->
                dialog.dismiss()
                finish()
            }
            .setNegativeButton("No", { dialog, _ ->
                dialog.dismiss()
            })
            .setNeutralButton("More Ifo",{ _ , _ ->
                Toast.makeText(this,"Please visit www.developer.android.com for more infos.", Toast.LENGTH_LONG).show()
            })
        val dialog = builder.create()
        dialog.show()
    }

    override fun clearActivityScreen() {
        binding.textViewMessagePreview.text = ""
        binding.editTextMessage.setText("")
        removeFragment()
    }


}