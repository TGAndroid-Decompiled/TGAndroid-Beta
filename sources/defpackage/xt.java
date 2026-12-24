package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class xt extends c4 {
    public static final Parcelable.Creator<xt> CREATOR = new z8e((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public xt(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.n = bool;
        this.r = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xt) {
                xt xtVar = (xt) obj;
                if (vg1.d(this.a, xtVar.a) && vg1.d(this.b, xtVar.b) && vg1.d(this.c, xtVar.c) && vg1.d(this.d, xtVar.d) && vg1.d(this.e, xtVar.e) && vg1.d(this.f, xtVar.f) && vg1.d(this.h, xtVar.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        int size;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        String valueOf = String.valueOf(this.e);
        StringBuilder l = xyb.l("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        l.append(size);
        l.append(", senderAppIdentifier: ");
        l.append(this.d);
        l.append(", senderAppLaunchUrl: ");
        yz6.v(l, valueOf, ", iconUrl: ", this.f, ", type: ");
        l.append(this.h);
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        umf.l(parcel, 6, this.d);
        umf.k(parcel, 7, this.e, i);
        umf.l(parcel, 8, this.f);
        umf.l(parcel, 9, this.h);
        umf.a(parcel, 10, this.n);
        umf.a(parcel, 11, this.r);
        umf.s(parcel, r);
    }
}
