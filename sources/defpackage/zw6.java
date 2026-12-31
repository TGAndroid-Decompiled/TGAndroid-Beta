package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zw6 extends e4 {
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public static final ii6 e = new ii6("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<zw6> CREATOR = new xtg((byte) 1);

    public zw6(long j, long j2, boolean z, boolean z2) {
        this.a = Math.max(j, 0L);
        this.b = Math.max(j2, 0L);
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw6)) {
            return false;
        }
        zw6 zw6Var = (zw6) obj;
        if (this.a == zw6Var.a && this.b == zw6Var.b && this.c == zw6Var.c && this.d == zw6Var.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        o8i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.s(parcel, r);
    }
}
