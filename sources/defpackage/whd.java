package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class whd extends k9d {
    public final nid Z(zd1 zd1Var, ao5 ao5Var, zfd zfdVar) {
        nid k9dVar;
        Parcel R = R();
        pqd.c(R, zd1Var);
        pqd.d(R, ao5Var);
        pqd.d(R, zfdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = hid.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof nid) {
                k9dVar = (nid) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }

    public final vjd a0(fv7 fv7Var, ao5 ao5Var, ao5 ao5Var2) {
        vjd k9dVar;
        Parcel R = R();
        pqd.d(R, fv7Var);
        pqd.d(R, ao5Var);
        pqd.d(R, ao5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mjd.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof vjd) {
                k9dVar = (vjd) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }

    public final okd b0(String str, String str2, zfd zfdVar) {
        okd k9dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        pqd.d(R, zfdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kkd.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof okd) {
                k9dVar = (okd) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }

    public final cse c0(fv7 fv7Var, zfd zfdVar, int i, int i2) {
        cse k9dVar;
        Parcel R = R();
        pqd.d(R, fv7Var);
        pqd.d(R, zfdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ome.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof cse) {
                k9dVar = (cse) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }

    public final cse d0(fv7 fv7Var, fv7 fv7Var2, zfd zfdVar, int i, int i2) {
        cse k9dVar;
        Parcel R = R();
        pqd.d(R, fv7Var);
        pqd.d(R, fv7Var2);
        pqd.d(R, zfdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ome.b;
        if (readStrongBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof cse) {
                k9dVar = (cse) queryLocalInterface;
            } else {
                k9dVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return k9dVar;
    }
}
