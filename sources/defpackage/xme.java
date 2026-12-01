package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xme extends c4 {
    public static final Parcelable.Creator<xme> CREATOR = new w8e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public xme(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.c(parcel, 3, this.c);
        u3f.s(parcel, r);
    }
}
