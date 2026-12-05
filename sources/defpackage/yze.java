package defpackage;

import android.os.Parcel;
public abstract class yze extends acd implements e5f {
    public yze() {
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
        qtd.b(parcel);
        t((uie) qtd.a(parcel, uie.CREATOR));
        return true;
    }
}
