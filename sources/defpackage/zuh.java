package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zuh extends e4 {
    public static final Parcelable.Creator<zuh> CREATOR = new avh((byte) 6);
    public final byte[] a;

    public zuh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
