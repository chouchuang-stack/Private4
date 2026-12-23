package com.example.clockcalendar;
import android.content.*;import org.json.*;import java.util.*;
public class AlarmStore {
 static final String PREF="clock_calendar",KEY="alarms";
 public static ArrayList<AlarmItem> load(Context c){ArrayList<AlarmItem> out=new ArrayList<>();try{JSONArray a=new JSONArray(c.getSharedPreferences(PREF,0).getString(KEY,"[]"));for(int i=0;i<a.length();i++)out.add(AlarmItem.fromJson(a.getJSONObject(i)));}catch(Exception ignored){}return out;}
 public static void save(Context c,ArrayList<AlarmItem> items){JSONArray a=new JSONArray();for(AlarmItem x:items)a.put(x.toJson());c.getSharedPreferences(PREF,0).edit().putString(KEY,a.toString()).apply();}
 public static AlarmItem find(Context c,String id){for(AlarmItem a:load(c))if(a.id.equals(id))return a;return null;}
}
