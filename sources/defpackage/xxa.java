package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xxa implements Runnable {
    public final byte a = 1;
    public final q0b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public xxa(q0b q0bVar, qd qdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = q0bVar;
        this.n = qdVar;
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
                q0b q0bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                q0bVar.getClass();
                ((qd) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        q0bVar.dismiss();
                        c3b.v(q0bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = ah7.s1(q0bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            c3b.v(q0bVar.a, false).L();
                            c3b.v(q0bVar.a, false).Q(true);
                            if (!(S instanceof f5b)) {
                                f5b f5bVar = new f5b();
                                f5bVar.whenFullyVisible(new hwa(f5bVar, j3, (byte) 1));
                                S.presentFragment(f5bVar);
                                return;
                            }
                            c41.b0(S).I(2131624223, qf6.M0(2131750172, null), qf6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        p7b p7bVar = new p7b(bundle);
                        ju0.g(q0bVar.a).h(j, true);
                        ju0.g(q0bVar.a).l(j);
                        p7bVar.whenFullyVisible(new hwa(p7bVar, j3, (byte) 2));
                        S.presentFragment(p7bVar);
                        return;
                    } else if (tL_error != null) {
                        q0bVar.j().t(c41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        q0bVar.j().t(qf6.M0(2131743518, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                q0b q0bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                qic qicVar = (qic) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ah7.s1(q0bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    ah7.s1(q0bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    c3b.v(q0bVar2.a, false).Q(false);
                    c3b.v(q0bVar2.a, false).M(j4);
                    c3b.v(q0bVar2.a, false).M(j5);
                    c3b.v(q0bVar2.a, false).L();
                    qicVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            cw1 ga = cw1.ga(j4);
                            ga.whenFullyVisible(new dya(q0bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        } else {
                            u31 I = c41.b0(S2).I(2131624029, qf6.M0(2131749835, null), pl.U2(qf6.a0(null, null, 2131749836, q0bVar2.n1(), vh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.b(new iya(q0bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!ah7.s1(q0bVar2.a).j5()) {
                        q0bVar2.b2.setLoading(false);
                        c3b.d0(q0bVar2.getContext(), q0bVar2.H0);
                        return;
                    }
                    c3b v = c3b.v(q0bVar2.a, false);
                    l40 l40Var = new l40(q0bVar2, j6, j4, qicVar, (byte) 15);
                    v.e = false;
                    v.n(l40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    qicVar.a(tL_error2);
                    q0bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public xxa(q0b q0bVar, TLObject tLObject, long j, long j2, qic qicVar, TLRPC.TL_error tL_error, long j3) {
        this.b = q0bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = qicVar;
        this.f = tL_error;
        this.h = j3;
    }
}
