package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x07 extends c4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final zl6 e = new zl6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<x07> CREATOR = new img((byte) 1);

    public x07(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x07)) {
            return false;
        }
        x07 x07Var = (x07) obj;
        if (this.a == x07Var.a && this.b == x07Var.b && this.c == x07Var.c && this.d == x07Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        n0i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.s(parcel, r);
    }
}
