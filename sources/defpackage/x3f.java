package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x3f extends c4 {
    public static final Parcelable.Creator<x3f> CREATOR = new xpe((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public x3f(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.c(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
