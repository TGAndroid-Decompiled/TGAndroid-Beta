package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z2e extends c4 {
    public static final Parcelable.Creator<z2e> CREATOR = new k5e((byte) 15);
    public final long a;
    public final yk5[] b;
    public final int c;
    public final boolean d;

    public z2e(long j, yk5[] yk5VarArr, int i, boolean z) {
        this.a = j;
        this.b = yk5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        o9f.o(parcel, 3, this.b, i);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o9f.s(parcel, r);
    }
}
