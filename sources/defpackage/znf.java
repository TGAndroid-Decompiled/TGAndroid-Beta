package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class znf extends c4 {
    public static final Parcelable.Creator<znf> CREATOR = new lbf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final fbf[] h;
    public final String n;
    public final qqf r;

    public znf(String str, String str2, boolean z, int i, boolean z2, String str3, fbf[] fbfVarArr, String str4, qqf qqfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = fbfVarArr;
        this.n = str4;
        this.r = qqfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof znf)) {
            return false;
        }
        znf znfVar = (znf) obj;
        if (this.c == znfVar.c && this.d == znfVar.d && this.e == znfVar.e && q1f.a(this.a, znfVar.a) && q1f.a(this.b, znfVar.b) && q1f.a(this.f, znfVar.f) && q1f.a(this.n, znfVar.n) && q1f.a(this.r, znfVar.r) && Arrays.equals(this.h, znfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.l(parcel, 6, this.f);
        w4f.o(parcel, 7, this.h, i);
        w4f.l(parcel, 11, this.n);
        w4f.k(parcel, 12, this.r, i);
        w4f.s(parcel, r);
    }
}
