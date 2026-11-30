package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wlf extends c4 {
    public static final Parcelable.Creator<wlf> CREATOR = new i9f((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final c9f[] h;
    public final String n;
    public final nof r;

    public wlf(String str, String str2, boolean z, int i, boolean z2, String str3, c9f[] c9fVarArr, String str4, nof nofVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = c9fVarArr;
        this.n = str4;
        this.r = nofVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wlf)) {
            return false;
        }
        wlf wlfVar = (wlf) obj;
        if (this.c == wlfVar.c && this.d == wlfVar.d && this.e == wlfVar.e && nze.a(this.a, wlfVar.a) && nze.a(this.b, wlfVar.b) && nze.a(this.f, wlfVar.f) && nze.a(this.n, wlfVar.n) && nze.a(this.r, wlfVar.r) && Arrays.equals(this.h, wlfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u2f.l(parcel, 6, this.f);
        u2f.o(parcel, 7, this.h, i);
        u2f.l(parcel, 11, this.n);
        u2f.k(parcel, 12, this.r, i);
        u2f.s(parcel, r);
    }
}
