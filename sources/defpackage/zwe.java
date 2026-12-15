package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zwe extends c4 {
    public static final Parcelable.Creator<zwe> CREATOR = new xwe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public zwe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zwe.class != obj.getClass()) {
            return false;
        }
        zwe zweVar = (zwe) obj;
        if (this.a == zweVar.a && this.b == zweVar.b && this.c.equals(zweVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return o40.l(zu2.n("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9f.l(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
