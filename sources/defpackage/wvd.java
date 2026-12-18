package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class wvd extends c4 {
    public static final Parcelable.Creator<wvd> CREATOR = new evd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public ws d;
    public int e;
    public h0e f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wvd)) {
            return false;
        }
        wvd wvdVar = (wvd) obj;
        if (this.a == wvdVar.a && this.b == wvdVar.b && this.c == wvdVar.c && vf1.d(this.d, wvdVar.d) && this.e == wvdVar.e) {
            h0e h0eVar = this.f;
            if (vf1.d(h0eVar, h0eVar) && this.h == wvdVar.h) {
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
        int r = hkf.r(parcel, 20293);
        double d = this.a;
        hkf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        hkf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        hkf.k(parcel, 5, this.d, i);
        int i3 = this.e;
        hkf.q(parcel, 6, 4);
        parcel.writeInt(i3);
        hkf.k(parcel, 7, this.f, i);
        double d2 = this.h;
        hkf.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        hkf.s(parcel, r);
    }
}
