package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yqh extends c4 {
    public static final Parcelable.Creator<yqh> CREATOR = new vbh((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public yqh(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        g6h.s(parcel, r);
    }
}
