package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x40 extends c4 {
    public static final Parcelable.Creator<x40> CREATOR = new opd((byte) 26);
    public final tb4 a;
    public final dmf b;
    public final rfc c;
    public final brf d;
    public final ved e;
    public final hfd f;
    public final mof h;
    public final agd n;
    public final z25 r;
    public final ehd s;
    public final pjd w;
    public final lgd x;

    public x40(tb4 tb4Var, dmf dmfVar, rfc rfcVar, brf brfVar, ved vedVar, hfd hfdVar, mof mofVar, agd agdVar, z25 z25Var, ehd ehdVar, pjd pjdVar, lgd lgdVar) {
        this.a = tb4Var;
        this.c = rfcVar;
        this.b = dmfVar;
        this.d = brfVar;
        this.e = vedVar;
        this.f = hfdVar;
        this.h = mofVar;
        this.n = agdVar;
        this.r = z25Var;
        this.s = ehdVar;
        this.w = pjdVar;
        this.x = lgdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) obj;
        if (!nze.a(this.a, x40Var.a) || !nze.a(this.b, x40Var.b) || !nze.a(this.c, x40Var.c) || !nze.a(this.d, x40Var.d) || !nze.a(this.e, x40Var.e) || !nze.a(this.f, x40Var.f) || !nze.a(this.h, x40Var.h) || !nze.a(this.n, x40Var.n) || !nze.a(this.r, x40Var.r) || !nze.a(this.s, x40Var.s) || !nze.a(this.w, x40Var.w) || !nze.a(this.x, x40Var.x)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String valueOf3 = String.valueOf(this.c);
        String valueOf4 = String.valueOf(this.d);
        String valueOf5 = String.valueOf(this.e);
        String valueOf6 = String.valueOf(this.f);
        String valueOf7 = String.valueOf(this.h);
        String valueOf8 = String.valueOf(this.n);
        String valueOf9 = String.valueOf(this.r);
        String valueOf10 = String.valueOf(this.s);
        String valueOf11 = String.valueOf(this.w);
        StringBuilder m = irb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        uv6.v(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        uv6.v(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        uv6.v(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        uv6.v(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return b00.k(m, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.k(parcel, 3, this.b, i);
        u2f.k(parcel, 4, this.c, i);
        u2f.k(parcel, 5, this.d, i);
        u2f.k(parcel, 6, this.e, i);
        u2f.k(parcel, 7, this.f, i);
        u2f.k(parcel, 8, this.h, i);
        u2f.k(parcel, 9, this.n, i);
        u2f.k(parcel, 10, this.r, i);
        u2f.k(parcel, 11, this.s, i);
        u2f.k(parcel, 12, this.w, i);
        u2f.k(parcel, 13, this.x, i);
        u2f.s(parcel, r);
    }
}
