package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vxh extends c4 {
    public static final Parcelable.Creator<vxh> CREATOR = new mnh((byte) 20);
    public final byte[] a;

    public vxh(byte[] bArr) {
        this.a = bArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
