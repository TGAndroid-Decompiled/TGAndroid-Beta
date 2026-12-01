package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yod extends c4 implements Parcelable {
    public static final Parcelable.Creator<yod> CREATOR = new ujd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public yod(String str, String str2, String str3) {
        w1f.h(str);
        this.a = str;
        w1f.h(str2);
        this.b = str2;
        w1f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yod)) {
            return false;
        }
        yod yodVar = (yod) obj;
        if (this.a.equals(yodVar.a) && r0f.a(yodVar.b, this.b) && r0f.a(yodVar.c, this.c)) {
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
        return m00.k(nsb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.s(parcel, r);
    }
}
