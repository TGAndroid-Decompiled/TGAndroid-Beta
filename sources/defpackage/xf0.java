package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xf0 extends c4 {
    public static final Parcelable.Creator<xf0> CREATOR = new nzd((byte) 20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        ucf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        ucf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        ucf.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        ucf.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        ucf.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        ucf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.l(parcel, 9, this.n);
        ucf.s(parcel, r);
    }
}
