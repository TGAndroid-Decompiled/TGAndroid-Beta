package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class xue extends c4 {
    public static final Parcelable.Creator<xue> CREATOR = new rpe((byte) 17);
    public Bundle a;
    public da4[] b;
    public int c;
    public eu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.b(parcel, 1, this.a);
        m1f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        m1f.k(parcel, 4, this.d, i);
        m1f.s(parcel, r);
    }
}
