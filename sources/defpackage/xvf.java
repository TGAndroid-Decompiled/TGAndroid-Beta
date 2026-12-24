package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xvf extends c4 {
    public static final Parcelable.Creator<xvf> CREATOR = new zyf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static xvf b(ue3 ue3Var) {
        ?? obj = new Object();
        ae0 ae0Var = (ae0) ue3Var.b;
        obj.a = ae0Var.a;
        obj.b = ae0Var.b;
        obj.e = ae0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = this.a;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        vcf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        vcf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        vcf.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        vcf.q(parcel, 6, 4);
        parcel.writeInt(i5);
        vcf.s(parcel, r);
    }
}
