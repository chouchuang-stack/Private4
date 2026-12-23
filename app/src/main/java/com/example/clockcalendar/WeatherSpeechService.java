package com.example.clockcalendar;
import android.app.*;import android.content.*;import android.media.*;import android.os.*;import android.speech.tts.*;import java.util.*;
public class WeatherSpeechService extends Service implements TextToSpeech.OnInitListener {
 private TextToSpeech tts;private ToneGenerator tone;private boolean ready=false,doSpeak=true,done=false,weatherReady=false;private String weather="天气信息暂不可用。";private Handler h=new Handler(Looper.getMainLooper());
 @Override public void onCreate(){super.onCreate();if(Build.VERSION.SDK_INT>=26){NotificationChannel ch=new NotificationChannel("clock_alarm","闹钟与天气播报",NotificationManager.IMPORTANCE_HIGH);((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);Notification n=new Notification.Builder(this,"clock_alarm").setContentTitle("早安小闹钟").setContentText("正在执行闹钟提醒").setSmallIcon(android.R.drawable.ic_lock_idle_alarm).build();startForeground(88,n);}tts=new TextToSpeech(this,this);tone=new ToneGenerator(AudioManager.STREAM_ALARM,90);}
 @Override public int onStartCommand(Intent i,int flags,int id){doSpeak=i==null||i.getBooleanExtra("speak",true);new Thread(()->{weather=WeatherData.fetch(this);weatherReady=true;}).start();h.post(this::startSequence);return START_NOT_STICKY;}
 private void startSequence(){if(done)return;playTone(0);}
 private void playTone(int n){if(n>=2){if(doSpeak)speakIfReady();else stopSelf();return;}tone.startTone(ToneGenerator.TONE_PROP_BEEP2,650);h.postDelayed(()->playTone(n+1),1100);}
 @Override public void onInit(int status){if(status==TextToSpeech.SUCCESS){ready=true;tts.setLanguage(Locale.SIMPLIFIED_CHINESE);}}
 private void speakIfReady(){if(done)return;if(!ready||!weatherReady){h.postDelayed(this::speakIfReady,300);return;}done=true;String text="早上好。现在时间"+new java.text.SimpleDateFormat("HH点mm分",Locale.CHINA).format(new Date())+"。"+weather+"祝您今天愉快。";if(Build.VERSION.SDK_INT>=21)tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"alarm_weather");else tts.speak(text,TextToSpeech.QUEUE_FLUSH,null);h.postDelayed(()->stopSelf(),45000);}
 @Override public void onDestroy(){h.removeCallbacksAndMessages(null);if(tone!=null){tone.stopTone();tone.release();}if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
 @Override public IBinder onBind(Intent i){return null;}
}
