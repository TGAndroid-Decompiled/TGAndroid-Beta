package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class zhd extends n9d {
    public final qid Z(zd1 zd1Var, bo5 bo5Var, cgd cgdVar) {
        qid n9dVar;
        Parcel R = R();
        sqd.c(R, zd1Var);
        sqd.d(R, bo5Var);
        sqd.d(R, cgdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kid.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof qid) {
                n9dVar = (qid) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }

    public final yjd a0(iv7 iv7Var, bo5 bo5Var, bo5 bo5Var2) {
        yjd n9dVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, bo5Var);
        sqd.d(R, bo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pjd.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof yjd) {
                n9dVar = (yjd) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }

    public final rkd b0(String str, String str2, cgd cgdVar) {
        rkd n9dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        sqd.d(R, cgdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nkd.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof rkd) {
                n9dVar = (rkd) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }

    public final fse c0(iv7 iv7Var, cgd cgdVar, int i, int i2) {
        fse n9dVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, cgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rme.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof fse) {
                n9dVar = (fse) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }

    public final fse d0(iv7 iv7Var, iv7 iv7Var2, cgd cgdVar, int i, int i2) {
        fse n9dVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, iv7Var2);
        sqd.d(R, cgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rme.b;
        if (readStrongBinder == null) {
            n9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof fse) {
                n9dVar = (fse) queryLocalInterface;
            } else {
                n9dVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return n9dVar;
    }
}
