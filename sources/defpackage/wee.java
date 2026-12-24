package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class wee extends xrd implements n3g {
    public static final int c = 0;
    public final tz b;

    public wee(tz tzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tzVar;
    }

    public final void T() {
        this.b.k().a(new jxd(this, (byte) 4));
    }

    public final void U(gl6 gl6Var) {
        tz tzVar = this.b;
        synchronized (tzVar) {
            gl6 gl6Var2 = (gl6) tzVar.c;
            if (gl6Var2 != gl6Var) {
                gl6Var2.b = null;
                tzVar.c = gl6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        tz tzVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) i9e.a(parcel, LocationAvailability.CREATOR);
            i9e.b(parcel);
            tzVar.k().a(new kod((byte) 2));
            return true;
        }
        i9e.b(parcel);
        tzVar.k().a(new hee((LocationResult) i9e.a(parcel, LocationResult.CREATOR), (byte) 0));
        return true;
    }
}
