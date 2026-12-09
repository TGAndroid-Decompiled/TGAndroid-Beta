package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class zr0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final glc c;
    public final bs0 d;

    public zr0(bs0 bs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, glc glcVar) {
        this.d = bs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = glcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(bs0.g(location));
    }
}
