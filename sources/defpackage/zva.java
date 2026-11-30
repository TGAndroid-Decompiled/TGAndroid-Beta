package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zva implements Runnable {
    public final byte a = 0;
    public final sya b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public zva(sya syaVar, id idVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = syaVar;
        this.n = idVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = tL_error;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sya syaVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                syaVar.getClass();
                ((id) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        syaVar.dismiss();
                        e1b.v(syaVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = ef7.s1(syaVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            e1b.v(syaVar.a, false).L();
                            e1b.v(syaVar.a, false).Q(true);
                            if (!(S instanceof h3b)) {
                                h3b h3bVar = new h3b();
                                h3bVar.whenFullyVisible(new jua(h3bVar, j3, (byte) 1));
                                S.presentFragment(h3bVar);
                                return;
                            }
                            e31.b0(S).I(2131624223, xd6.M0(2131750172, null), xd6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        q5b q5bVar = new q5b(bundle);
                        kt0.g(syaVar.a).h(j, true);
                        kt0.g(syaVar.a).l(j);
                        q5bVar.whenFullyVisible(new jua(q5bVar, j3, (byte) 2));
                        S.presentFragment(q5bVar);
                        return;
                    } else if (tL_error != null) {
                        syaVar.j().t(e31.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        syaVar.j().t(xd6.M0(2131743526, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                sya syaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                ngc ngcVar = (ngc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ef7.s1(syaVar2.a).j4(tL_payments_paymentResult.updates.users, false);
                    ef7.s1(syaVar2.a).c4(tL_payments_paymentResult.updates.chats, false);
                    e1b.v(syaVar2.a, false).Q(false);
                    e1b.v(syaVar2.a, false).M(j4);
                    e1b.v(syaVar2.a, false).M(j5);
                    e1b.v(syaVar2.a, false).L();
                    ngcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            cv1 fa = cv1.fa(j4);
                            fa.whenFullyVisible(new fwa(syaVar2, fa, j4, (byte) 1));
                            S2.presentFragment(fa);
                        } else {
                            w21 I = e31.b0(S2).I(2131624029, xd6.M0(2131749835, null), hl.T2(xd6.a0(null, null, 2131749836, syaVar2.t1(), ig3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.c(new kwa(syaVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!ef7.s1(syaVar2.a).i5()) {
                        syaVar2.f2.setLoading(false);
                        e1b.d0(syaVar2.getContext(), syaVar2.J0);
                        return;
                    }
                    e1b v = e1b.v(syaVar2.a, false);
                    n30 n30Var = new n30(syaVar2, j6, j4, ngcVar, (byte) 15);
                    v.e = false;
                    v.n(n30Var, false, true);
                    v.e = true;
                    return;
                } else {
                    ngcVar.a(tL_error2);
                    syaVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public zva(sya syaVar, TLObject tLObject, long j, long j2, ngc ngcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = syaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = ngcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
