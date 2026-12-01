package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ymf extends c4 {
    public static final Parcelable.Creator<ymf> CREATOR = new kaf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final eaf[] h;
    public final String n;
    public final ppf r;

    public ymf(String str, String str2, boolean z, int i, boolean z2, String str3, eaf[] eafVarArr, String str4, ppf ppfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = eafVarArr;
        this.n = str4;
        this.r = ppfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ymf)) {
            return false;
        }
        ymf ymfVar = (ymf) obj;
        if (this.c == ymfVar.c && this.d == ymfVar.d && this.e == ymfVar.e && r0f.a(this.a, ymfVar.a) && r0f.a(this.b, ymfVar.b) && r0f.a(this.f, ymfVar.f) && r0f.a(this.n, ymfVar.n) && r0f.a(this.r, ymfVar.r) && Arrays.equals(this.h, ymfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        x3f.l(parcel, 6, this.f);
        x3f.o(parcel, 7, this.h, i);
        x3f.l(parcel, 11, this.n);
        x3f.k(parcel, 12, this.r, i);
        x3f.s(parcel, r);
    }
}
