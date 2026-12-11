package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zf0 extends c4 {
    public static final Parcelable.Creator<zf0> CREATOR = new fce((byte) 24);
    public String E;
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
    public String w;
    public String x;
    public String y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.l(parcel, 6, this.e);
        i7f.l(parcel, 7, this.f);
        i7f.l(parcel, 8, this.h);
        i7f.l(parcel, 9, this.n);
        i7f.l(parcel, 10, this.r);
        i7f.l(parcel, 11, this.s);
        i7f.l(parcel, 12, this.w);
        i7f.l(parcel, 13, this.x);
        i7f.l(parcel, 14, this.y);
        i7f.l(parcel, 15, this.E);
        i7f.s(parcel, r);
    }
}
