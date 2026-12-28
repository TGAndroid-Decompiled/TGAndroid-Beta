package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class xwh {
    public static t0a a(byte[] bArr, Parcelable.Creator creator) {
        dvh.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        t0a t0aVar = (t0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return t0aVar;
    }
}
