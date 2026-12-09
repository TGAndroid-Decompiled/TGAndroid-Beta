package defpackage;

import android.os.Parcel;
public abstract class w0f extends zcd implements c6f {
    public w0f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        nud.b(parcel);
        t((sje) nud.a(parcel, sje.CREATOR));
        return true;
    }
}
