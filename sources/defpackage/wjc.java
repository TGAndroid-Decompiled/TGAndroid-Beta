package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wjc extends c4 {
    public static final Parcelable.Creator<wjc> CREATOR = new k17((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public wjc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wjc)) {
            return false;
        }
        wjc wjcVar = (wjc) obj;
        if (this.a == wjcVar.a && qv5.a(this.b, wjcVar.b) && this.c == wjcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return zt2.i(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
