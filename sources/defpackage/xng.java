package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xng extends c4 {
    public static final Parcelable.Creator<xng> CREATOR = new mag((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public xng(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        g6h.l(parcel, 4, this.a);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
