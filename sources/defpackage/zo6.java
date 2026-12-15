package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zo6 extends c4 {
    public static final Parcelable.Creator<zo6> CREATOR = new xwe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.l(parcel, 3, this.b);
        double d = this.c;
        c9f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        c9f.l(parcel, 5, this.d);
        long j = this.e;
        c9f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        c9f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        c9f.s(parcel, r);
    }
}
