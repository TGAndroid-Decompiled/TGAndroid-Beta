package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w0f extends c4 {
    public static final Parcelable.Creator<w0f> CREATOR = new roe((byte) 17);
    public final int a;
    public final kfe b;

    public w0f(int i, kfe kfeVar) {
        this.a = i;
        this.b = kfeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
