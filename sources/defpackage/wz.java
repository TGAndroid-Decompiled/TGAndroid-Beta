package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class wz implements Runnable {
    public final byte a;
    public final hw1 b;

    public wz(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void run() {
        td2 td2Var;
        ca7 messageObject;
        z99[] z99VarArr;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.Fc();
                return;
            case 1:
                hw1Var.Ca("");
                return;
            case 2:
                am.E2(hw1Var.Z0);
                return;
            case 3:
                hw1Var.Dc = true;
                hw1Var.id(true);
                return;
            case 4:
                nt1 nt1Var = hw1Var.Zb;
                if (nt1Var != null) {
                    nt1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                hw1Var.Yb(false, true);
                return;
            case 6:
                hw1Var.F9();
                return;
            case 7:
                hw1Var.e8 = Integer.MAX_VALUE;
                hw1Var.g8 = false;
                hw1Var.h8 = 0L;
                hw1Var.i8 = null;
                hw1Var.j8 = null;
                hw1Var.k8 = null;
                hw1Var.l8 = -1;
                hw1Var.f8 = false;
                hw1Var.Jd(false);
                hw1Var.n8 = null;
                return;
            case 8:
                hw1Var.Ga(null, hw1Var.J8);
                hw1Var.J8 = null;
                return;
            case 9:
                hw1Var.getNotificationCenter().j(hw1Var.ia);
                return;
            case 10:
                hw1Var.e9();
                return;
            case 11:
                pn1 pn1Var = new pn1(hw1Var, (byte) 9);
                if (j9d.A()) {
                    pn1Var.run();
                    return;
                }
                osa osaVar = new osa(pn1Var, (byte) 18);
                j9d.h.add(osaVar);
                am.g3(osaVar, 150L);
                return;
            case 12:
                hw1Var.X4();
                return;
            case 13:
                hw1Var.Jc(true);
                return;
            case 14:
                am.e0(hw1Var.A0, new jn0((byte) 4));
                qu1 qu1Var = hw1Var.D0;
                if (qu1Var != null) {
                    qu1Var.J(true);
                    return;
                }
                return;
            case 15:
                am.e0(hw1Var.A0, new jn0((byte) 5));
                qu1 qu1Var2 = hw1Var.D0;
                if (qu1Var2 != null) {
                    qu1Var2.J(false);
                    return;
                }
                return;
            case 16:
                hw1Var.fd();
                return;
            case 17:
                hw1Var.m5();
                return;
            case 18:
                hw1Var.i9();
                return;
            case 19:
                hw1Var.a0.n1();
                return;
            case 20:
                hw1 hw1Var2 = this.b;
                int i = hw1Var2.sc;
                if (i != 0) {
                    hw1Var2.k(i, hw1Var2.tc, hw1Var2.uc, hw1Var2.vc ? 1 : 0, hw1Var2.wc, hw1Var2.xc);
                    hw1Var2.sc = 0;
                    return;
                }
                return;
            case 21:
                if (!hw1Var.A3 && hw1Var.A0 != null && hw1Var.getParentActivity() != null && hw1Var.fragmentView != null) {
                    fvc fvcVar = hw1Var.K2;
                    if (fvcVar != null) {
                        if (fvcVar.W) {
                            return;
                        }
                    } else {
                        vu1 vu1Var = hw1Var.m1;
                        int indexOfChild = vu1Var.indexOfChild(hw1Var.U);
                        if (indexOfChild != -1) {
                            fvc fvcVar2 = new fvc(hw1Var.getParentActivity());
                            hw1Var.K2 = fvcVar2;
                            fvcVar2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                            hw1Var.K2.l(hw1Var.L);
                            vu1Var.addView(hw1Var.K2, indexOfChild + 1, b1f.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = hw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = hw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            fvc fvcVar3 = hw1Var.K2;
                            int[] iArr = (int[]) fvcVar3.n1;
                            if (fvcVar3.getParent() instanceof View) {
                                td2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) fvcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > am.M(80.0f)) {
                                    for (z99 z99Var : (z99[]) fvcVar3.m1) {
                                        z99Var.J(0, false, false);
                                        z99Var.start();
                                    }
                                    fvcVar3.x(am.M(5.0f) + td2Var.getChecksX() + (i3 - iArr[0]), f + td2Var.getChecksY() + am.M(6.0f), true);
                                    hw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                hw1Var.f9();
                return;
            case 23:
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null && hw1Var.qc != 5) {
                    ws1Var.n1();
                    return;
                }
                return;
            case 24:
                ef2 ef2Var = ((ef2[]) hw1Var.c0.b)[0];
                kua kuaVar = ef2Var.d;
                kua kuaVar2 = ef2Var.e;
                hw1Var.U1 = !hw1Var.U1;
                kuaVar.setPivotX(0.0f);
                kuaVar2.setPivotX(0.0f);
                if (hw1Var.U1) {
                    kuaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    kuaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    kuaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    kuaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                am.g3(hw1Var.V1, 6000L);
                return;
            case 25:
                m41.b0(hw1Var).I(2131623982, jh6.M0(2131753277, null), jh6.M0(2131753278, null)).j();
                return;
            case 26:
                hw1Var.n5(false);
                return;
            case 27:
                hw1Var.I9();
                return;
            case 28:
                hw1Var.R9();
                return;
            default:
                if (hw1Var.getUserConfig().p()) {
                    hw1Var.Oc = null;
                    hw1Var.Cd(true);
                    m41.b0(hw1Var).c(jh6.M0(2131754481, null)).j();
                    hw1Var.getMessagesController().n0(true);
                    return;
                }
                hw1Var.showDialog(new os8((e) hw1Var, 3, true));
                return;
        }
    }
}
