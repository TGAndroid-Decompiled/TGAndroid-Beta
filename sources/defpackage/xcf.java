package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xcf extends c4 {
    public static final Parcelable.Creator<xcf> CREATOR = new zcf((byte) 4);
    public final byte[] a;

    public xcf(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
