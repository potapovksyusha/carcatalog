package com.example.carcatalog

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.example.carcatalog.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // backing property — требование ТЗ
    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Начальное состояние: статус-бар тёмный
        window.statusBarColor = ContextCompat.getColor(this, R.color.deep_blue)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Переход на экран автора через явный Intent
        binding.btnInfo.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }

        // Кнопки брендов
        // Ламборгини (вместо Тойоты)
        binding.btnLambo.setOnClickListener {
            applyBrand(
                logoRes = R.drawable.logo_lamborghini,
                bgRes = R.drawable.bg_brand_lambo,
                titleColor = R.color.toyota_red, // Переменная осталась старая, но цвет теперь золотой
                statusBarColor = R.color.toyota_red,
                title = getString(R.string.brand_toyota),
                specs = getString(R.string.specs_toyota)
            )
        }

        binding.btnBmw.setOnClickListener {
            applyBrand(
                logoRes = R.drawable.logo_bmw,
                bgRes = R.drawable.bg_brand_bmw,
                titleColor = R.color.bmw_blue,
                statusBarColor = R.color.bmw_blue,
                title = getString(R.string.brand_bmw),
                specs = getString(R.string.specs_bmw)
            )
        }

        binding.btnMercedes.setOnClickListener {
            applyBrand(
                logoRes = R.drawable.logo_mercedes,
                bgRes = R.drawable.bg_brand_mercedes,
                titleColor = R.color.mercedes_silver,
                statusBarColor = R.color.mercedes_silver,
                title = getString(R.string.brand_mercedes),
                specs = getString(R.string.specs_mercedes)
            )
        }

        binding.btnAudi.setOnClickListener {
            applyBrand(
                logoRes = R.drawable.logo_audi,
                bgRes = R.drawable.bg_brand_audi,
                titleColor = R.color.audi_dark,
                statusBarColor = R.color.audi_dark,
                title = getString(R.string.brand_audi),
                specs = getString(R.string.specs_audi)
            )
        }
    }

    /** Единая точка изменения состояния UI при клике по бренду. */
    private fun applyBrand(
        logoRes: Int,
        bgRes: Int,
        titleColor: Int,
        statusBarColor: Int,
        title: String,
        specs: String
    ) {
        // Подсказка скрывается после первого клика (isVisible)
        binding.tvHint.isVisible = false

        // Логотип
        binding.ivLogo.isVisible = true
        binding.ivLogo.setImageResource(logoRes)

        // Фон центрального блока (ShapeDrawable)
        binding.centralBlock.setBackgroundResource(bgRes)

        // Заголовок и его цвет
        binding.tvBrandTitle.text = title
        binding.tvBrandTitle.setTextColor(ContextCompat.getColor(this, titleColor))

        // Характеристики
        binding.tvSpecs.text = specs
        binding.tvSpecs.isVisible = true

        // StatusBar
        window.statusBarColor = ContextCompat.getColor(this, statusBarColor)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null   // ← обязательная очистка backing property
    }
}