package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y4f extends c4 {
    public static final Parcelable.Creator<y4f> CREATOR = new oue((byte) 20);
    public final byte[] a;

    public y4f(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 2, this.a);
        q6f.s(parcel, r);
    }
}
