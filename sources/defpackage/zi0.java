package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;
public final class zi0 extends e4 {
    public static final Parcelable.Creator<zi0> CREATOR = new veg((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public zi0(boolean z, byte[] bArr, String str) {
        if (z) {
            z6i.h(bArr);
            z6i.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi0)) {
            return false;
        }
        zi0 zi0Var = (zi0) obj;
        if (this.a == zi0Var.a && Arrays.equals(this.b, zi0Var.b) && Objects.equals(this.c, zi0Var.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.c(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
