package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xpf extends c4 {
    public static final Parcelable.Creator<xpf> CREATOR = new zsf((byte) 1);
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public static xpf b(uo3 uo3Var) {
        ?? obj = new Object();
        ud0 ud0Var = (ud0) uo3Var.b;
        obj.a = ud0Var.a;
        obj.b = ud0Var.b;
        obj.e = ud0Var.c;
        obj.c = 0;
        obj.d = 0L;
        return obj;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        long j = this.d;
        u6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        int i5 = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeInt(i5);
        u6f.s(parcel, r);
    }
}
