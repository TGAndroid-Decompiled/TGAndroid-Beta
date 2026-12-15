package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class ymd extends led {
    public final pnd Z(ze1 ze1Var, hr5 hr5Var, bld bldVar) {
        pnd ledVar;
        Parcel R = R();
        qvd.c(R, ze1Var);
        qvd.d(R, hr5Var);
        qvd.d(R, bldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = jnd.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof pnd) {
                ledVar = (pnd) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }

    public final xod a0(ez7 ez7Var, hr5 hr5Var, hr5 hr5Var2) {
        xod ledVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, hr5Var);
        qvd.d(R, hr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ood.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof xod) {
                ledVar = (xod) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }

    public final qpd b0(String str, String str2, bld bldVar) {
        qpd ledVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        qvd.d(R, bldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mpd.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof qpd) {
                ledVar = (qpd) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }

    public final dxe c0(ez7 ez7Var, bld bldVar, int i, int i2) {
        dxe ledVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, bldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = pre.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof dxe) {
                ledVar = (dxe) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }

    public final dxe d0(ez7 ez7Var, ez7 ez7Var2, bld bldVar, int i, int i2) {
        dxe ledVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, ez7Var2);
        qvd.d(R, bldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = pre.b;
        if (readStrongBinder == null) {
            ledVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof dxe) {
                ledVar = (dxe) queryLocalInterface;
            } else {
                ledVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ledVar;
    }
}
