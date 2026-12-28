package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class x9g extends o1g {
    public final oag Z(bf1 bf1Var, nr5 nr5Var, d8g d8gVar) {
        oag o1gVar;
        Parcel R = R();
        pig.c(R, bf1Var);
        pig.d(R, nr5Var);
        pig.d(R, d8gVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = iag.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof oag) {
                o1gVar = (oag) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }

    public final wbg a0(oz7 oz7Var, nr5 nr5Var, nr5 nr5Var2) {
        wbg o1gVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, nr5Var);
        pig.d(R, nr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nbg.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof wbg) {
                o1gVar = (wbg) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }

    public final pcg b0(String str, String str2, d8g d8gVar) {
        pcg o1gVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        pig.d(R, d8gVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = lcg.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof pcg) {
                o1gVar = (pcg) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }

    public final yjh c0(oz7 oz7Var, d8g d8gVar, int i, int i2) {
        yjh o1gVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, d8gVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = keh.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof yjh) {
                o1gVar = (yjh) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }

    public final yjh d0(oz7 oz7Var, oz7 oz7Var2, d8g d8gVar, int i, int i2) {
        yjh o1gVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, oz7Var2);
        pig.d(R, d8gVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = keh.b;
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof yjh) {
                o1gVar = (yjh) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return o1gVar;
    }
}
