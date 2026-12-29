package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wai extends c4 {
    public static final Parcelable.Creator<wai> CREATOR = new w5i((byte) 14);
    public final String a;
    public final String b;
    public final urh c;
    public final String d;
    public final String e;
    public final Float f;
    public final rii h;

    public wai(String str, String str2, urh urhVar, String str3, String str4, Float f, rii riiVar) {
        this.a = str;
        this.b = str2;
        this.c = urhVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = riiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wai.class == obj.getClass()) {
            wai waiVar = (wai) obj;
            if (rci.a(this.a, waiVar.a) && rci.a(this.b, waiVar.b) && rci.a(this.c, waiVar.c) && rci.a(this.d, waiVar.d) && rci.a(this.e, waiVar.e) && rci.a(this.f, waiVar.f) && rci.a(this.h, waiVar.h)) {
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
        StringBuilder n = mob.n("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        n.append(this.e);
        n.append("', starRating=");
        n.append(this.f);
        n.append(", wearDetails=");
        zt6.x(n, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return h50.k(n, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.l(parcel, 4, this.d);
        n0i.l(parcel, 5, this.e);
        n0i.e(parcel, 6, this.f);
        n0i.k(parcel, 7, this.h, i);
        n0i.s(parcel, r);
    }
}
