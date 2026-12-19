package com.noor.quran;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.graphics.Color;
import android.view.Gravity;
import android.content.Intent;
import android.net.Uri;
public class MainActivity extends Activity {
 LinearLayout l;
 com.google.android.gms.ads.AdView banner;
 void page(String title){if(banner!=null){banner.destroy();banner=null;}ScrollView sc=new ScrollView(this); l=new LinearLayout(this); l.setOrientation(1); l.setPadding(32,80,32,32); l.setBackgroundColor(0xff104536); l.setGravity(Gravity.CENTER_HORIZONTAL); l.setLayoutDirection(1); sc.setFillViewport(true); sc.setBackgroundColor(0xfff4f8f2); l.setBackgroundColor(0xfff4f8f2); sc.addView(l); setContentView(sc); TextView t=new TextView(this); t.setText(title); t.setTextSize(30); t.setTextColor(0xff176b36); t.setGravity(Gravity.CENTER); l.addView(t);}
 void button(String s,Runnable r){Button v=new Button(this); v.setText(s); v.setTextColor(0xff175b32); v.setTextSize(18); android.graphics.drawable.GradientDrawable bg=new android.graphics.drawable.GradientDrawable(); bg.setColor(Color.WHITE); bg.setCornerRadius(24); bg.setStroke(2,0xffc5dfc8); v.setBackground(bg); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,144); p.setMargins(0,16,0,0); l.addView(v,p); v.setOnClickListener(w->r.run());}
 void link(String url){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(Exception e){Toast.makeText(this,"تعذر فتح الرابط",0).show();}}
 public void onCreate(Bundle b){super.onCreate(b); com.google.android.gms.ads.MobileAds.initialize(this, status -> {}); home();}
 void home(){page("القرآن الكريم"); TextView sub=new TextView(this); sub.setText("اقرأ • استمع • تدبر"); sub.setTextSize(18); sub.setTextColor(0xff397b48); sub.setGravity(Gravity.CENTER); l.addView(sub); button("حفص عن عاصم",()->reader(false)); button("ورش عن نافع",()->reader(true)); button("تلاوات القراء",()->audio()); button("الأحاديث النبوية",()->link("https://sunnah.com/")); button("التفسير",()->link("https://quran.com/ar")); button("المسبحة الإلكترونية",()->counter()); button("اتجاه القبلة",()->qibla()); banner=new com.google.android.gms.ads.AdView(this); banner.setAdSize(com.google.android.gms.ads.AdSize.BANNER); banner.setAdUnitId("ca-app-pub-3940256099942544/6300978111"); l.addView(banner,new LinearLayout.LayoutParams(-2,-2)); banner.loadAd(new com.google.android.gms.ads.AdRequest.Builder().build());}
 @Override protected void onDestroy(){if(banner!=null)banner.destroy();super.onDestroy();}
 void qibla(){page("اتجاه القبلة"); TextView t=new TextView(this); t.setText("حدد موقعك في الخريطة لمعرفة اتجاه مكة المكرمة."); t.setTextColor(0xff175b32); l.addView(t); button("فتح محدد القبلة",()->link("https://qiblafinder.withgoogle.com/")); button("رجوع",()->home());}
 void reader(boolean warsh){page(warsh?"ورش عن نافع":"حفص عن عاصم"); TextView t=new TextView(this);t.setText("المصحف المحلي قيد الإعداد. يمكنك فتح المصدر الخارجي عبر الإنترنت.");t.setTextColor(0xff175b32);l.addView(t);button("فتح مصدر القرآن",()->link(warsh?"https://www.qurancomplex.gov.sa/":"https://quran.com/ar"));button("رجوع",()->home());}
 void audio(){page("التلاوات");button("عبد الرحمن السديس — حفص",()->link("https://www.mp3quran.net/ar/sds"));button("جميع القراء والروايات",()->link("https://www.mp3quran.net/ar"));button("رجوع",()->home());}
 void counter(){page("المسبحة الإلكترونية"); final int[] n={0};TextView t=new TextView(this);t.setText("0");t.setTextSize(48);t.setTextColor(0xff175b32);l.addView(t);button("تسبيح",()->t.setText(String.valueOf(++n[0])));button("تصفير",()->{n[0]=0;t.setText("0");});button("رجوع",()->home());}
}
