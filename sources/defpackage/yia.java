package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yia implements Runnable {
    public final byte a;
    public final yma b;

    public yia(yma ymaVar, byte b) {
        this.a = b;
        this.b = ymaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                ymaVar.p2 = (int) ymaVar.S0.c(yma.v2);
                ymaVar.n();
                if (ymaVar.b0 != null) {
                    ymaVar.F1();
                }
                tla[] tlaVarArr = ymaVar.n0;
                if (tlaVarArr != null) {
                    for (tla tlaVar : tlaVarArr) {
                        if (tlaVar != null) {
                            int paddingTop = tlaVar.h.getPaddingTop();
                            dka dkaVar = tlaVar.h;
                            int paddingLeft = dkaVar.getPaddingLeft();
                            int T = ymaVar.T(tlaVar.F);
                            int paddingRight = tlaVar.h.getPaddingRight();
                            dka dkaVar2 = tlaVar.h;
                            int S = ymaVar.S(ymaVar.s0());
                            dkaVar2.i3 = S;
                            dkaVar.setPadding(paddingLeft, T, paddingRight, S);
                            hl.K(tlaVar.h, new bja(tlaVar, paddingTop - tlaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                jj.P(ymaVar.getContext(), ymaVar.y1, ymaVar.I1, new zia(ymaVar));
                return;
            case 2:
                Bundle j = uv6.j(2, "type");
                j.putLong("dialog_id", -ymaVar.g1.id);
                lo6 lo6Var = new lo6(j, null);
                lo6Var.c = ymaVar.g1;
                ymaVar.y1.presentFragment(lo6Var);
                return;
            case 3:
                e eVar = ymaVar.y1;
                qfb D = qfb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = ymaVar.m1;
                String currentLang = ymaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 4:
                ymaVar.a0.f();
                return;
            case 5:
                vja vjaVar = ymaVar.a0;
                if (vjaVar.d()) {
                    vjaVar.h();
                    return;
                } else {
                    vjaVar.f();
                    return;
                }
            case 6:
                vja vjaVar2 = ymaVar.a0;
                vjaVar2.b(vjaVar2.getCurrentLang());
                return;
            case 7:
                e eVar2 = ymaVar.y1;
                eVar2.getMessagesController().b5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new cv1(bundle), true);
                return;
            case 8:
                e eVar3 = ymaVar.y1;
                try {
                    qu6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = qu6.U1;
                    mediaDataController.z0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = ymaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                jj.r(eVar4, false, null, f, false, true, false, true, new r0a(ymaVar, f, (byte) 5));
                return;
            case 10:
                wja wjaVar = ymaVar.b0;
                wjaVar.getClass();
                wjaVar.h(new yw8(wjaVar, (byte) 1), null);
                return;
            case 11:
                ymaVar.b0.setReordering(true);
                return;
            case 12:
                if (!ymaVar.n0()) {
                    ymaVar.C1();
                    return;
                }
                return;
            case 13:
                ymaVar.l1(false);
                cpa cpaVar = ymaVar.I;
                if (cpaVar != null) {
                    cpaVar.o(true);
                } else {
                    ymaVar.H.o(true);
                }
                ymaVar.d1 = 0;
                return;
            default:
                ymaVar.g0();
                return;
        }
    }
}
