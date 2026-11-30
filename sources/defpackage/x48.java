package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class x48 extends c4 {
    public static final Parcelable.Creator<x48> CREATOR = new xqe((byte) 7);
    public final int a;
    public final Float b;

    public x48(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        r0f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x48)) {
            return false;
        }
        x48 x48Var = (x48) obj;
        if (this.a == x48Var.a && nze.a(this.b, x48Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.a + " length=" + this.b + "]";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.e(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
