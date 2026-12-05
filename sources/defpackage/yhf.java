package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yhf extends c4 {
    public static final Parcelable.Creator<yhf> CREATOR = new zcf((byte) 14);
    public final String a;
    public final String b;
    public final xye c;
    public final String d;
    public final String e;
    public final Float f;
    public final tpf h;

    public yhf(String str, String str2, xye xyeVar, String str3, String str4, Float f, tpf tpfVar) {
        this.a = str;
        this.b = str2;
        this.c = xyeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = tpfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yhf.class == obj.getClass()) {
            yhf yhfVar = (yhf) obj;
            if (fhf.a(this.a, yhfVar.a) && fhf.a(this.b, yhfVar.b) && fhf.a(this.c, yhfVar.c) && fhf.a(this.d, yhfVar.d) && fhf.a(this.e, yhfVar.e) && fhf.a(this.f, yhfVar.f) && fhf.a(this.h, yhfVar.h)) {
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
        StringBuilder m = wub.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        wx6.v(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return a10.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.l(parcel, 4, this.d);
        q6f.l(parcel, 5, this.e);
        q6f.e(parcel, 6, this.f);
        q6f.k(parcel, 7, this.h, i);
        q6f.s(parcel, r);
    }
}
