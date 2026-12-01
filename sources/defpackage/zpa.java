package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zpa extends c4 {
    public static final Parcelable.Creator<zpa> CREATOR = new lbd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final n29 r;

    public zpa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, n29 n29Var) {
        x1f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = n29Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zpa)) {
            return false;
        }
        zpa zpaVar = (zpa) obj;
        if (!s0f.a(this.a, zpaVar.a) || !s0f.a(this.b, zpaVar.b) || !s0f.a(this.c, zpaVar.c) || !s0f.a(this.d, zpaVar.d) || !s0f.a(this.e, zpaVar.e) || !s0f.a(this.f, zpaVar.f) || !s0f.a(this.h, zpaVar.h) || !s0f.a(this.n, zpaVar.n) || !s0f.a(this.r, zpaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        y3f.l(parcel, 4, this.d);
        y3f.k(parcel, 5, this.e, i);
        y3f.l(parcel, 6, this.f);
        y3f.l(parcel, 7, this.h);
        y3f.l(parcel, 8, this.n);
        y3f.k(parcel, 9, this.r, i);
        y3f.s(parcel, r);
    }
}
