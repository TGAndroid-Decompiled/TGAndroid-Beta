package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zpd extends c4 implements Parcelable {
    public static final Parcelable.Creator<zpd> CREATOR = new vkd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public zpd(String str, String str2, String str3) {
        v2f.h(str);
        this.a = str;
        v2f.h(str2);
        this.b = str2;
        v2f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zpd)) {
            return false;
        }
        zpd zpdVar = (zpd) obj;
        if (this.a.equals(zpdVar.a) && q1f.a(zpdVar.b, this.b) && q1f.a(zpdVar.c, this.c)) {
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
        return z00.k(utb.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.s(parcel, r);
    }
}
