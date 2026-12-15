package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class z8e extends ued {
    public final brd Z() {
        brd uedVar;
        Parcel Q = Q(R(), 4);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof brd) {
                uedVar = (brd) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return uedVar;
    }

    public final acf a0(hz7 hz7Var) {
        acf uedVar;
        Parcel R = R();
        jwd.c(R, hz7Var);
        R.writeInt(0);
        Parcel Q = Q(R, 3);
        IBinder readStrongBinder = Q.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof acf) {
                uedVar = (acf) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return uedVar;
    }

    public final fxe b0() {
        fxe uedVar;
        Parcel Q = Q(R(), 5);
        IBinder readStrongBinder = Q.readStrongBinder();
        int i = sre.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            if (queryLocalInterface instanceof fxe) {
                uedVar = (fxe) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", (byte) 6);
            }
        }
        Q.recycle();
        return uedVar;
    }
}
