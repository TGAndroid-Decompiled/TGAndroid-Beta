package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wic extends c4 {
    public static final Parcelable.Creator<wic> CREATOR = new p07((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public wic(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wic)) {
            return false;
        }
        wic wicVar = (wic) obj;
        if (this.a == wicVar.a && uu5.a(this.b, wicVar.b) && this.c == wicVar.c) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.l(parcel, 2, this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.s(parcel, r);
    }
}
