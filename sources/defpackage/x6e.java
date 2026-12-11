package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class x6e extends tcd {
    public final zod Z() {
        zod tcdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof zod) {
                tcdVar = (zod) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return tcdVar;
    }

    public final x9f a0(hy7 hy7Var) {
        x9f tcdVar;
        Parcel R = R();
        iud.c(R, hy7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof x9f) {
                tcdVar = (x9f) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return tcdVar;
    }

    public final cve b0() {
        cve tcdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = ppe.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof cve) {
                tcdVar = (cve) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return tcdVar;
    }
}
