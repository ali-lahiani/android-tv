package com.example.androidtv

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupFeaturedVideo()
        setupVideoRows()
    }

    private fun setupFeaturedVideo() {


        val featuredVideo = Video(
            id = 1,
            title = "Amazing Video Title",
            description = "This is an amazing video description with more details...",
            thumbnailUrl = "android.resource://com.example.androidtv/drawable/img",
            videoUrl = "android.resource://com.example.androidtv/raw/sample_video",
        )


    }

    private fun setupVideoRows() {
        setupVideoRow(R.id.trending_videos_row, getTrendingVideos())
        setupVideoRow(R.id.continue_watching_row, getContinueWatchingVideos())
    }

    private fun setupVideoRow(containerId: Int, videos: List<Video>) {
        val container: LinearLayout = findViewById(containerId)
        container.removeAllViews()

        for (video in videos) {
            val videoItemView = createVideoItemView(video)
            container.addView(videoItemView)
        }
    }

    private fun createVideoItemView(video: Video): android.view.View {
        val itemView = layoutInflater.inflate(R.layout.video_item, null)
        val thumbnail: ImageView = itemView.findViewById(R.id.video_thumbnail)
        val title: TextView = itemView.findViewById(R.id.video_title)

        Glide.with(this)
            .load(video.thumbnailUrl)
            .centerCrop()
            .into(thumbnail)

        title.text = video.title

        itemView.setOnClickListener {
            playVideo(video)
        }

        itemView.setOnFocusChangeListener { view, hasFocus ->
            if (hasFocus) {
                view.animate().scaleX(1.1f).scaleY(1.1f).duration = 150
            } else {
                view.animate().scaleX(1.0f).scaleY(1.0f).duration = 150
            }
        }

        return itemView
    }

    private fun playVideo(video: Video) {
        // TODO: Launch video player
    }

    private fun showVideoInfo(video: Video) {
        // TODO: Show video details
    }

    private fun getTrendingVideos(): List<Video> {
        return listOf(
            Video(2, "Trending 1", "Description", "https://via.placeholder.com/300x200", "url1"),
            Video(3, "Trending 2", "Description", "https://via.placeholder.com/300x200", "url2"),
            Video(4, "Trending 3", "Description", "https://via.placeholder.com/300x200", "url3"),
            Video(5, "Trending 4", "Description", "https://via.placeholder.com/300x200", "url4")
        )
    }

    private fun getContinueWatchingVideos(): List<Video> {
        return listOf(
            Video(6, "Resume 1", "Description", "android.resource://com.example.androidtv/drawable/img_1", "url5"),
            Video(7, "Resume 2", "Description", "android.resource://com.example.androidtv/drawable/image2", "url6"),
            Video(8, "Resume 3", "Description", "android.resource://com.example.androidtv/drawable/image3", "url7")
        )
    }

    data class Video(
        val id: Int,
        val title: String,
        val description: String,
        val thumbnailUrl: String,
        val videoUrl: String
    )
}