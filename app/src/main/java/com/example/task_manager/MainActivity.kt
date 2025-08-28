package com.example.task_manager
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.task_manager.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var taskList = mutableListOf<Task>()
    private lateinit var adapter: TaskAdapter

    private val addTaskLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val title = result.data?.getStringExtra("task_title")
            val date = result.data?.getStringExtra("task_date")
            val priority = result.data?.getStringExtra("task_priority")

            if (title != null && date!= null && priority != null){
                val task =Task(title, date, priority)
                taskList.add(task)
                adapter.notifyItemInserted(taskList.size -1)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TaskAdapter(taskList)
        binding.recyclerTasks.adapter = adapter
        binding.recyclerTasks.layoutManager = LinearLayoutManager(this)

        binding.imgAddTask.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            addTaskLauncher.launch(intent)
        }


    }
    //private fun showTask(task: Task) {
      //  binding.recyclerTasks.setText("Task: ${task.title}\nDate: ${task.date}\nPriority: ${task.priority}")
    }
