package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wxa implements Runnable {
    public final byte a = 1;
    public final p0b b;
    public final TLObject c;
    public final long d;
    public final long e;
    public final TLRPC.TL_error f;
    public final long h;
    public final Object n;

    public wxa(p0b p0bVar, pd pdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = p0bVar;
        this.n = pdVar;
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
                p0b p0bVar = this.b;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                p0bVar.getClass();
                ((pd) this.n).b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject instanceof TLRPC.TL_boolTrue) {
                        p0bVar.dismiss();
                        b3b.v(p0bVar.a, false).M(j);
                        if (j >= 0) {
                            TLRPC.UserFull Y1 = yg7.s1(p0bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            b3b.v(p0bVar.a, false).L();
                            b3b.v(p0bVar.a, false).Q(true);
                            if (!(S instanceof e5b)) {
                                e5b e5bVar = new e5b();
                                e5bVar.whenFullyVisible(new gwa(e5bVar, j3, (byte) 1));
                                S.presentFragment(e5bVar);
                                return;
                            }
                            b41.b0(S).I(2131624223, of6.M0(2131750172, null), of6.H(',', "Gift2Converted", (int) j3)).k(true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -j);
                        bundle.putBoolean("start_from_monetization", true);
                        o7b o7bVar = new o7b(bundle);
                        iu0.g(p0bVar.a).h(j, true);
                        iu0.g(p0bVar.a).l(j);
                        o7bVar.whenFullyVisible(new gwa(o7bVar, j3, (byte) 2));
                        S.presentFragment(o7bVar);
                        return;
                    } else if (tL_error != null) {
                        p0bVar.j().t(b41.W(tL_error.text), null).k(false);
                        return;
                    } else {
                        p0bVar.j().t(of6.M0(2131743520, null), null).k(false);
                        return;
                    }
                }
                return;
            default:
                p0b p0bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                pic picVar = (pic) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    yg7.s1(p0bVar2.a).i4(tL_payments_paymentResult.updates.users, false);
                    yg7.s1(p0bVar2.a).b4(tL_payments_paymentResult.updates.chats, false);
                    b3b.v(p0bVar2.a, false).Q(false);
                    b3b.v(p0bVar2.a, false).M(j4);
                    b3b.v(p0bVar2.a, false).M(j5);
                    b3b.v(p0bVar2.a, false).L();
                    picVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 >= 0 && j5 >= 0) {
                            bw1 ga = bw1.ga(j4);
                            ga.whenFullyVisible(new cya(p0bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        } else {
                            t31 I = b41.b0(S2).I(2131624029, of6.M0(2131749835, null), ol.T2(of6.a0(null, null, 2131749836, p0bVar2.n1(), uh3.s(j4))));
                            I.u = true;
                            I.j();
                        }
                    }
                    Utilities.d.c(new hya(p0bVar2, tL_payments_paymentResult, (byte) 1));
                    return;
                } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                    if (!yg7.s1(p0bVar2.a).h5()) {
                        p0bVar2.b2.setLoading(false);
                        b3b.d0(p0bVar2.getContext(), p0bVar2.H0);
                        return;
                    }
                    b3b v = b3b.v(p0bVar2.a, false);
                    k40 k40Var = new k40(p0bVar2, j6, j4, picVar, (byte) 15);
                    v.e = false;
                    v.n(k40Var, false, true);
                    v.e = true;
                    return;
                } else {
                    picVar.a(tL_error2);
                    p0bVar2.j().g0(tL_error2, false);
                    return;
                }
        }
    }

    public wxa(p0b p0bVar, TLObject tLObject, long j, long j2, pic picVar, TLRPC.TL_error tL_error, long j3) {
        this.b = p0bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = picVar;
        this.f = tL_error;
        this.h = j3;
    }
}
