package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w5f extends c4 {
    public static final Parcelable.Creator<w5f> CREATOR = new mve((byte) 20);
    public final byte[] a;

    public w5f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a);
        r7f.s(parcel, r);
    }
}
