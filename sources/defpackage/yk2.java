package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yk2 extends c4 {
    public static final Parcelable.Creator<yk2> CREATOR = new y47((byte) 28);
    public final int a;
    public final String b;

    public yk2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yk2)) {
            return false;
        }
        yk2 yk2Var = (yk2) obj;
        if (yk2Var.a == this.a && kxh.a(yk2Var.b, this.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        int length = String.valueOf(i).length();
        String str = this.b;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.l(parcel, 2, this.b);
        n0i.s(parcel, r);
    }
}
