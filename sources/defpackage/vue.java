package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vue extends c4 {
    public static final Parcelable.Creator<vue> CREATOR = new tue((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public vue(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vue.class != obj.getClass()) {
            return false;
        }
        vue vueVar = (vue) obj;
        if (this.a == vueVar.a && this.b == vueVar.b && this.c.equals(vueVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return f10.k(gu2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.l(parcel, 4, this.c);
        u6f.s(parcel, r);
    }
}
