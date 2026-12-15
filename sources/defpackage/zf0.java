package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zf0 extends c4 {
    public static final Parcelable.Creator<zf0> CREATOR = new m5e((byte) 16);
    public dg0 a;
    public String b;
    public String c;
    public eg0[] d;
    public bg0[] e;
    public String[] f;
    public wf0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.o(parcel, 5, this.d, i);
        q9f.o(parcel, 6, this.e, i);
        q9f.m(parcel, 7, this.f);
        q9f.o(parcel, 8, this.h, i);
        q9f.s(parcel, r);
    }
}
