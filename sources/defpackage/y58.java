package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public class y58 extends c4 {
    public static final Parcelable.Creator<y58> CREATOR = new wre((byte) 7);
    public final int a;
    public final Float b;

    public y58(int i, Float f) {
        boolean z = true;
        if (i != 1 && (f == null || f.floatValue() < 0.0f)) {
            z = false;
        }
        t1f.a("Invalid PatternItem: type=" + i + " length=" + f, z);
        this.a = i;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y58)) {
            return false;
        }
        y58 y58Var = (y58) obj;
        if (this.a == y58Var.a && o0f.a(this.b, y58Var.b)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.e(parcel, 3, this.b);
        u3f.s(parcel, r);
    }
}
