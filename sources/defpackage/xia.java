package defpackage;

import android.os.Bundle;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.e;
public final class xia implements Runnable {
    public final byte a;
    public final tla b;

    public xia(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override
    public final void run() {
        yja yjaVar;
        byte b = this.a;
        int i = 0;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.e2 = (int) tlaVar.G0.c(tla.l2);
                tlaVar.n();
                if (tlaVar.O != null) {
                    tlaVar.K1();
                }
                wka[] wkaVarArr = tlaVar.b0;
                if (wkaVarArr != null) {
                    int length = wkaVarArr.length;
                    while (i < length) {
                        wka wkaVar = wkaVarArr[i];
                        if (wkaVar != null) {
                            int paddingTop = wkaVar.h.getPaddingTop();
                            yja yjaVar2 = wkaVar.h;
                            int paddingLeft = yjaVar2.getPaddingLeft();
                            int V = tlaVar.V(wkaVar.y);
                            int paddingRight = wkaVar.h.getPaddingRight();
                            yja yjaVar3 = wkaVar.h;
                            int U = tlaVar.U(tlaVar.z0());
                            yjaVar3.l3 = U;
                            yjaVar2.setPadding(paddingLeft, V, paddingRight, U);
                            pm.K(wkaVar.h, new zia(wkaVar, paddingTop - wkaVar.h.getPaddingTop(), (byte) 1));
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                tlaVar.setVisibleHeight(tlaVar.D1);
                return;
            case 2:
                sk.P(tlaVar.getContext(), tlaVar.k1, tlaVar.u1, new yia(tlaVar));
                return;
            case 3:
                Bundle h = dd8.h(2, "type");
                h.putLong("dialog_id", -tlaVar.W0.id);
                jq6 jq6Var = new jq6(h, null);
                jq6Var.c = tlaVar.W0;
                tlaVar.k1.presentFragment(jq6Var);
                return;
            case 4:
                e eVar = tlaVar.k1;
                neb D = neb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = tlaVar.c1;
                String currentLang = tlaVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                tlaVar.N.f();
                return;
            case 6:
                rja rjaVar = tlaVar.N;
                if (rjaVar.d()) {
                    rjaVar.h();
                    return;
                } else {
                    rjaVar.f();
                    return;
                }
            case 7:
                rja rjaVar2 = tlaVar.N;
                rjaVar2.b(rjaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = tlaVar.k1;
                eVar2.getMessagesController().g5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new wu1(bundle), true);
                return;
            case 9:
                e eVar3 = tlaVar.k1;
                try {
                    cw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = cw6.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = tlaVar.k1;
                s8d f = eVar4.getUserConfig().f();
                sk.r(eVar4, false, null, f, false, true, false, true, new zs9(tlaVar, f, (byte) 9));
                return;
            case 11:
                sja sjaVar = tlaVar.O;
                sjaVar.getClass();
                sjaVar.i(new ny8(sjaVar, (byte) 1), null);
                return;
            case 12:
                tlaVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                tlaVar.s1(false);
                poa poaVar = tlaVar.f;
                if (poaVar != null) {
                    poaVar.y(true);
                } else {
                    tlaVar.e.t(true);
                }
                tlaVar.T0 = 0;
                return;
            default:
                tlaVar.k0();
                return;
        }
        while (true) {
            wka[] wkaVarArr2 = tlaVar.b0;
            if (i < wkaVarArr2.length) {
                wka wkaVar2 = wkaVarArr2[i];
                if (wkaVar2 == null || (yjaVar = wkaVar2.h) == null || !yjaVar.g0()) {
                    i++;
                } else {
                    return;
                }
            } else {
                tlaVar.H1();
                return;
            }
        }
    }
}
