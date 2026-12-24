package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class zle extends yrd {
    public final b4e Z() {
        b4e yrdVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof b4e) {
                yrdVar = (b4e) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yrdVar;
    }

    public final xof a0(a78 a78Var) {
        xof yrdVar;
        Parcel R = R();
        j9e.c(R, a78Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof xof) {
                yrdVar = (xof) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yrdVar;
    }

    public final daf b0() {
        daf yrdVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = q4f.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof daf) {
                yrdVar = (daf) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return yrdVar;
    }
}
