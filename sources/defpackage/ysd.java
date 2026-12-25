package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ysd extends c4 {
    public static final Parcelable.Creator<ysd> CREATOR = new msd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public ysd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.s(parcel, r);
    }
}
