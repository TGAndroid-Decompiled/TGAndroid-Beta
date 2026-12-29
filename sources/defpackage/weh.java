package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class weh extends c4 {
    public static final Parcelable.Creator<weh> CREATOR = new o4h((byte) 13);
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public weh(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof weh)) {
            return false;
        }
        return ((weh) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder n = mob.n("Node{", this.b, ", id=", this.a, ", hops=");
        n.append(this.c);
        n.append(", isNearby=");
        n.append(this.d);
        n.append("}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.s(parcel, r);
    }
}
