package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zm6 extends c4 {
    public static final Parcelable.Creator<zm6> CREATOR = new fdf((byte) 20);
    public ArrayList E;
    public String F;
    public String G;
    public ArrayList H;
    public boolean I;
    public ArrayList J;
    public ArrayList K;
    public ArrayList L;
    public xm6 M;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public int w;
    public ArrayList x;
    public jzb y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.l(parcel, 7, this.f);
        u6f.l(parcel, 8, this.h);
        u6f.l(parcel, 9, this.n);
        u6f.l(parcel, 10, this.r);
        u6f.l(parcel, 11, this.s);
        int i2 = this.w;
        u6f.q(parcel, 12, 4);
        parcel.writeInt(i2);
        u6f.p(parcel, 13, this.x);
        u6f.k(parcel, 14, this.y, i);
        u6f.p(parcel, 15, this.E);
        u6f.l(parcel, 16, this.F);
        u6f.l(parcel, 17, this.G);
        u6f.p(parcel, 18, this.H);
        boolean z = this.I;
        u6f.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.p(parcel, 20, this.J);
        u6f.p(parcel, 21, this.K);
        u6f.p(parcel, 22, this.L);
        u6f.k(parcel, 23, this.M, i);
        u6f.s(parcel, r);
    }
}
