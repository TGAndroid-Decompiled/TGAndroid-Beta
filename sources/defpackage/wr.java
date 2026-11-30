package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
public final class wr extends c4 {
    public static final Parcelable.Creator<wr> CREATOR = new wnd((byte) 27);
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
        StringBuilder l = mqb.l("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        l.append(size);
        l.append(", senderAppIdentifier: ");
        l.append(this.d);
        l.append(", senderAppLaunchUrl: ");
        uv6.u(l, valueOf, ", iconUrl: ", this.f, ", type: ");
        l.append(this.h);
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.n(parcel, 5, DesugarCollections.unmodifiableList(this.c));
        a1f.l(parcel, 6, this.d);
        a1f.k(parcel, 7, this.e, i);
        a1f.l(parcel, 8, this.f);
        a1f.l(parcel, 9, this.h);
        a1f.a(parcel, 10, this.n);
        a1f.a(parcel, 11, this.r);
        a1f.s(parcel, r);
    }
}
