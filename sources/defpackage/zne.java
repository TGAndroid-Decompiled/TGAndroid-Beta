package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zne extends c4 {
    public static final Parcelable.Creator<zne> CREATOR = new y9e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public zne(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.c(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
