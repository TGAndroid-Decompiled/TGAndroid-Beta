package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class ws extends c4 {
    public static final Parcelable.Creator<ws> CREATOR = new k6e((byte) 27);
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
                if (vf1.d(this.a, wsVar.a) && vf1.d(this.b, wsVar.b) && vf1.d(this.c, wsVar.c) && vf1.d(this.d, wsVar.d) && vf1.d(this.e, wsVar.e) && vf1.d(this.f, wsVar.f) && vf1.d(this.h, wsVar.h)) {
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
        StringBuilder j = cyb.j("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        j.append(size);
        j.append(", senderAppIdentifier: ");
        j.append(this.d);
        j.append(", senderAppLaunchUrl: ");
        ny6.v(j, valueOf, ", iconUrl: ", this.f, ", type: ");
        j.append(this.h);
        return j.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        hkf.l(parcel, 6, this.d);
        hkf.k(parcel, 7, this.e, i);
        hkf.l(parcel, 8, this.f);
        hkf.l(parcel, 9, this.h);
        hkf.a(parcel, 10, this.n);
        hkf.a(parcel, 11, this.r);
        hkf.s(parcel, r);
    }
}
