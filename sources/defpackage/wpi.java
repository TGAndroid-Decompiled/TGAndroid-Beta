package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wpi extends e4 {
    public static final Parcelable.Creator<wpi> CREATOR = new kdi((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final edi[] h;
    public final String n;
    public final nsi r;

    public wpi(String str, String str2, boolean z, int i, boolean z2, String str3, edi[] ediVarArr, String str4, nsi nsiVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = ediVarArr;
        this.n = str4;
        this.r = nsiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wpi)) {
            return false;
        }
        wpi wpiVar = (wpi) obj;
        if (this.c == wpiVar.c && this.d == wpiVar.d && this.e == wpiVar.e && t5i.a(this.a, wpiVar.a) && t5i.a(this.b, wpiVar.b) && t5i.a(this.f, wpiVar.f) && t5i.a(this.n, wpiVar.n) && t5i.a(this.r, wpiVar.r) && Arrays.equals(this.h, wpiVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.l(parcel, 6, this.f);
        o8i.o(parcel, 7, this.h, i);
        o8i.l(parcel, 11, this.n);
        o8i.k(parcel, 12, this.r, i);
        o8i.s(parcel, r);
    }
}
