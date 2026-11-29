package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xgc extends c4 {
    public static final Parcelable.Creator<xgc> CREATOR = new jz6((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public xgc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgc)) {
            return false;
        }
        xgc xgcVar = (xgc) obj;
        if (this.a == xgcVar.a && pt5.a(this.b, xgcVar.b) && this.c == xgcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ht2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
