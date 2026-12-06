package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ym6 extends c4 {
    public static final Parcelable.Creator<ym6> CREATOR = new tue((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 3, this.b);
        double d = this.c;
        u6f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        u6f.l(parcel, 5, this.d);
        long j = this.e;
        u6f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        u6f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        u6f.s(parcel, r);
    }
}
