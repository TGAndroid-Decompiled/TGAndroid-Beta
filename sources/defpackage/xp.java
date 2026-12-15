package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;
public final class xp extends yp {
    public final byte c = 0;
    public final bq d;
    public final Object e;

    public xp(bq bqVar, Context context) {
        super(bqVar);
        this.d = bqVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override
    public final int e() {
        Location location;
        boolean z;
        long j;
        Location location2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (((PowerManager) obj).isPowerSaveMode()) {
                    return 2;
                }
                return 1;
            default:
                en9 en9Var = (en9) obj;
                xob xobVar = (xob) en9Var.d;
                LocationManager locationManager = (LocationManager) en9Var.c;
                if (xobVar.a > System.currentTimeMillis()) {
                    z = xobVar.b;
                } else {
                    Context context = (Context) en9Var.b;
                    Location location3 = null;
                    if (a7f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (a7f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 != null && (location == null || location3.getTime() > location.getTime())) {
                        location = location3;
                    }
                    z = false;
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        ehc ehcVar = ehc.d;
                        ehc ehcVar2 = ehcVar;
                        if (ehcVar == null) {
                            ?? obj2 = new Object();
                            ehc.d = obj2;
                            ehcVar2 = obj2;
                        }
                        ehc ehcVar3 = ehcVar2;
                        ehcVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        ehcVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        if (ehcVar3.c) {
                            z = true;
                        }
                        long j2 = ehcVar3.b;
                        long j3 = ehcVar3.a;
                        ehcVar3.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = ehcVar3.b;
                        if (j2 != -1 && j3 != -1) {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        } else {
                            j = currentTimeMillis + 43200000;
                        }
                        xobVar.b = z;
                        xobVar.a = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void k() {
        byte b = this.c;
        bq bqVar = this.d;
        switch (b) {
            case 0:
                bqVar.d(true);
                return;
            default:
                bqVar.d(true);
                return;
        }
    }

    public xp(bq bqVar, en9 en9Var) {
        super(bqVar);
        this.d = bqVar;
        this.e = en9Var;
    }
}
