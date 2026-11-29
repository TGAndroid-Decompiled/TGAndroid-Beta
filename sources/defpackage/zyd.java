package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zyd extends c4 {
    public static final Parcelable.Creator<zyd> CREATOR = new rxd((byte) 3);
    public final int a;
    public final rgd b;

    public zyd(int i, rgd rgdVar) {
        this.a = i;
        this.b = rgdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
