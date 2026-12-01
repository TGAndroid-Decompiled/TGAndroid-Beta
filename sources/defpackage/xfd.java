package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class xfd extends c4 {
    public static final Parcelable.Creator<xfd> CREATOR = new efd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vr d;
    public int e;
    public mkd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xfd)) {
            return false;
        }
        xfd xfdVar = (xfd) obj;
        if (this.a == xfdVar.a && this.b == xfdVar.b && this.c == xfdVar.c && ee1.d(this.d, xfdVar.d) && this.e == xfdVar.e) {
            mkd mkdVar = this.f;
            if (ee1.d(mkdVar, mkdVar) && this.h == xfdVar.h) {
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
        int r = x3f.r(parcel, 20293);
        double d = this.a;
        x3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        x3f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        x3f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        x3f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        x3f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        x3f.s(parcel, r);
    }
}
