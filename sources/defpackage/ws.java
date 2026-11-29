package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class ws extends c4 {
    public static final Parcelable.Creator<ws> CREATOR = new iod((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean n;
    public final Boolean r;

    public ws(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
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
            if (obj instanceof ws) {
                ws wsVar = (ws) obj;
                if (re1.d(this.a, wsVar.a) && re1.d(this.b, wsVar.b) && re1.d(this.c, wsVar.c) && re1.d(this.d, wsVar.d) && re1.d(this.e, wsVar.e) && re1.d(this.f, wsVar.f) && re1.d(this.h, wsVar.h)) {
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
        StringBuilder l = yqb.l("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        l.append(size);
        l.append(", senderAppIdentifier: ");
        l.append(this.d);
        l.append(", senderAppLaunchUrl: ");
        ow6.u(l, valueOf, ", iconUrl: ", this.f, ", type: ");
        l.append(this.h);
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        m1f.l(parcel, 6, this.d);
        m1f.k(parcel, 7, this.e, i);
        m1f.l(parcel, 8, this.f);
        m1f.l(parcel, 9, this.h);
        m1f.a(parcel, 10, this.n);
        m1f.a(parcel, 11, this.r);
        m1f.s(parcel, r);
    }
}
