package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class xf0 extends c4 {
    public static final Parcelable.Creator<xf0> CREATOR = new ukd((byte) 14);
    public pf0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public qf0 f;
    public tf0 h;
    public uf0 n;
    public wf0 r;
    public vf0 s;
    public rf0 w;
    public nf0 x;
    public of0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        int i3 = this.d;
        v4f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        v4f.o(parcel, 6, this.e, i);
        v4f.k(parcel, 7, this.f, i);
        v4f.k(parcel, 8, this.h, i);
        v4f.k(parcel, 9, this.n, i);
        v4f.k(parcel, 10, this.r, i);
        v4f.k(parcel, 11, this.s, i);
        v4f.k(parcel, 12, this.w, i);
        v4f.k(parcel, 13, this.x, i);
        v4f.k(parcel, 14, this.y, i);
        v4f.k(parcel, 15, this.E, i);
        v4f.c(parcel, 16, this.F);
        boolean z = this.G;
        v4f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.s(parcel, r);
    }
}
