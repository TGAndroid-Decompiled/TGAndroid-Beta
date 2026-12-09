package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class xz implements Runnable {
    public final byte a;
    public final kw1 b;

    public xz(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void run() {
        vd2 vd2Var;
        pa7 messageObject;
        ia9[] ia9VarArr;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.Ec();
                return;
            case 1:
                kw1Var.Ba("");
                return;
            case 2:
                bm.E2(kw1Var.Z0);
                return;
            case 3:
                kw1Var.zc = true;
                kw1Var.hd(true);
                return;
            case 4:
                qt1 qt1Var = kw1Var.Vb;
                if (qt1Var != null) {
                    qt1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                kw1Var.Xb(false, true);
                return;
            case 6:
                kw1Var.E9();
                return;
            case 7:
                kw1Var.e8 = Integer.MAX_VALUE;
                kw1Var.g8 = false;
                kw1Var.h8 = 0L;
                kw1Var.i8 = null;
                kw1Var.j8 = null;
                kw1Var.k8 = null;
                kw1Var.l8 = -1;
                kw1Var.f8 = false;
                kw1Var.Id(false);
                kw1Var.n8 = null;
                return;
            case 8:
                kw1Var.Fa(null, kw1Var.J8);
                kw1Var.J8 = null;
                return;
            case 9:
                kw1Var.getNotificationCenter().j(kw1Var.ea);
                return;
            case 10:
                kw1Var.d9();
                return;
            case 11:
                sn1 sn1Var = new sn1(kw1Var, (byte) 9);
                if (s9d.A()) {
                    sn1Var.run();
                    return;
                }
                fsa fsaVar = new fsa(sn1Var, (byte) 19);
                s9d.h.add(fsaVar);
                bm.g3(fsaVar, 150L);
                return;
            case 12:
                kw1Var.W4();
                return;
            case 13:
                kw1Var.Ic(true);
                return;
            case 14:
                bm.e0(kw1Var.A0, new jn0((byte) 4));
                tu1 tu1Var = kw1Var.D0;
                if (tu1Var != null) {
                    tu1Var.J(true);
                    return;
                }
                return;
            case 15:
                bm.e0(kw1Var.A0, new jn0((byte) 5));
                tu1 tu1Var2 = kw1Var.D0;
                if (tu1Var2 != null) {
                    tu1Var2.J(false);
                    return;
                }
                return;
            case 16:
                kw1Var.ed();
                return;
            case 17:
                kw1Var.l5();
                return;
            case 18:
                kw1Var.h9();
                return;
            case 19:
                kw1Var.a0.n1();
                return;
            case 20:
                kw1 kw1Var2 = this.b;
                int i = kw1Var2.oc;
                if (i != 0) {
                    kw1Var2.k(i, kw1Var2.pc, kw1Var2.qc, kw1Var2.rc ? 1 : 0, kw1Var2.sc, kw1Var2.tc);
                    kw1Var2.oc = 0;
                    return;
                }
                return;
            case 21:
                if (!kw1Var.A3 && kw1Var.A0 != null && kw1Var.getParentActivity() != null && kw1Var.fragmentView != null) {
                    pvc pvcVar = kw1Var.K2;
                    if (pvcVar != null) {
                        if (pvcVar.W) {
                            return;
                        }
                    } else {
                        yu1 yu1Var = kw1Var.m1;
                        int indexOfChild = yu1Var.indexOfChild(kw1Var.U);
                        if (indexOfChild != -1) {
                            pvc pvcVar2 = new pvc(kw1Var.getParentActivity());
                            kw1Var.K2 = pvcVar2;
                            pvcVar2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            kw1Var.K2.l(kw1Var.L);
                            yu1Var.addView(kw1Var.K2, indexOfChild + 1, k1f.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = kw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = kw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            pvc pvcVar3 = kw1Var.K2;
                            int[] iArr = (int[]) pvcVar3.n1;
                            if (pvcVar3.getParent() instanceof View) {
                                vd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) pvcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > bm.M(80.0f)) {
                                    for (ia9 ia9Var : (ia9[]) pvcVar3.m1) {
                                        ia9Var.J(0, false, false);
                                        ia9Var.start();
                                    }
                                    pvcVar3.x(bm.M(5.0f) + vd2Var.getChecksX() + (i3 - iArr[0]), f + vd2Var.getChecksY() + bm.M(6.0f), true);
                                    kw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                kw1Var.e9();
                return;
            case 23:
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null && kw1Var.mc != 5) {
                    ys1Var.n1();
                    return;
                }
                return;
            case 24:
                ff2 ff2Var = ((ff2[]) kw1Var.c0.b)[0];
                qua quaVar = ff2Var.d;
                qua quaVar2 = ff2Var.e;
                kw1Var.U1 = !kw1Var.U1;
                quaVar.setPivotX(0.0f);
                quaVar2.setPivotX(0.0f);
                if (kw1Var.U1) {
                    quaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    quaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    quaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    quaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                bm.g3(kw1Var.V1, 6000L);
                return;
            case 25:
                m41.b0(kw1Var).I(2131623982, kh6.M0(2131753276, null), kh6.M0(2131753277, null)).j();
                return;
            case 26:
                kw1Var.m5(false);
                return;
            case 27:
                kw1Var.H9();
                return;
            case 28:
                kw1Var.Q9();
                return;
            default:
                if (kw1Var.getUserConfig().p()) {
                    kw1Var.Kc = null;
                    kw1Var.Bd(true);
                    m41.b0(kw1Var).c(kh6.M0(2131754481, null)).j();
                    kw1Var.getMessagesController().n0(true);
                    return;
                }
                kw1Var.showDialog(new ys8((e) kw1Var, 3, true));
                return;
        }
    }
}
