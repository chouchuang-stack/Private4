package com.example.clockcalendar;
import android.app.*;import android.content.*;import android.os.Build;import java.util.*;
public class AlarmScheduler {
 public static final String EXTRA_ID="alarm_id"; public static final String WEATHER_ID="__weather__";
 public static void scheduleNext(Context c,AlarmItem a){if(a==null||!a.enabled){cancel(c,a==null?"":a.id);return;}schedule(c,a.id,a.hour,a.minute,a.repeatMode,a.dayMask);}
 public static void scheduleWeather(Context c){android.content.SharedPreferences p=c.getSharedPreferences(AlarmStore.PREF,0);if(!p.getBoolean("weather_enabled",true)){cancel(c,WEATHER_ID);return;}schedule(c,WEATHER_ID,p.getInt("weather_hour",7),p.getInt("weather_minute",30),0,127);}
 private static void schedule(Context c,String id,int hour,int minute,int mode,int mask){AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);Intent i=new Intent(c,AlarmReceiver.class).putExtra(EXTRA_ID,id);PendingIntent pi=PendingIntent.getBroadcast(c,requestCode(id),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);Calendar now=Calendar.getInstance(),t=(Calendar)now.clone();t.set(Calendar.HOUR_OF_DAY,hour);t.set(Calendar.MINUTE,minute);t.set(Calendar.SECOND,0);t.set(Calendar.MILLISECOND,0);do{if(t.getTimeInMillis()<=now.getTimeInMillis())t.add(Calendar.DAY_OF_YEAR,1);int day=t.get(Calendar.DAY_OF_WEEK)-1;boolean ok=mode==0||mode==4||(mode==1&&day>=1&&day<=5)||(mode==2&&(day==0||day==6))||(mode==3&&(mask&(1<<day))!=0);if(ok)break;t.add(Calendar.DAY_OF_YEAR,1);}while(true);
  if(Build.VERSION.SDK_INT>=31&&!am.canScheduleExactAlarms())am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,t.getTimeInMillis(),pi);else if(Build.VERSION.SDK_INT>=23)am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,t.getTimeInMillis(),pi);else am.setExact(AlarmManager.RTC_WAKEUP,t.getTimeInMillis(),pi);
 }
 private static int requestCode(String id){return id.hashCode()&0x7fffffff;}
 public static void cancel(Context c,String id){if(id==null||id.isEmpty())return;AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);Intent i=new Intent(c,AlarmReceiver.class).putExtra(EXTRA_ID,id);PendingIntent pi=PendingIntent.getBroadcast(c,requestCode(id),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);am.cancel(pi);pi.cancel();}
 public static void restoreAll(Context c){for(AlarmItem a:AlarmStore.load(c))scheduleNext(c,a);scheduleWeather(c);}
}
