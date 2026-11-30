package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class ze0 extends c4 {
    public static final Parcelable.Creator<ze0> CREATOR = new zgd((byte) 14);
    public re0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public se0 f;
    public ve0 h;
    public we0 n;
    public ye0 r;
    public xe0 s;
    public te0 w;
    public pe0 x;
    public qe0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = this.a;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        int i3 = this.d;
        a1f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        a1f.o(parcel, 6, this.e, i);
        a1f.k(parcel, 7, this.f, i);
        a1f.k(parcel, 8, this.h, i);
        a1f.k(parcel, 9, this.n, i);
        a1f.k(parcel, 10, this.r, i);
        a1f.k(parcel, 11, this.s, i);
        a1f.k(parcel, 12, this.w, i);
        a1f.k(parcel, 13, this.x, i);
        a1f.k(parcel, 14, this.y, i);
        a1f.k(parcel, 15, this.E, i);
        a1f.c(parcel, 16, this.F);
        boolean z = this.G;
        a1f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.s(parcel, r);
    }
}
