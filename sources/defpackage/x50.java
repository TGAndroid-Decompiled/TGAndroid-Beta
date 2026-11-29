package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x50 extends c4 {
    public static final Parcelable.Creator<x50> CREATOR = new iod((byte) 26);
    public final ub4 a;
    public final xkf b;
    public final vec c;
    public final vpf d;
    public final pdd e;
    public final bed f;
    public final gnf h;
    public final ued n;
    public final z25 r;
    public final yfd s;
    public final jid w;
    public final ffd x;

    public x50(ub4 ub4Var, xkf xkfVar, vec vecVar, vpf vpfVar, pdd pddVar, bed bedVar, gnf gnfVar, ued uedVar, z25 z25Var, yfd yfdVar, jid jidVar, ffd ffdVar) {
        this.a = ub4Var;
        this.c = vecVar;
        this.b = xkfVar;
        this.d = vpfVar;
        this.e = pddVar;
        this.f = bedVar;
        this.h = gnfVar;
        this.n = uedVar;
        this.r = z25Var;
        this.s = yfdVar;
        this.w = jidVar;
        this.x = ffdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x50)) {
            return false;
        }
        x50 x50Var = (x50) obj;
        if (!fye.a(this.a, x50Var.a) || !fye.a(this.b, x50Var.b) || !fye.a(this.c, x50Var.c) || !fye.a(this.d, x50Var.d) || !fye.a(this.e, x50Var.e) || !fye.a(this.f, x50Var.f) || !fye.a(this.h, x50Var.h) || !fye.a(this.n, x50Var.n) || !fye.a(this.r, x50Var.r) || !fye.a(this.s, x50Var.s) || !fye.a(this.w, x50Var.w) || !fye.a(this.x, x50Var.x)) {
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
        StringBuilder l = yqb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        ow6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        ow6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        ow6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        ow6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return b10.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.k(parcel, 4, this.c, i);
        m1f.k(parcel, 5, this.d, i);
        m1f.k(parcel, 6, this.e, i);
        m1f.k(parcel, 7, this.f, i);
        m1f.k(parcel, 8, this.h, i);
        m1f.k(parcel, 9, this.n, i);
        m1f.k(parcel, 10, this.r, i);
        m1f.k(parcel, 11, this.s, i);
        m1f.k(parcel, 12, this.w, i);
        m1f.k(parcel, 13, this.x, i);
        m1f.s(parcel, r);
    }
}
