package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xm6 extends c4 {
    public static final Parcelable.Creator<xm6> CREATOR = new tue((byte) 10);
    public String a;
    public ym6 b;
    public jzb c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.k(parcel, 5, this.c, i);
        u6f.s(parcel, r);
    }
}
