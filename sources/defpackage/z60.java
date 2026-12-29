package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z60 extends c4 {
    public static final Parcelable.Creator<z60> CREATOR = new img((byte) 26);
    public final jf4 a;
    public final sii b;
    public final oaf c;
    public final qni d;
    public final tbg e;
    public final ecg f;
    public final bli h;
    public final vcg n;
    public final u85 r;
    public final zdg s;
    public final kgg w;
    public final gdg x;

    public z60(jf4 jf4Var, sii siiVar, oaf oafVar, qni qniVar, tbg tbgVar, ecg ecgVar, bli bliVar, vcg vcgVar, u85 u85Var, zdg zdgVar, kgg kggVar, gdg gdgVar) {
        this.a = jf4Var;
        this.c = oafVar;
        this.b = siiVar;
        this.d = qniVar;
        this.e = tbgVar;
        this.f = ecgVar;
        this.h = bliVar;
        this.n = vcgVar;
        this.r = u85Var;
        this.s = zdgVar;
        this.w = kggVar;
        this.x = gdgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z60)) {
            return false;
        }
        z60 z60Var = (z60) obj;
        if (!kxh.a(this.a, z60Var.a) || !kxh.a(this.b, z60Var.b) || !kxh.a(this.c, z60Var.c) || !kxh.a(this.d, z60Var.d) || !kxh.a(this.e, z60Var.e) || !kxh.a(this.f, z60Var.f) || !kxh.a(this.h, z60Var.h) || !kxh.a(this.n, z60Var.n) || !kxh.a(this.r, z60Var.r) || !kxh.a(this.s, z60Var.s) || !kxh.a(this.w, z60Var.w) || !kxh.a(this.x, z60Var.x)) {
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
        StringBuilder n = mob.n("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        zt6.x(n, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        zt6.x(n, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        zt6.x(n, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        zt6.x(n, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return h50.k(n, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.k(parcel, 3, this.b, i);
        n0i.k(parcel, 4, this.c, i);
        n0i.k(parcel, 5, this.d, i);
        n0i.k(parcel, 6, this.e, i);
        n0i.k(parcel, 7, this.f, i);
        n0i.k(parcel, 8, this.h, i);
        n0i.k(parcel, 9, this.n, i);
        n0i.k(parcel, 10, this.r, i);
        n0i.k(parcel, 11, this.s, i);
        n0i.k(parcel, 12, this.w, i);
        n0i.k(parcel, 13, this.x, i);
        n0i.s(parcel, r);
    }
}
