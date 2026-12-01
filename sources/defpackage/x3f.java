package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class x3f {
    public static gx9 a(byte[] bArr, Parcelable.Creator creator) {
        t1f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        gx9 gx9Var = (gx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return gx9Var;
    }
}
