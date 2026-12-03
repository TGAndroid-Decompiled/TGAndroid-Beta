package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z50 extends a60 {
    public static final Parcelable.Creator<z50> CREATOR = new yse((byte) 25);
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
        if (!p1f.a(this.a, z50Var.a) || !p1f.a(this.b, z50Var.b) || !p1f.a(Integer.valueOf(this.c), Integer.valueOf(z50Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        xs9 xs9Var = new xs9(getClass().getSimpleName(), (byte) 26);
        String valueOf = String.valueOf((int) this.a.a);
        xs9 xs9Var2 = new xs9((byte) 25, false);
        ((xs9) xs9Var.d).d = xs9Var2;
        xs9Var.d = xs9Var2;
        xs9Var2.c = valueOf;
        xs9Var2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            xs9Var.B(str, "errorMessage");
        }
        return xs9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        byte b = this.a.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(b);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
