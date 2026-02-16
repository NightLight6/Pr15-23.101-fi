package com.example.pr15_23101_fi

//noinspection SuspiciousImport
import android.R
import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private var tvWelcomeMessage: TextView? = null
    private var ivProfileAvatar: ImageView? = null
    private var rvFeelings: RecyclerView? = null
    private var ivNavHome: ImageView? = null
    private var ivNavFeelings: ImageView? = null
    private var ivNavProfile: ImageView? = null
    private var prefs: SharedPreferences? = null
    private var feelingAdapter: FeelingAdapter? = null
    private var feelingList: MutableList<FeelingItem?>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        // Привязка элементов
        tvWelcomeMessage = findViewById<TextView?>(R.id.tv_welcome_message)
        ivProfileAvatar = findViewById<ImageView?>(R.id.iv_profile_avatar)
        rvFeelings = findViewById<RecyclerView?>(R.id.rv_feelings)
        ivNavHome = findViewById<ImageView?>(R.id.iv_nav_home)
        ivNavFeelings = findViewById<ImageView?>(R.id.iv_nav_feelings)
        ivNavProfile = findViewById<ImageView?>(R.id.iv_nav_profile)

        // Загрузка данных пользователя
        loadUserData()

        // Инициализация списка ощущений
        feelingList = ArrayList<FeelingItem?>()
        // Важно: HORIZONTAL для горизонтального списка
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvFeelings!!.setLayoutManager(layoutManager)

        feelingAdapter = FeelingAdapter(feelingList, this)
        rvFeelings!!.setAdapter(feelingAdapter)

        // Загрузка данных об ощущениях
        loadFeelingsData()

        // Обработчик клика по ощущению
        feelingAdapter.setOnItemClickListener({ feelingItem ->
            Toast.makeText(this, "Выбрано ощущение: " + feelingItem.getTitle(), Toast.LENGTH_SHORT)
                .show()
        })

        // Навигация по нижнему таббару
        ivNavHome!!.setOnClickListener(View.OnClickListener { v: View? -> })

        ivNavFeelings!!.setOnClickListener(View.OnClickListener { v: View? ->
            Toast.makeText(this, "Переход на экран ощущений", Toast.LENGTH_SHORT).show()
        })

        ivNavProfile!!.setOnClickListener(View.OnClickListener { v: View? ->
            val intent = Intent(this@MainActivity, ProfileActivity::class.java)
            startActivity(intent)
        })
    }

    @SuppressLint("SetTextI18n")
    private fun loadUserData() {
        val nickname: String = prefs!!.getString(KEY_NICKNAME, "Пользователь")!!
        tvWelcomeMessage!!.setText("С возвращением, " + nickname + "!")
        ivProfileAvatar!!.setImageResource(R.drawable.default_avatar)
    }

    private fun loadFeelingsData() {
        feelingList!!.add(FeelingItem("Спокойным", R.drawable.ic_calm))
        feelingList!!.add(FeelingItem("Расслабленным", R.drawable.ic_relaxed))
        feelingList!!.add(FeelingItem("Сосредоточенным", R.drawable.ic_focused))
        feelingList!!.add(FeelingItem("Вдохновленным", R.drawable.ic_inspired))
        feelingAdapter.notifyDataSetChanged()
    }

    companion object {
        private const val PREFS_NAME = "MeditationAppPrefs"
        private const val KEY_NICKNAME = "user_nickname"
        private const val KEY_AVATAR_URL = "user_avatar_url"
    }
}