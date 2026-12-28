package com.example.todolistapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import java.util.*

/**
 * Created by Ebbi on 26/11/2017.
 * Updated by Patrick for Android 12 18/1/2022
 */
class TodoPagerActivity : AppCompatActivity() {
    private var mTodos: List<Todo>? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_todo_pager)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.todo_view_pager)) { view, insets ->
            val statusBarInsets = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            val params = view.layoutParams as ViewGroup.MarginLayoutParams
            params.topMargin = statusBarInsets.top + 16 // Preserve original 16dp margin
            view.layoutParams = params
            insets
        }

        val todoId = intent.getSerializableExtra(EXTRA_TODO_ID, UUID::class.java)
        val mViewPager:ViewPager2 = findViewById(R.id.todo_view_pager)
        mTodos = TodoModel.Companion.get(this)?.todos
        mViewPager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int {
                return mTodos!!.size
            }

            override fun createFragment(position: Int): Fragment {
                val todo = mTodos!![position]
                return TodoFragment.Companion.newInstance(todo.id)
            }
        }
        for (i in mTodos!!.indices) {
            if (mTodos!![i].id == todoId) {
                mViewPager.currentItem = i
                break
            }
        }
    }

    companion object {
        private const val EXTRA_TODO_ID = "todo_id"
        fun newIntent(packageContext: Context?, todoId: UUID?): Intent {
            val intent = Intent(packageContext, TodoPagerActivity::class.java)
            intent.putExtra(EXTRA_TODO_ID, todoId)
            return intent
        }
    }
}