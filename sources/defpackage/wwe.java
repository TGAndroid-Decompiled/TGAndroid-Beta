package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wwe extends c4 {
    public static final Parcelable.Creator<wwe> CREATOR = new xwe((byte) 6);
    public final byte[] a;

    public wwe(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
