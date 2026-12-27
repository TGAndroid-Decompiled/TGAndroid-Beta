package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zie extends c4 {
    public static final Parcelable.Creator<zie> CREATOR = new oa7((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public zie(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zie)) {
            return false;
        }
        zie zieVar = (zie) obj;
        if (this.a == zieVar.a && i46.a(this.b, zieVar.b) && this.c == zieVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return sw2.k(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        g6h.s(parcel, r);
    }
}
