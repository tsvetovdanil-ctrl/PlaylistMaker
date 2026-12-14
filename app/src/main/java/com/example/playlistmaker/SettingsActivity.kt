package com.example.playlistmaker

import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Устанавливаем разметку экрана настроек
        setContentView(R.layout.activity_settings)

        // Находим кнопку Назад
        val buttonBack = findViewById<ImageButton>(R.id.button_back)

        // Обработчик нажатия
        buttonBack.setOnClickListener {
            // Закрывает текущий экран и возвращает на предыдущий
            finish()
        }
    }
}