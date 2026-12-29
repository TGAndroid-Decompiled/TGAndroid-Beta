package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class yg0 extends c4 {
    public static final Parcelable.Creator<yg0> CREATOR = new mfg((byte) 14);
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
        int r = n0i.r(parcel, 20293);
        int i2 = this.a;
        n0i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        int i3 = this.d;
        n0i.q(parcel, 5, 4);
        parcel.writeInt(i3);
        n0i.o(parcel, 6, this.e, i);
        n0i.k(parcel, 7, this.f, i);
        n0i.k(parcel, 8, this.h, i);
        n0i.k(parcel, 9, this.n, i);
        n0i.k(parcel, 10, this.r, i);
        n0i.k(parcel, 11, this.s, i);
        n0i.k(parcel, 12, this.w, i);
        n0i.k(parcel, 13, this.x, i);
        n0i.k(parcel, 14, this.y, i);
        n0i.k(parcel, 15, this.H, i);
        n0i.c(parcel, 16, this.I);
        boolean z = this.J;
        n0i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.s(parcel, r);
    }
}
