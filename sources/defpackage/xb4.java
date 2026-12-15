package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xb4 extends c4 {
    public static final Parcelable.Creator<xb4> CREATOR = new dpd((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public xb4(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        if (j == -1) {
            return this.b;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xb4) {
            xb4 xb4Var = (xb4) obj;
            if (h6f.a(this.a, xb4Var.a) && b() == xb4Var.b() && this.d == xb4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        xt4 xt4Var = new xt4(this);
        xt4Var.e(this.a, "name");
        xt4Var.e(Long.valueOf(b()), "version");
        xt4Var.e(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return xt4Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        m9f.q(parcel, 3, 8);
        parcel.writeLong(b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        m9f.s(parcel, r);
    }

    public xb4(String str, long j) {
        this(str, -1, j, false);
    }
}
