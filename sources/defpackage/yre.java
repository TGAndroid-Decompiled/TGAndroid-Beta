package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yre extends c4 {
    public static final Parcelable.Creator<yre> CREATOR = new xde((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public yre(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.c(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
