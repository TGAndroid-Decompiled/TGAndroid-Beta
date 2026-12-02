package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yse extends c4 {
    public static final Parcelable.Creator<yse> CREATOR = new zse((byte) 6);
    public final byte[] a;

    public yse(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
