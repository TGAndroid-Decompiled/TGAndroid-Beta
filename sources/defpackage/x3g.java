package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x3g extends c4 {
    public static final Parcelable.Creator<x3g> CREATOR = new l3g((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public x3g(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.s(parcel, r);
    }
}
