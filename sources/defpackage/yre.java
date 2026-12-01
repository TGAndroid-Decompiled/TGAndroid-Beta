package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yre extends c4 {
    public static final Parcelable.Creator<yre> CREATOR = new zre((byte) 6);
    public final byte[] a;

    public yre(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a);
        x3f.s(parcel, r);
    }
}
