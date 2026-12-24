package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zf0 extends c4 {
    public static final Parcelable.Creator<zf0> CREATOR = new u8e((byte) 16);
    public dg0 a;
    public String b;
    public String c;
    public eg0[] d;
    public bg0[] e;
    public String[] f;
    public wf0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.o(parcel, 5, this.d, i);
        vcf.o(parcel, 6, this.e, i);
        vcf.m(parcel, 7, this.f);
        vcf.o(parcel, 8, this.h, i);
        vcf.s(parcel, r);
    }
}
