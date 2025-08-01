package com.manuni.hello_world.api_call_random_image

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.manuni.hello_world.api_call_random_image.api.ImageRetrofitClient
import com.manuni.hello_world.databinding.ActivityRandomImageBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.launch

class RandomImageActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRandomImageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRandomImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            lifecycleScope.launch {
                binding.loadingTxt.visibility = View.VISIBLE
                /**
                 * 1.First Approach
                 * just using picasso or glide(no retrofit)
                 *
                 * 2.Second Approach
                 * using retrofit query string parameter passing way
                 *
                 * 3.Third Approach
                 * using retrofit full url string parameter passing way
                 */
//        val random = System.currentTimeMillis()
//        val imageUrl = "https://picsum.photos/200/300?random=$random"
//        Picasso.get().load(imageUrl).into(binding.imageView)



         val res = ImageRetrofitClient.retrofit.getRandImage(System.currentTimeMillis())

        if(res.isSuccessful){
            binding.loadingTxt.visibility = View.GONE
            val value = res.raw().networkResponse()?.request()?.url().toString()
            Picasso.get().load(value).into(binding.imageView)
        }

//                val randomUrl = "https://picsum.photos/200/300?random=${System.currentTimeMillis()}"
//
//                val response = ImageRetrofitClient.retrofit.getImageWithUrl(randomUrl)
//
//                if (response.isSuccessful) {
//                    // Get the final redirected image URL
//                    binding.loadingTxt.visibility = View.GONE
//                    val imageUrl = response.raw().networkResponse()?.request()?.url().toString()
//
//                    // Load the image using Picasso
//                    Picasso.get().load(imageUrl).into(binding.imageView)
//                }
            }


        }
    }
}