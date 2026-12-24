package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class vv6 extends c4 {
    public static final Parcelable.Creator<vv6> CREATOR = new psf((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public tv6 P;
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
    public kcc y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.l(parcel, 7, this.f);
        umf.l(parcel, 8, this.h);
        umf.l(parcel, 9, this.n);
        umf.l(parcel, 10, this.r);
        umf.l(parcel, 11, this.s);
        int i2 = this.w;
        umf.q(parcel, 12, 4);
        parcel.writeInt(i2);
        umf.p(parcel, 13, this.x);
        umf.k(parcel, 14, this.y, i);
        umf.p(parcel, 15, this.H);
        umf.l(parcel, 16, this.I);
        umf.l(parcel, 17, this.J);
        umf.p(parcel, 18, this.K);
        boolean z = this.L;
        umf.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.p(parcel, 20, this.M);
        umf.p(parcel, 21, this.N);
        umf.p(parcel, 22, this.O);
        umf.k(parcel, 23, this.P, i);
        umf.s(parcel, r);
    }
}
