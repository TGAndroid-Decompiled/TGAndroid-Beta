package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ynf extends c4 {
    public static final Parcelable.Creator<ynf> CREATOR = new kbf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final ebf[] h;
    public final String n;
    public final pqf r;

    public ynf(String str, String str2, boolean z, int i, boolean z2, String str3, ebf[] ebfVarArr, String str4, pqf pqfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = ebfVarArr;
        this.n = str4;
        this.r = pqfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ynf)) {
            return false;
        }
        ynf ynfVar = (ynf) obj;
        if (this.c == ynfVar.c && this.d == ynfVar.d && this.e == ynfVar.e && p1f.a(this.a, ynfVar.a) && p1f.a(this.b, ynfVar.b) && p1f.a(this.f, ynfVar.f) && p1f.a(this.n, ynfVar.n) && p1f.a(this.r, ynfVar.r) && Arrays.equals(this.h, ynfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.l(parcel, 6, this.f);
        v4f.o(parcel, 7, this.h, i);
        v4f.l(parcel, 11, this.n);
        v4f.k(parcel, 12, this.r, i);
        v4f.s(parcel, r);
    }
}
