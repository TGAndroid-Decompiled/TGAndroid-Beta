package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class zf0 extends c4 {
    public static final Parcelable.Creator<zf0> CREATOR = new lhd((byte) 14);
    public rf0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public sf0 f;
    public vf0 h;
    public wf0 n;
    public yf0 r;
    public xf0 s;
    public tf0 w;
    public pf0 x;
    public qf0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        int i3 = this.d;
        m1f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        m1f.o(parcel, 6, this.e, i);
        m1f.k(parcel, 7, this.f, i);
        m1f.k(parcel, 8, this.h, i);
        m1f.k(parcel, 9, this.n, i);
        m1f.k(parcel, 10, this.r, i);
        m1f.k(parcel, 11, this.s, i);
        m1f.k(parcel, 12, this.w, i);
        m1f.k(parcel, 13, this.x, i);
        m1f.k(parcel, 14, this.y, i);
        m1f.k(parcel, 15, this.E, i);
        m1f.c(parcel, 16, this.F);
        boolean z = this.G;
        m1f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.s(parcel, r);
    }
}
