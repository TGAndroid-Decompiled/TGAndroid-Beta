package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z60 extends c4 {
    public static final Parcelable.Creator<z60> CREATOR = new oig((byte) 26);
    public final if4 a;
    public final yei b;
    public final v6f c;
    public final wji d;
    public final z7g e;
    public final k8g f;
    public final hhi h;
    public final b9g n;
    public final t85 r;
    public final fag s;
    public final qcg w;
    public final m9g x;

    public z60(if4 if4Var, yei yeiVar, v6f v6fVar, wji wjiVar, z7g z7gVar, k8g k8gVar, hhi hhiVar, b9g b9gVar, t85 t85Var, fag fagVar, qcg qcgVar, m9g m9gVar) {
        this.a = if4Var;
        this.c = v6fVar;
        this.b = yeiVar;
        this.d = wjiVar;
        this.e = z7gVar;
        this.f = k8gVar;
        this.h = hhiVar;
        this.n = b9gVar;
        this.r = t85Var;
        this.s = fagVar;
        this.w = qcgVar;
        this.x = m9gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z60)) {
            return false;
        }
        z60 z60Var = (z60) obj;
        if (!tth.a(this.a, z60Var.a) || !tth.a(this.b, z60Var.b) || !tth.a(this.c, z60Var.c) || !tth.a(this.d, z60Var.d) || !tth.a(this.e, z60Var.e) || !tth.a(this.f, z60Var.f) || !tth.a(this.h, z60Var.h) || !tth.a(this.n, z60Var.n) || !tth.a(this.r, z60Var.r) || !tth.a(this.s, z60Var.s) || !tth.a(this.w, z60Var.w) || !tth.a(this.x, z60Var.x)) {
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
        StringBuilder n = emb.n("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        ss6.x(n, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        ss6.x(n, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        ss6.x(n, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        ss6.x(n, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return h50.k(n, valueOf11, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.k(parcel, 3, this.b, i);
        wwh.k(parcel, 4, this.c, i);
        wwh.k(parcel, 5, this.d, i);
        wwh.k(parcel, 6, this.e, i);
        wwh.k(parcel, 7, this.f, i);
        wwh.k(parcel, 8, this.h, i);
        wwh.k(parcel, 9, this.n, i);
        wwh.k(parcel, 10, this.r, i);
        wwh.k(parcel, 11, this.s, i);
        wwh.k(parcel, 12, this.w, i);
        wwh.k(parcel, 13, this.x, i);
        wwh.s(parcel, r);
    }
}
