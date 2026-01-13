package com.example.palette

import android.R.attr.duration
import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.appcompat.app.AppCompatActivity
import androidx.palette.graphics.Palette
import androidx.transition.Scene
import android.transition.Fade
import android.transition.TransitionSet
import android.transition.ChangeBounds
import android.transition.ChangeImageTransform

class ActivityPalette : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        window.enterTransition = Fade().apply {
            duration = 300
        }


        window.sharedElementEnterTransition = TransitionSet().apply {
            addTransition(ChangeImageTransform())
            addTransition(ChangeBounds())
            duration = 300
        }


        super.onCreate(savedInstanceState)
        setContentView(R.layout.scene_palette)




        val toolbar= findViewById<Toolbar>(R.id.appbar)
        setSupportActionBar(toolbar)

        val imageView= findViewById<ImageView>(R.id. image)
        val color1 = findViewById<TextView>(R.id.Color1)
        val color2 = findViewById<TextView>(R.id.Color2)
        val color3 = findViewById<TextView>(R.id.Color3)
        val color4 = findViewById<TextView>(R.id.Color4)

        val imageId= intent.getIntExtra("IMAGE_ID",-1)
        if (imageId!= -1){
            imageView.setImageResource(imageId)
            val bitmap= BitmapFactory.decodeResource(resources,imageId)

            Palette.from(bitmap).generate{
                    palette -> palette?.vibrantSwatch?.let{
                toolbar.setBackgroundColor(it.rgb)
            }
                palette?.vibrantSwatch?.let {
                    window.statusBarColor= it.rgb
                }

                applyColor(color1,palette?.lightVibrantSwatch)
                applyColor(color2,palette?.mutedSwatch)
                applyColor(color3, palette?.darkMutedSwatch)
                applyColor(color4,palette?.lightMutedSwatch)
            }
        }



    }
    private fun  applyColor(tv: TextView, swatch: Palette.Swatch? ){
        if (swatch !=null){
            tv.setBackgroundColor(swatch.rgb)
            tv.setTextColor(swatch.bodyTextColor)
        }else{
            tv.setBackgroundColor(Color.GRAY)
            tv.setTextColor(Color.WHITE)
        }
    }
}
