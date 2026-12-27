package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xhh extends c4 {
    public static final Parcelable.Creator<xhh> CREATOR = new vbh((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public xhh(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        g6h.l(parcel, 3, this.c);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
