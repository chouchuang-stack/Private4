package com.example.clockcalendar;
import android.content.*;
public class BootReceiver extends BroadcastReceiver { @Override public void onReceive(Context c,Intent i){AlarmScheduler.restoreAll(c);} }
