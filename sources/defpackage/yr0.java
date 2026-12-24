package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
public final class yr0 implements LocationListener {
    public final LocationManager a;
    public final LocationListener[] b;
    public final cqc c;
    public final as0 d;

    public yr0(as0 as0Var, LocationManager locationManager, LocationListener[] locationListenerArr, cqc cqcVar) {
        this.d = as0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = cqcVar;
    }

    @Override
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(as0.g(location));
    }
}
