package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class yg0 extends c4 {
    public static final Parcelable.Creator<yg0> CREATOR = new sbg((byte) 14);
    public qg0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public rg0 f;
    public ug0 h;
    public vg0 n;
    public xg0 r;
    public wg0 s;
    public sg0 w;
    public og0 x;
    public pg0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        int i3 = this.d;
        wwh.q(parcel, 5, 4);
        parcel.writeInt(i3);
        wwh.o(parcel, 6, this.e, i);
        wwh.k(parcel, 7, this.f, i);
        wwh.k(parcel, 8, this.h, i);
        wwh.k(parcel, 9, this.n, i);
        wwh.k(parcel, 10, this.r, i);
        wwh.k(parcel, 11, this.s, i);
        wwh.k(parcel, 12, this.w, i);
        wwh.k(parcel, 13, this.x, i);
        wwh.k(parcel, 14, this.y, i);
        wwh.k(parcel, 15, this.H, i);
        wwh.c(parcel, 16, this.I);
        boolean z = this.J;
        wwh.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.s(parcel, r);
    }
}
