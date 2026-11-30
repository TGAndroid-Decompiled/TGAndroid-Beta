package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class wgd extends k8d {
    public final nhd Z(nd1 nd1Var, dn5 dn5Var, zed zedVar) {
        nhd k8dVar;
        Parcel R = R();
        ppd.c(R, nd1Var);
        ppd.d(R, dn5Var);
        ppd.d(R, zedVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = hhd.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof nhd) {
                k8dVar = (nhd) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }

    public final vid a0(eu7 eu7Var, dn5 dn5Var, dn5 dn5Var2) {
        vid k8dVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, dn5Var);
        ppd.d(R, dn5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mid.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof vid) {
                k8dVar = (vid) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }

    public final ojd b0(String str, String str2, zed zedVar) {
        ojd k8dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ppd.d(R, zedVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjd.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof ojd) {
                k8dVar = (ojd) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }

    public final dre c0(eu7 eu7Var, zed zedVar, int i, int i2) {
        dre k8dVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, zedVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ple.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof dre) {
                k8dVar = (dre) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }

    public final dre d0(eu7 eu7Var, eu7 eu7Var2, zed zedVar, int i, int i2) {
        dre k8dVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, eu7Var2);
        ppd.d(R, zedVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ple.b;
        if (readStrongBinder == null) {
            k8dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof dre) {
                k8dVar = (dre) queryLocalInterface;
            } else {
                k8dVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return k8dVar;
    }
}
