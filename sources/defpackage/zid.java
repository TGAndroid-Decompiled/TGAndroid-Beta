package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class zid extends nad {
    public final qjd Z(le1 le1Var, vo5 vo5Var, chd chdVar) {
        qjd nadVar;
        Parcel R = R();
        trd.c(R, le1Var);
        trd.d(R, vo5Var);
        trd.d(R, chdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjd.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof qjd) {
                nadVar = (qjd) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }

    public final zkd a0(zv7 zv7Var, vo5 vo5Var, vo5 vo5Var2) {
        zkd nadVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, vo5Var);
        trd.d(R, vo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qkd.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof zkd) {
                nadVar = (zkd) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }

    public final sld b0(String str, String str2, chd chdVar) {
        sld nadVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        trd.d(R, chdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = old.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof sld) {
                nadVar = (sld) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }

    public final fte c0(zv7 zv7Var, chd chdVar, int i, int i2) {
        fte nadVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, chdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rne.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof fte) {
                nadVar = (fte) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }

    public final fte d0(zv7 zv7Var, zv7 zv7Var2, chd chdVar, int i, int i2) {
        fte nadVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, zv7Var2);
        trd.d(R, chdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rne.b;
        if (readStrongBinder == null) {
            nadVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof fte) {
                nadVar = (fte) queryLocalInterface;
            } else {
                nadVar = new nad(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return nadVar;
    }
}
