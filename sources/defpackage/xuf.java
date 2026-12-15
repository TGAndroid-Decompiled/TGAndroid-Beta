package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xuf extends c4 {
    public static final Parcelable.Creator<xuf> CREATOR = new uff((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public xuf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        o9f.s(parcel, r);
    }
}
