package com.example.task_manager

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.util.TypedValue
import android.view.MotionEvent
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.task_manager.databinding.ActivityAddTaskBinding

class AddTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTaskBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val priorityOptions = arrayOf("Low", "Medium", "High")

        val adapter = ArrayAdapter<String>(this,
            R.layout.spinner_item,
            R.id.spinner_text,
            priorityOptions)



        binding.spinnerPriority.adapter = adapter

        val calenderDrawable = ContextCompat.getDrawable(this, R.drawable.calendar)
        val sizeInDp = 24
        val sizeInPx = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            sizeInDp.toFloat(),
            resources.displayMetrics
        ).toInt()

        calenderDrawable?.setBounds(0,0,sizeInPx,sizeInPx)
        binding.taskDate.setCompoundDrawablesRelative(null,null,calenderDrawable, null)

        binding.taskDate.setOnTouchListener { v, event ->
            if(event.action == MotionEvent.ACTION_UP) {
                val drawableEnd = binding.taskDate.compoundDrawablesRelative[2]
                if (drawableEnd != null) {
                    val drawableWith = drawableEnd.bounds.width()
                    if (event.rawX >= (binding.taskDate.right - drawableWith - binding.taskDate.paddingEnd)){
                        showDatePicker()
                        return@setOnTouchListener true

                    }
                }
            }
            false

        }

        binding.btnAdd.setOnClickListener{
            val title = binding.taskTitle.text.toString()
            val date = binding.taskDate.text.toString()
            val priority = binding.spinnerPriority.selectedItem.toString()

            if(title.isBlank() || date.isBlank()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                val resultIntent = Intent().apply {
                    putExtra("task_title",title)
                    putExtra("task_date",date)
                    putExtra("task_priority",priority)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePicker = DatePickerDialog(
            this,
            {
                _,year, month, dayOfMonth ->
                val selectedDate = "$dayOfMonth/${month + 1}/$year"
                binding.taskDate.setText(selectedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePicker.show()
    }
}