package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class wgd extends c4 {
    public static final Parcelable.Creator<wgd> CREATOR = new dgd((byte) 10);
    public double a;
    public boolean b;
    public int c;
    public js d;
    public int e;
    public mld f;
    public double h;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wgd)) {
            return false;
        }
        wgd wgdVar = (wgd) obj;
        if (this.a == wgdVar.a && this.b == wgdVar.b && this.c == wgdVar.c && re1.d(this.d, wgdVar.d) && this.e == wgdVar.e) {
            mld mldVar = this.f;
            if (re1.d(mldVar, mldVar) && this.h == wgdVar.h) {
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
        int r = v4f.r(parcel, 20293);
        double d = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.b;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.c;
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        v4f.k(parcel, 5, this.d, i);
        int i3 = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        v4f.k(parcel, 7, this.f, i);
        double d2 = this.h;
        v4f.q(parcel, 8, 8);
        parcel.writeDouble(d2);
        v4f.s(parcel, r);
    }
}
