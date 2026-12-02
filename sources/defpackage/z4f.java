package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class z4f {
    public static ay9 a(byte[] bArr, Parcelable.Creator creator) {
        v2f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        ay9 ay9Var = (ay9) creator.createFromParcel(obtain);
        obtain.recycle();
        return ay9Var;
    }
}
