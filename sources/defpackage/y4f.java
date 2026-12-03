package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class y4f {
    public static zx9 a(byte[] bArr, Parcelable.Creator creator) {
        u2f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        zx9 zx9Var = (zx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return zx9Var;
    }
}
