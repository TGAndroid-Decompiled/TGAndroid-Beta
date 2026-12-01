package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zic extends c4 {
    public static final Parcelable.Creator<zic> CREATOR = new q07((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public zic(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zic)) {
            return false;
        }
        zic zicVar = (zic) obj;
        if (this.a == zicVar.a && vu5.a(this.b, zicVar.b) && this.c == zicVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return et2.j(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.l(parcel, 2, this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
