package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wtd extends c4 implements Parcelable {
    public static final Parcelable.Creator<wtd> CREATOR = new tod((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public wtd(String str, String str2, String str3) {
        z6f.h(str);
        this.a = str;
        z6f.h(str2);
        this.b = str2;
        z6f.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wtd)) {
            return false;
        }
        wtd wtdVar = (wtd) obj;
        if (this.a.equals(wtdVar.a) && x5f.a(wtdVar.b, this.b) && x5f.a(wtdVar.c, this.c)) {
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
        return o40.l(c4c.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
