package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class xt extends c4 {
    public static final Parcelable.Creator<xt> CREATOR = new q7e((byte) 27);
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
                if (tg1.d(this.a, xtVar.a) && tg1.d(this.b, xtVar.b) && tg1.d(this.c, xtVar.c) && tg1.d(this.d, xtVar.d) && tg1.d(this.e, xtVar.e) && tg1.d(this.f, xtVar.f) && tg1.d(this.h, xtVar.h)) {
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
        StringBuilder m = bxb.m("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        m.append(size);
        m.append(", senderAppIdentifier: ");
        m.append(this.d);
        m.append(", senderAppLaunchUrl: ");
        jz6.w(m, valueOf, ", iconUrl: ", this.f, ", type: ");
        m.append(this.h);
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        nlf.l(parcel, 6, this.d);
        nlf.k(parcel, 7, this.e, i);
        nlf.l(parcel, 8, this.f);
        nlf.l(parcel, 9, this.h);
        nlf.a(parcel, 10, this.n);
        nlf.a(parcel, 11, this.r);
        nlf.s(parcel, r);
    }
}
