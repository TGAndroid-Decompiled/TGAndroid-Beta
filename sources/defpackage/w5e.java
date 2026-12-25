package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w5e extends c4 implements Parcelable {
    public static final Parcelable.Creator<w5e> CREATOR = new u0e((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public w5e(String str, String str2, String str3) {
        rjf.h(str);
        this.a = str;
        rjf.h(str2);
        this.b = str2;
        rjf.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w5e)) {
            return false;
        }
        w5e w5eVar = (w5e) obj;
        if (this.a.equals(w5eVar.a) && lif.a(w5eVar.b, this.b) && lif.a(w5eVar.c, this.c)) {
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
        return y50.k(bxb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
