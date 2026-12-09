package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wdf extends c4 {
    public static final Parcelable.Creator<wdf> CREATOR = new ydf((byte) 4);
    public final byte[] a;

    public wdf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
