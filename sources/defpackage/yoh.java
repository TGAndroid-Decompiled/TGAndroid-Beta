package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class yoh extends c4 {
    public static final Parcelable.Creator<yoh> CREATOR = new sjh((byte) 17);
    public Bundle a;
    public sc4[] b;
    public int c;
    public xu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.b(parcel, 1, this.a);
        wwh.o(parcel, 2, this.b, i);
        int i2 = this.c;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(i2);
        wwh.k(parcel, 4, this.d, i);
        wwh.s(parcel, r);
    }
}
