package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class x7g extends c4 {
    public static final Parcelable.Creator<x7g> CREATOR = new f7g((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public ht d;
    public int e;
    public kcg f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x7g)) {
            return false;
        }
        x7g x7gVar = (x7g) obj;
        if (this.a == x7gVar.a && this.b == x7gVar.b && this.c == x7gVar.c && gf1.d(this.d, x7gVar.d) && this.e == x7gVar.e) {
            kcg kcgVar = this.f;
            if (gf1.d(kcgVar, kcgVar) && this.h == x7gVar.h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, Double.valueOf(this.h)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.a));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        double d = this.a;
        wwh.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        wwh.q(parcel, 4, 4);
        parcel.writeInt(i2);
        wwh.k(parcel, 5, this.d, i);
        int i3 = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i3);
        wwh.k(parcel, 7, this.f, i);
        double d2 = this.h;
        wwh.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        wwh.s(parcel, r);
    }
}
