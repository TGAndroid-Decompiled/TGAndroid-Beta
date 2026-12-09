package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xif extends c4 {
    public static final Parcelable.Creator<xif> CREATOR = new ydf((byte) 14);
    public final String a;
    public final String b;
    public final vze c;
    public final String d;
    public final String e;
    public final Float f;
    public final sqf h;

    public xif(String str, String str2, vze vzeVar, String str3, String str4, Float f, sqf sqfVar) {
        this.a = str;
        this.b = str2;
        this.c = vzeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = sqfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xif.class == obj.getClass()) {
            xif xifVar = (xif) obj;
            if (gif.a(this.a, xifVar.a) && gif.a(this.b, xifVar.b) && gif.a(this.c, xifVar.c) && gif.a(this.d, xifVar.d) && gif.a(this.e, xifVar.e) && gif.a(this.f, xifVar.f) && gif.a(this.h, xifVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.h);
        String valueOf2 = String.valueOf(this.c);
        StringBuilder l = kwb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        j07.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return k10.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.k(parcel, 3, this.c, i);
        r7f.l(parcel, 4, this.d);
        r7f.l(parcel, 5, this.e);
        r7f.e(parcel, 6, this.f);
        r7f.k(parcel, 7, this.h, i);
        r7f.s(parcel, r);
    }
}
