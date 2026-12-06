package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class x6f {
    public static sz9 a(byte[] bArr, Parcelable.Creator creator) {
        r4f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        sz9 sz9Var = (sz9) creator.createFromParcel(obtain);
        obtain.recycle();
        return sz9Var;
    }
}
