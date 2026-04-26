package com.workschedule.app
import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val webView = WebView(this)
        val settings = webView.settings
        settings.javaScriptEnabled = true
        settings.allowFileAccess = true
        settings.allowContentAccess = true
        settings.domStorageEnabled = true
        webView.webViewClient = WebViewClient()
        
        // 폰의 다운로드 폴더에 있는 리포트 파일을 로드
        val path = "/sdcard/Download/price_hunt.html"
        val file = File(path)
        
        if (file.exists()) {
            webView.loadUrl("file://" + path)
        } else {
            val html = "<html><body style='background:#000;color:#fff;display:flex;justify-content:center;align-items:center;height:100vh;flex-direction:column;font-family:sans-serif;'>" +
                       "<h1 style='color:#4f8;'>최저가 사냥 준비 완료 🎯</h1>" +
                       "<p style='color:#888;'>CLI에서 검색을 실행하면 여기에 결과가 뜹니다.</p>" +
                       "</body></html>"
            webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
        }
        setContentView(webView)
    }
}
