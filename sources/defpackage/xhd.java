package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xhd extends c4 {
    public static final Parcelable.Creator<xhd> CREATOR = new ffd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public xhd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
