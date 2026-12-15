package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yk5 extends c4 {
    public static final Parcelable.Creator<yk5> CREATOR = new bwd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public yk5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.c(parcel, 3, this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.s(parcel, r);
    }
}
