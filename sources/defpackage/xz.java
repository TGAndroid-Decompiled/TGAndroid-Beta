package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class xz implements Runnable {
    public final byte a;
    public final gw1 b;

    public xz(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        yd2 yd2Var;
        xa7 messageObject;
        ab9[] ab9VarArr;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Cc();
                return;
            case 1:
                gw1Var.ya("");
                return;
            case 2:
                bm.E2(gw1Var.Z0);
                return;
            case 3:
                gw1Var.Cc = true;
                gw1Var.gd(true);
                return;
            case 4:
                nt1 nt1Var = gw1Var.Yb;
                if (nt1Var != null) {
                    nt1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                gw1Var.Vb(false, true);
                return;
            case 6:
                gw1Var.B9();
                return;
            case 7:
                gw1Var.e8 = Integer.MAX_VALUE;
                gw1Var.g8 = false;
                gw1Var.h8 = 0L;
                gw1Var.i8 = null;
                gw1Var.j8 = null;
                gw1Var.k8 = null;
                gw1Var.l8 = -1;
                gw1Var.f8 = false;
                gw1Var.Hd(false);
                gw1Var.n8 = null;
                return;
            case 8:
                gw1Var.Ca(null, gw1Var.J8);
                gw1Var.J8 = null;
                return;
            case 9:
                gw1Var.getNotificationCenter().j(gw1Var.ha);
                return;
            case 10:
                gw1Var.a9();
                return;
            case 11:
                on1 on1Var = new on1(gw1Var, (byte) 9);
                if (ebd.A()) {
                    on1Var.run();
                    return;
                }
                xta xtaVar = new xta(on1Var, (byte) 18);
                ebd.h.add(xtaVar);
                bm.g3(xtaVar, 150L);
                return;
            case 12:
                gw1Var.V4();
                return;
            case 13:
                gw1Var.Gc(true);
                return;
            case 14:
                bm.e0(gw1Var.A0, new jn0((byte) 4));
                pu1 pu1Var = gw1Var.D0;
                if (pu1Var != null) {
                    pu1Var.J(true);
                    return;
                }
                return;
            case 15:
                bm.e0(gw1Var.A0, new jn0((byte) 5));
                pu1 pu1Var2 = gw1Var.D0;
                if (pu1Var2 != null) {
                    pu1Var2.J(false);
                    return;
                }
                return;
            case 16:
                gw1Var.dd();
                return;
            case 17:
                gw1Var.k5();
                return;
            case 18:
                gw1Var.e9();
                return;
            case 19:
                gw1Var.a0.n1();
                return;
            case 20:
                gw1 gw1Var2 = this.b;
                int i = gw1Var2.rc;
                if (i != 0) {
                    gw1Var2.k(i, gw1Var2.sc, gw1Var2.tc, gw1Var2.uc ? 1 : 0, gw1Var2.vc, gw1Var2.wc);
                    gw1Var2.rc = 0;
                    return;
                }
                return;
            case 21:
                if (!gw1Var.A3 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    zwc zwcVar = gw1Var.K2;
                    if (zwcVar != null) {
                        if (zwcVar.W) {
                            return;
                        }
                    } else {
                        uu1 uu1Var = gw1Var.m1;
                        int indexOfChild = uu1Var.indexOfChild(gw1Var.U);
                        if (indexOfChild != -1) {
                            zwc zwcVar2 = new zwc(gw1Var.getParentActivity());
                            gw1Var.K2 = zwcVar2;
                            zwcVar2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            gw1Var.K2.l(gw1Var.L);
                            uu1Var.addView(gw1Var.K2, indexOfChild + 1, x2f.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = gw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = gw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.Q3() && messageObject.r4()) {
                            zwc zwcVar3 = gw1Var.K2;
                            int[] iArr = (int[]) zwcVar3.n1;
                            if (zwcVar3.getParent() instanceof View) {
                                yd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) zwcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > bm.M(80.0f)) {
                                    for (ab9 ab9Var : (ab9[]) zwcVar3.m1) {
                                        ab9Var.J(0, false, false);
                                        ab9Var.start();
                                    }
                                    zwcVar3.x(bm.M(5.0f) + yd2Var.getChecksX() + (i3 - iArr[0]), f + yd2Var.getChecksY() + bm.M(6.0f), true);
                                    gw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            case 22:
                gw1Var.b9();
                return;
            case 23:
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && gw1Var.pc != 5) {
                    ws1Var.n1();
                    return;
                }
                return;
            case 24:
                nf2 nf2Var = ((nf2[]) gw1Var.c0.b)[0];
                sva svaVar = nf2Var.d;
                sva svaVar2 = nf2Var.e;
                gw1Var.U1 = !gw1Var.U1;
                svaVar.setPivotX(0.0f);
                svaVar2.setPivotX(0.0f);
                if (gw1Var.U1) {
                    svaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    svaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    svaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    svaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                bm.g3(gw1Var.V1, 6000L);
                return;
            case 25:
                m41.b0(gw1Var).I(2131623982, fi6.M0(2131753277, null), fi6.M0(2131753278, null)).j();
                return;
            case 26:
                gw1Var.l5(false);
                return;
            case 27:
                gw1Var.E9();
                return;
            case 28:
                gw1Var.N9();
                return;
            default:
                if (gw1Var.getUserConfig().p()) {
                    gw1Var.Nc = null;
                    gw1Var.Ad(true);
                    m41.b0(gw1Var).c(fi6.M0(2131754481, null)).j();
                    gw1Var.getMessagesController().n0(true);
                    return;
                }
                gw1Var.showDialog(new ot8((e) gw1Var, 3, true));
                return;
        }
    }
}
