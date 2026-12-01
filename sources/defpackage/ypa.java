package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ypa extends c4 {
    public static final Parcelable.Creator<ypa> CREATOR = new kbd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final m29 r;

    public ypa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, m29 m29Var) {
        w1f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = m29Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ypa)) {
            return false;
        }
        ypa ypaVar = (ypa) obj;
        if (!r0f.a(this.a, ypaVar.a) || !r0f.a(this.b, ypaVar.b) || !r0f.a(this.c, ypaVar.c) || !r0f.a(this.d, ypaVar.d) || !r0f.a(this.e, ypaVar.e) || !r0f.a(this.f, ypaVar.f) || !r0f.a(this.h, ypaVar.h) || !r0f.a(this.n, ypaVar.n) || !r0f.a(this.r, ypaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.l(parcel, 3, this.c);
        x3f.l(parcel, 4, this.d);
        x3f.k(parcel, 5, this.e, i);
        x3f.l(parcel, 6, this.f);
        x3f.l(parcel, 7, this.h);
        x3f.l(parcel, 8, this.n);
        x3f.k(parcel, 9, this.r, i);
        x3f.s(parcel, r);
    }
}
