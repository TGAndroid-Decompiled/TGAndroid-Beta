package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xsa extends c4 {
    public static final Parcelable.Creator<xsa> CREATOR = new qed((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final u59 r;

    public xsa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, u59 u59Var) {
        f5f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = u59Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xsa)) {
            return false;
        }
        xsa xsaVar = (xsa) obj;
        if (!d4f.a(this.a, xsaVar.a) || !d4f.a(this.b, xsaVar.b) || !d4f.a(this.c, xsaVar.c) || !d4f.a(this.d, xsaVar.d) || !d4f.a(this.e, xsaVar.e) || !d4f.a(this.f, xsaVar.f) || !d4f.a(this.h, xsaVar.h) || !d4f.a(this.n, xsaVar.n) || !d4f.a(this.r, xsaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.l(parcel, 3, this.c);
        i7f.l(parcel, 4, this.d);
        i7f.k(parcel, 5, this.e, i);
        i7f.l(parcel, 6, this.f);
        i7f.l(parcel, 7, this.h);
        i7f.l(parcel, 8, this.n);
        i7f.k(parcel, 9, this.r, i);
        i7f.s(parcel, r);
    }
}
