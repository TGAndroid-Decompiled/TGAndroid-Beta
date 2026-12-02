package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class xgd extends c4 {
    public static final Parcelable.Creator<xgd> CREATOR = new egd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public is d;
    public int e;
    public nld f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xgd)) {
            return false;
        }
        xgd xgdVar = (xgd) obj;
        if (this.a == xgdVar.a && this.b == xgdVar.b && this.c == xgdVar.c && qe1.d(this.d, xgdVar.d) && this.e == xgdVar.e) {
            nld nldVar = this.f;
            if (qe1.d(nldVar, nldVar) && this.h == xgdVar.h) {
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
        int r = w4f.r(parcel, 20293);
        double d = this.a;
        w4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        w4f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        w4f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        w4f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        w4f.s(parcel, r);
    }
}
