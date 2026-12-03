package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class yid extends mad {
    public final pjd Z(me1 me1Var, wo5 wo5Var, bhd bhdVar) {
        pjd madVar;
        Parcel R = R();
        srd.c(R, me1Var);
        srd.d(R, wo5Var);
        srd.d(R, bhdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = jjd.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof pjd) {
                madVar = (pjd) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }

    public final ykd a0(zv7 zv7Var, wo5 wo5Var, wo5 wo5Var2) {
        ykd madVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, wo5Var);
        srd.d(R, wo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pkd.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof ykd) {
                madVar = (ykd) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }

    public final rld b0(String str, String str2, bhd bhdVar) {
        rld madVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        srd.d(R, bhdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nld.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof rld) {
                madVar = (rld) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }

    public final ete c0(zv7 zv7Var, bhd bhdVar, int i, int i2) {
        ete madVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = qne.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof ete) {
                madVar = (ete) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }

    public final ete d0(zv7 zv7Var, zv7 zv7Var2, bhd bhdVar, int i, int i2) {
        ete madVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, zv7Var2);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = qne.b;
        if (readStrongBinder == null) {
            madVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof ete) {
                madVar = (ete) queryLocalInterface;
            } else {
                madVar = new mad(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return madVar;
    }
}
