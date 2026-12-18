package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class vxd extends kpd {
    public final myd Z(qf1 qf1Var, ew5 ew5Var, bwd bwdVar) {
        myd kpdVar;
        Parcel R = R();
        l6e.c(R, qf1Var);
        l6e.d(R, ew5Var);
        l6e.d(R, bwdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = gyd.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof myd) {
                kpdVar = (myd) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return kpdVar;
    }

    public final tzd a0(l58 l58Var, ew5 ew5Var, ew5 ew5Var2) {
        tzd kpdVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, ew5Var);
        l6e.d(R, ew5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kzd.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof tzd) {
                kpdVar = (tzd) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return kpdVar;
    }

    public final m0e b0(String str, String str2, bwd bwdVar) {
        m0e kpdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        l6e.d(R, bwdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = i0e.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof m0e) {
                kpdVar = (m0e) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return kpdVar;
    }

    public final y7f c0(l58 l58Var, bwd bwdVar, int i, int i2) {
        y7f kpdVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, bwdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = j2f.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof y7f) {
                kpdVar = (y7f) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return kpdVar;
    }

    public final y7f d0(l58 l58Var, l58 l58Var2, bwd bwdVar, int i, int i2) {
        y7f kpdVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, l58Var2);
        l6e.d(R, bwdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = j2f.b;
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof y7f) {
                kpdVar = (y7f) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return kpdVar;
    }
}
