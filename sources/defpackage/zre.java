package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zre extends c4 {
    public static final Parcelable.Creator<zre> CREATOR = new ase((byte) 6);
    public final byte[] a;

    public zre(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
