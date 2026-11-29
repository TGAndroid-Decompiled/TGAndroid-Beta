package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x3e extends c4 {
    public static final Parcelable.Creator<x3e> CREATOR = new rxd((byte) 25);
    public final int a;
    public final String b;

    public x3e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
