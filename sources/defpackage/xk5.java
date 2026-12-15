package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xk5 extends c4 {
    public static final Parcelable.Creator<xk5> CREATOR = new zvd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public xk5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.c(parcel, 3, this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
