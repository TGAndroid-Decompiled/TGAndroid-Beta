package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class wkd extends c4 {
    public static final Parcelable.Creator<wkd> CREATOR = new dkd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public vs d;
    public int e;
    public lpd f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wkd)) {
            return false;
        }
        wkd wkdVar = (wkd) obj;
        if (this.a == wkdVar.a && this.b == wkdVar.b && this.c == wkdVar.c && ef1.d(this.d, wkdVar.d) && this.e == wkdVar.e) {
            lpd lpdVar = this.f;
            if (ef1.d(lpdVar, lpdVar) && this.h == wkdVar.h) {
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
        int r = c9f.r(parcel, 20293);
        double d = this.a;
        c9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        c9f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        c9f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        c9f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        c9f.s(parcel, r);
    }
}
