package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z50 extends a60 {
    public static final Parcelable.Creator<z50> CREATOR = new zse((byte) 25);
    public final s64 a;
    public final String b;
    public final int c;

    public z50(int i, int i2, String str) {
        try {
            this.a = s64.a(i);
            this.b = str;
            this.c = i2;
        } catch (r64 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z50)) {
            return false;
        }
        z50 z50Var = (z50) obj;
        if (!q1f.a(this.a, z50Var.a) || !q1f.a(this.b, z50Var.b) || !q1f.a(Integer.valueOf(this.c), Integer.valueOf(z50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        ys9 ys9Var2 = new ys9((byte) 25, false);
        ((ys9) ys9Var.d).d = ys9Var2;
        ys9Var.d = ys9Var2;
        ys9Var2.c = valueOf;
        ys9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            ys9Var.B(str, "errorMessage");
        }
        return ys9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        byte b = this.a.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(b);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
