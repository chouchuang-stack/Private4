package com.example.clockcalendar;
import android.content.*;import android.os.Build;
public class AlarmReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){String id=i.getStringExtra(AlarmScheduler.EXTRA_ID);if(id==null)return;boolean weather=AlarmScheduler.WEATHER_ID.equals(id);if(weather){AlarmScheduler.scheduleWeather(c);}else{AlarmItem a=AlarmStore.find(c,id);if(a==null||!a.enabled)return;if(a.repeatMode==4){a.enabled=false;java.util.ArrayList<AlarmItem> all=AlarmStore.load(c);for(int n=0;n<all.size();n++)if(all.get(n).id.equals(id))all.set(n,a);AlarmStore.save(c,all);}else AlarmScheduler.scheduleNext(c,a);}
 Intent s=new Intent(c,WeatherSpeechService.class).putExtra("speak",weather||AlarmItemSpeak(c,id)).putExtra("alarm",!weather);if(Build.VERSION.SDK_INT>=26)c.startForegroundService(s);else c.startService(s);
 }
 private boolean AlarmItemSpeak(Context c,String id){AlarmItem a=AlarmStore.find(c,id);return a!=null&&a.speak;}
}
