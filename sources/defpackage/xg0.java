package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xg0 extends c4 {
    public static final Parcelable.Creator<xg0> CREATOR = new mnh((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        int i2 = this.c;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        n0i.s(parcel, r);
    }
}
