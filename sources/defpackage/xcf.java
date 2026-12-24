package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class xcf {
    public static j3a a(byte[] bArr, Parcelable.Creator creator) {
        raf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        j3a j3aVar = (j3a) creator.createFromParcel(obtain);
        obtain.recycle();
        return j3aVar;
    }
}
