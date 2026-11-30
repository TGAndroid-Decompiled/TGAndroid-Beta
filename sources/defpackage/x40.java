package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x40 extends c4 {
    public static final Parcelable.Creator<x40> CREATOR = new wnd((byte) 26);
    public final nb4 a;
    public final lkf b;
    public final kec c;
    public final jpf d;
    public final ddd e;
    public final pdd f;
    public final umf h;
    public final ied n;
    public final e25 r;
    public final mfd s;
    public final xhd w;
    public final ted x;

    public x40(nb4 nb4Var, lkf lkfVar, kec kecVar, jpf jpfVar, ddd dddVar, pdd pddVar, umf umfVar, ied iedVar, e25 e25Var, mfd mfdVar, xhd xhdVar, ted tedVar) {
        this.a = nb4Var;
        this.c = kecVar;
        this.b = lkfVar;
        this.d = jpfVar;
        this.e = dddVar;
        this.f = pddVar;
        this.h = umfVar;
        this.n = iedVar;
        this.r = e25Var;
        this.s = mfdVar;
        this.w = xhdVar;
        this.x = tedVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x40)) {
            return false;
        }
        x40 x40Var = (x40) obj;
        if (!txe.a(this.a, x40Var.a) || !txe.a(this.b, x40Var.b) || !txe.a(this.c, x40Var.c) || !txe.a(this.d, x40Var.d) || !txe.a(this.e, x40Var.e) || !txe.a(this.f, x40Var.f) || !txe.a(this.h, x40Var.h) || !txe.a(this.n, x40Var.n) || !txe.a(this.r, x40Var.r) || !txe.a(this.s, x40Var.s) || !txe.a(this.w, x40Var.w) || !txe.a(this.x, x40Var.x)) {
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
        StringBuilder l = mqb.l("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        uv6.u(l, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        uv6.u(l, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        uv6.u(l, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        uv6.u(l, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return b00.k(l, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.k(parcel, 4, this.c, i);
        a1f.k(parcel, 5, this.d, i);
        a1f.k(parcel, 6, this.e, i);
        a1f.k(parcel, 7, this.f, i);
        a1f.k(parcel, 8, this.h, i);
        a1f.k(parcel, 9, this.n, i);
        a1f.k(parcel, 10, this.r, i);
        a1f.k(parcel, 11, this.s, i);
        a1f.k(parcel, 12, this.w, i);
        a1f.k(parcel, 13, this.x, i);
        a1f.s(parcel, r);
    }
}
