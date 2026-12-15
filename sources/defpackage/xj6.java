package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;
public final class xj6 implements LocationListener {
    public final byte a;
    public final Object b;

    public xj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                zj6 zj6Var = (zj6) this.b;
                if (location != null) {
                    Location location2 = zj6Var.s;
                    if (location2 != null && (this == zj6Var.h || this == zj6Var.n)) {
                        if (!zj6Var.E && location.distanceTo(location2) > 20.0f) {
                            zj6Var.m(location);
                            zj6Var.w = SystemClock.elapsedRealtime() - 25000;
                            return;
                        }
                        return;
                    }
                    zj6Var.m(location);
                    return;
                }
                return;
            case 1:
                eq eqVar = (eq) this.b;
                if (location != null && ((wea) eqVar.e) != null) {
                    if (o21.a) {
                        zf4.b("found location " + location);
                    }
                    eqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((jga) eqVar.a).q1(location);
                        wea weaVar = (wea) eqVar.e;
                        if (weaVar != null) {
                            bm.r(weaVar);
                        }
                        eqVar.c();
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.P0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.V0);
                    locationManager.removeUpdates(themeActivity.W0);
                    themeActivity.I0(location, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onProviderDisabled(String str) {
        byte b = this.a;
    }

    @Override
    public final void onProviderEnabled(String str) {
        byte b = this.a;
    }

    @Override
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        byte b = this.a;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }

    private final void e(String str) {
    }

    private final void f(String str) {
    }

    private final void g(String str, int i, Bundle bundle) {
    }

    private final void h(String str, int i, Bundle bundle) {
    }

    private final void i(String str, int i, Bundle bundle) {
    }
}
