package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public abstract class wmf {
    public static qaa a(byte[] bArr, Parcelable.Creator creator) {
        zkf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        qaa qaaVar = (qaa) creator.createFromParcel(obtain);
        obtain.recycle();
        return qaaVar;
    }
}
