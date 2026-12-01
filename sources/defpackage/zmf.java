package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zmf extends c4 {
    public static final Parcelable.Creator<zmf> CREATOR = new laf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final faf[] h;
    public final String n;
    public final qpf r;

    public zmf(String str, String str2, boolean z, int i, boolean z2, String str3, faf[] fafVarArr, String str4, qpf qpfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = fafVarArr;
        this.n = str4;
        this.r = qpfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zmf)) {
            return false;
        }
        zmf zmfVar = (zmf) obj;
        if (this.c == zmfVar.c && this.d == zmfVar.d && this.e == zmfVar.e && s0f.a(this.a, zmfVar.a) && s0f.a(this.b, zmfVar.b) && s0f.a(this.f, zmfVar.f) && s0f.a(this.n, zmfVar.n) && s0f.a(this.r, zmfVar.r) && Arrays.equals(this.h, zmfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.l(parcel, 6, this.f);
        y3f.o(parcel, 7, this.h, i);
        y3f.l(parcel, 11, this.n);
        y3f.k(parcel, 12, this.r, i);
        y3f.s(parcel, r);
    }
}
