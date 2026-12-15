package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class y1e extends ved implements tqf {
    public static final int c = 0;
    public final oy b;

    public y1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new cjd(this, (byte) 5));
    }

    public final void U(re6 re6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            re6 re6Var2 = (re6) oyVar.c;
            if (re6Var2 != re6Var) {
                re6Var2.b = null;
                oyVar.c = re6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) kwd.a(parcel, LocationAvailability.CREATOR);
            kwd.b(parcel);
            oyVar.j().a(new amd((byte) 1));
            return true;
        }
        kwd.b(parcel);
        oyVar.j().a(new xid((LocationResult) kwd.a(parcel, LocationResult.CREATOR), (byte) 5));
        return true;
    }
}
