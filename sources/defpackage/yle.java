package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yle extends c4 {
    public static final Parcelable.Creator<yle> CREATOR = new w7e((byte) 26);
    public final int a;
    public final int b;
    public final byte[] c;

    public yle(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.c(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
