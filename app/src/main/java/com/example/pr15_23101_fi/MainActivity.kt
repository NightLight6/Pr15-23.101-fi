package com.example.pr15_23101_fi

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var tvWelcomeMessage: TextView
    private lateinit var ivProfileAvatar: ImageView
    private lateinit var rvFeelings: RecyclerView
    private lateinit var ivNavHome: ImageView
    private lateinit var ivNavFeelings: ImageView
    private lateinit var ivNavProfile: ImageView
    private lateinit var prefs: SharedPreferences
    private lateinit var feelingAdapter: FeelingAdapter
    private lateinit var feelingList: MutableList<FeelingItem>

    companion object {
        private const val PREFS_NAME = "MeditationAppPrefs"
        private const val KEY_NICKNAME = "user_nickname"
        private const val KEY_AVATAR_URL = "user_avatar_url"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        tvWelcomeMessage = findViewById(R.id.tv_welcome_message)
        ivProfileAvatar = findViewById(R.id.iv_profile_avatar)
        rvFeelings = findViewById(R.id.rv_feelings)
        ivNavHome = findViewById(R.id.iv_nav_home)
        ivNavFeelings = findViewById(R.id.iv_nav_feelings)
        ivNavProfile = findViewById(R.id.iv_nav_profile)

        loadUserData()

        feelingList = mutableListOf()
        feelingAdapter = FeelingAdapter(feelingList, this)
        rvFeelings.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvFeelings.adapter = feelingAdapter

        loadFeelingsData()

        feelingAdapter.setOnItemClickListener { feelingItem, position ->
            Toast.makeText(this, "Выбрано ощущение: ${feelingItem.title}", Toast.LENGTH_SHORT).show()
        }

        ivNavHome.setOnClickListener {
        }

        ivNavFeelings.setOnClickListener {
            Toast.makeText(this, "Переход на экран ощущений", Toast.LENGTH_SHORT).show()
        }

        ivNavProfile.setOnClickListener {
            val intent = Intent(this@MainActivity, ProfileActivity::class.java)
            startActivity(intent)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun loadUserData() {
        val nickname = prefs.getString(KEY_NICKNAME, "Пользователь") ?: "Пользователь"
        tvWelcomeMessage.text = "С возвращением, $nickname!"
        ivProfileAvatar.setImageResource(R.drawable.default_avatar)
    }

    private fun loadFeelingsData() {
        feelingList.clear()
        feelingList.add(FeelingItem("Спокойным", R.drawable.ic_calm))
        feelingList.add(FeelingItem("Расслабленным", R.drawable.ic_relaxed))
        feelingList.add(FeelingItem("Сосредоточенным", R.drawable.ic_focused))
        feelingList.add(FeelingItem("Вдохновленным", R.drawable.ic_inspired))
        feelingAdapter.notifyDataSetChanged()
    }
}