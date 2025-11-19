package com.example.myapplication.base

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.viewbinding.ViewBinding

class BaseActivity<VB: ViewBinding>(val inflater: (LayoutInflater) -> VB) : AppCompatActivity(){
    protected open val binding:VB by lazy{inflater(layoutInflater)}

    protected open val belowSystemBar = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        enableEdgeToEdge()

        if (belowSystemBar){
            WindowCompat.setDecorFitsSystemWindows(window,false)
        }

        initView()
        bindView()
        bindViewModel()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBar()
    }

    fun  hideSystemBar(){
        val controller = WindowCompat.getInsetsController(window,window.decorView)
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        controller.hide(WindowInsetsCompat.Type.navigationBars())
    }
    open fun initView(){}
    open fun bindView(){}
    open fun bindViewModel(){}
}