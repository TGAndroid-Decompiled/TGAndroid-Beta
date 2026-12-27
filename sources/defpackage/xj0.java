package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xj0 extends c4 {
    public static final Parcelable.Creator<xj0> CREATOR = new bdf((byte) 20);
    public final boolean a;
    public final String b;

    public xj0(String str, boolean z) {
        if (z) {
            g4h.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj0)) {
            return false;
        }
        xj0 xj0Var = (xj0) obj;
        if (this.a == xj0Var.a && a3h.a(this.b, xj0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.l(parcel, 2, this.b);
        g6h.s(parcel, r);
    }
}
