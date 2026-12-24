package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zq5 extends c4 {
    public static final Parcelable.Creator<zq5> CREATOR = new z8e((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public zq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.c(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
