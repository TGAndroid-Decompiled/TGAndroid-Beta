package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xg0 extends c4 {
    public static final Parcelable.Creator<xg0> CREATOR = new sjh((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        int i2 = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        wwh.s(parcel, r);
    }
}
