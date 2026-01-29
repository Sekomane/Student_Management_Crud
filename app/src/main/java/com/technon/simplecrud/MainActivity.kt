package com.technon.simplecrud

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private val viewModel: StudentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // INPUT FIELDS
        val etId = findViewById<TextInputEditText>(R.id.etId)
        val etName = findViewById<TextInputEditText>(R.id.etName)

        // RESULT TEXT
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // OBSERVE RESULT MESSAGE
        viewModel.result.observe(this) { message ->
            tvResult.text = message
        }

        // ADD
        findViewById<MaterialButton>(R.id.btnAdd).setOnClickListener {
            viewModel.addStudent(
                etId.text?.toString()?.toIntOrNull(),
                etName.text?.toString()
            )
        }

        // UPDATE
        findViewById<MaterialButton>(R.id.btnUpdate).setOnClickListener {
            viewModel.updateStudent(
                etId.text?.toString()?.toIntOrNull(),
                etName.text?.toString()
            )
        }

        // DELETE
        findViewById<MaterialButton>(R.id.btnDelete).setOnClickListener {
            viewModel.deleteStudent(
                etId.text?.toString()?.toIntOrNull()
            )
        }

        // SEARCH
        findViewById<MaterialButton>(R.id.btnSearch).setOnClickListener {
            viewModel.searchStudent(
                etId.text?.toString()?.toIntOrNull()
            )
        }

        // VIEW ALL
        findViewById<MaterialButton>(R.id.btnViewAll).setOnClickListener {
            viewModel.viewAllStudents()
        }
    }
}
