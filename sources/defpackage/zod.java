package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zod extends c4 implements Parcelable {
    public static final Parcelable.Creator<zod> CREATOR = new vjd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public zod(String str, String str2, String str3) {
        x1f.h(str);
        this.a = str;
        x1f.h(str2);
        this.b = str2;
        x1f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zod)) {
            return false;
        }
        zod zodVar = (zod) obj;
        if (this.a.equals(zodVar.a) && s0f.a(zodVar.b, this.b) && s0f.a(zodVar.c, this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return m00.k(psb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
