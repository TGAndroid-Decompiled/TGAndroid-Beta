package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ye0 extends c4 {
    public static final Parcelable.Creator<ye0> CREATOR = new oqd((byte) 20);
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
        int r = u3f.r(parcel, 20293);
        int i2 = this.a;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        u3f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        u3f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.d;
        u3f.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        u3f.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        u3f.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        u3f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        u3f.l(parcel, 9, this.n);
        u3f.s(parcel, r);
    }
}
