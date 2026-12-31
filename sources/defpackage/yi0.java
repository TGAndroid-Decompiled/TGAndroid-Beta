package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yi0 extends e4 {
    public static final Parcelable.Creator<yi0> CREATOR = new veg((byte) 20);
    public final boolean a;
    public final String b;

    public yi0(String str, boolean z) {
        if (z) {
            z6i.h(str);
        }
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi0)) {
            return false;
        }
        yi0 yi0Var = (yi0) obj;
        if (this.a == yi0Var.a && t5i.a(this.b, yi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.l(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
