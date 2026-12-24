package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xfe extends c4 {
    public static final Parcelable.Creator<xfe> CREATOR = new hie((byte) 15);
    public final long a;
    public final zq5[] b;
    public final int c;
    public final boolean d;

    public xfe(long j, zq5[] zq5VarArr, int i, boolean z) {
        this.a = j;
        this.b = zq5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        umf.o(parcel, 3, this.b, i);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        umf.s(parcel, r);
    }
}
