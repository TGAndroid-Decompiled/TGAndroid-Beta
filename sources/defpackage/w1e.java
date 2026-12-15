package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class w1e extends ted implements rqf {
    public static final int c = 0;
    public final oy b;

    public w1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new ajd(this, (byte) 5));
    }

    public final void U(qe6 qe6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            qe6 qe6Var2 = (qe6) oyVar.c;
            if (qe6Var2 != qe6Var) {
                qe6Var2.b = null;
                oyVar.c = qe6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) iwd.a(parcel, LocationAvailability.CREATOR);
            iwd.b(parcel);
            oyVar.j().a(new yld((byte) 1));
            return true;
        }
        iwd.b(parcel);
        oyVar.j().a(new vid((LocationResult) iwd.a(parcel, LocationResult.CREATOR), (byte) 5));
        return true;
    }
}
