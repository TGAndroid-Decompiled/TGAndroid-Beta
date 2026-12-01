package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yre extends c4 {
    public static final Parcelable.Creator<yre> CREATOR = new wre((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public yre(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yre.class != obj.getClass()) {
            return false;
        }
        yre yreVar = (yre) obj;
        if (this.a == yreVar.a && this.b == yreVar.b && this.c.equals(yreVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return m00.k(et2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.l(parcel, 4, this.c);
        u3f.s(parcel, r);
    }
}
