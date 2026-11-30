package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class wr extends c4 {
    public static final Parcelable.Creator<wr> CREATOR = new opd((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public wr(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
            if (obj instanceof wr) {
                wr wrVar = (wr) obj;
                if (sd1.d(this.a, wrVar.a) && sd1.d(this.b, wrVar.b) && sd1.d(this.c, wrVar.c) && sd1.d(this.d, wrVar.d) && sd1.d(this.e, wrVar.e) && sd1.d(this.f, wrVar.f) && sd1.d(this.h, wrVar.h)) {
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
        StringBuilder m = irb.m("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        m.append(size);
        m.append(", senderAppIdentifier: ");
        m.append(this.d);
        m.append(", senderAppLaunchUrl: ");
        uv6.v(m, valueOf, ", iconUrl: ", this.f, ", type: ");
        m.append(this.h);
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        u2f.l(parcel, 6, this.d);
        u2f.k(parcel, 7, this.e, i);
        u2f.l(parcel, 8, this.f);
        u2f.l(parcel, 9, this.h);
        u2f.a(parcel, 10, this.n);
        u2f.a(parcel, 11, this.r);
        u2f.s(parcel, r);
    }
}
