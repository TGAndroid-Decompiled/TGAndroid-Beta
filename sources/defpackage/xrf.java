package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xrf extends c4 {
    public static final Parcelable.Creator<xrf> CREATOR = new iff((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final cff[] h;
    public final String n;
    public final ouf r;

    public xrf(String str, String str2, boolean z, int i, boolean z2, String str3, cff[] cffVarArr, String str4, ouf oufVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = cffVarArr;
        this.n = str4;
        this.r = oufVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xrf)) {
            return false;
        }
        xrf xrfVar = (xrf) obj;
        if (this.c == xrfVar.c && this.d == xrfVar.d && this.e == xrfVar.e && x5f.a(this.a, xrfVar.a) && x5f.a(this.b, xrfVar.b) && x5f.a(this.f, xrfVar.f) && x5f.a(this.n, xrfVar.n) && x5f.a(this.r, xrfVar.r) && Arrays.equals(this.h, xrfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.l(parcel, 6, this.f);
        c9f.o(parcel, 7, this.h, i);
        c9f.l(parcel, 11, this.n);
        c9f.k(parcel, 12, this.r, i);
        c9f.s(parcel, r);
    }
}
