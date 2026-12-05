package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wle extends c4 {
    public static final Parcelable.Creator<wle> CREATOR = new obe((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public wle(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wle)) {
            return false;
        }
        return ((wle) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder m = wub.m("Node{", this.b, ", id=", this.a, ", hops=");
        m.append(this.c);
        m.append(", isNearby=");
        m.append(this.d);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.s(parcel, r);
    }
}
