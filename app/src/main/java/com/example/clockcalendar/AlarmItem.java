package com.example.clockcalendar;

import org.json.JSONObject;
import java.util.UUID;

public class AlarmItem {
    public String id;
    public int hour, minute, repeatMode, dayMask;
    public boolean enabled, speak;
    public AlarmItem(int h,int m,int mode,int mask,boolean voice){id=UUID.randomUUID().toString();hour=h;minute=m;repeatMode=mode;dayMask=mask;enabled=true;speak=voice;}
    public JSONObject toJson(){JSONObject j=new JSONObject();try{j.put("id",id);j.put("hour",hour);j.put("minute",minute);j.put("mode",repeatMode);j.put("mask",dayMask);j.put("enabled",enabled);j.put("speak",speak);}catch(Exception ignored){}return j;}
    public static AlarmItem fromJson(JSONObject j){AlarmItem a=new AlarmItem(j.optInt("hour",7),j.optInt("minute",0),j.optInt("mode",0),j.optInt("mask",127),j.optBoolean("speak",true));a.id=j.optString("id",UUID.randomUUID().toString());a.enabled=j.optBoolean("enabled",true);return a;}
}
