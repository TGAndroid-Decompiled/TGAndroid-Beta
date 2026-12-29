package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yhh extends c4 {
    public static final Parcelable.Creator<yhh> CREATOR = new o4h((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public yhh(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        n0i.l(parcel, 4, this.a);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
