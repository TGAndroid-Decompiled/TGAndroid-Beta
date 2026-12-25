package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y8f extends c4 {
    public static final Parcelable.Creator<y8f> CREATOR = new w8f((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public y8f(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y8f.class != obj.getClass()) {
            return false;
        }
        y8f y8fVar = (y8f) obj;
        if (this.a == y8fVar.a && this.b == y8fVar.b && this.c.equals(y8fVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return y50.k(yw2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.l(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
