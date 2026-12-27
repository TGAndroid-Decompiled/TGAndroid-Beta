package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class yj0 extends c4 {
    public static final Parcelable.Creator<yj0> CREATOR = new bdf((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public yj0(boolean z, byte[] bArr, String str) {
        if (z) {
            g4h.h(bArr);
            g4h.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj0)) {
            return false;
        }
        yj0 yj0Var = (yj0) obj;
        if (this.a == yj0Var.a && Arrays.equals(this.b, yj0Var.b) && Objects.equals(this.c, yj0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.c(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
