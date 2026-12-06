package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xi5 extends c4 {
    public static final Parcelable.Creator<xi5> CREATOR = new mtd((byte) 3);
    public final String a;
    public final byte[] b;
    public final int c;

    public xi5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.c(parcel, 3, this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
