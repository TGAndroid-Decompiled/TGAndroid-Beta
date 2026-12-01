package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class yy implements Runnable {
    public final byte a;
    public final ov1 b;

    public yy(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        yc2 yc2Var;
        z77 messageObject;
        t69[] t69VarArr;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Cc();
                return;
            case 1:
                ov1Var.Ba("");
                return;
            case 2:
                ov1Var.uc = true;
                ov1Var.ed(true);
                return;
            case 3:
                us1 us1Var = ov1Var.Qb;
                if (us1Var != null) {
                    us1Var.requestLayout();
                    return;
                }
                return;
            case 4:
                ov1Var.E9();
                return;
            case 5:
                ov1Var.e8 = Integer.MAX_VALUE;
                ov1Var.g8 = false;
                ov1Var.h8 = 0L;
                ov1Var.i8 = null;
                ov1Var.j8 = null;
                ov1Var.k8 = null;
                ov1Var.l8 = -1;
                ov1Var.f8 = false;
                ov1Var.Fd(false);
                ov1Var.n8 = null;
                return;
            case 6:
                FrameLayout.LayoutParams e = vxe.e(-1, -2, 87);
                e.bottomMargin = ov1Var.a0.getMeasuredHeight();
                ov1Var.m1.addView(ov1Var.N1, e);
                ov1Var.N1.setTranslationY(-gl.n);
                ov1Var.N1.p(0.0f, ov1Var.a0.getEmojiButton().getX() + gl.M(22.0f));
                ov1Var.N1.w();
                return;
            case 7:
                ov1Var.Wb(false, true);
                return;
            case 8:
                ov1Var.getNotificationCenter().j(ov1Var.ea);
                return;
            case 9:
                ov1Var.d9();
                return;
            case 10:
                vm1 vm1Var = new vm1(ov1Var, (byte) 13);
                if (e6d.A()) {
                    vm1Var.run();
                    return;
                }
                apa apaVar = new apa(vm1Var, (byte) 20);
                e6d.h.add(apaVar);
                gl.e3(apaVar, 150L);
                return;
            case 11:
                ov1Var.W4();
                return;
            case 12:
                ov1Var.Fa(null, ov1Var.J8);
                ov1Var.J8 = null;
                return;
            case 13:
                gl.e0(ov1Var.A0, new mm0((byte) 5));
                xt1 xt1Var = ov1Var.D0;
                if (xt1Var != null) {
                    xt1Var.J(true);
                    return;
                }
                return;
            case 14:
                gl.e0(ov1Var.A0, new mm0((byte) 4));
                xt1 xt1Var2 = ov1Var.D0;
                if (xt1Var2 != null) {
                    xt1Var2.J(false);
                    return;
                }
                return;
            case 15:
                ov1Var.bd();
                return;
            case 16:
                ov1Var.l5();
                return;
            case 17:
                ov1Var.a0.o1();
                return;
            case 18:
                ov1 ov1Var2 = this.b;
                int i = ov1Var2.jc;
                if (i != 0) {
                    ov1Var2.K(i, ov1Var2.kc, ov1Var2.mc ? 1 : 0, ov1Var2.oc, ov1Var2.lc, ov1Var2.nc);
                    ov1Var2.jc = 0;
                    return;
                }
                return;
            case 19:
                if (!ov1Var.A3 && ov1Var.A0 != null && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
                    fsc fscVar = ov1Var.K2;
                    if (fscVar != null) {
                        if (fscVar.W) {
                            return;
                        }
                    } else {
                        cu1 cu1Var = ov1Var.m1;
                        int indexOfChild = cu1Var.indexOfChild(ov1Var.U);
                        if (indexOfChild != -1) {
                            fsc fscVar2 = new fsc(ov1Var.getParentActivity());
                            ov1Var.K2 = fscVar2;
                            fscVar2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            ov1Var.K2.l(ov1Var.L);
                            cu1Var.addView(ov1Var.K2, indexOfChild + 1, vxe.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = ov1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = ov1Var.A0.getChildAt(i2);
                        if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            fsc fscVar3 = ov1Var.K2;
                            int[] iArr = (int[]) fscVar3.Z0;
                            if (fscVar3.getParent() instanceof View) {
                                yc2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) fscVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > gl.M(80.0f)) {
                                    for (t69 t69Var : (t69[]) fscVar3.Y0) {
                                        t69Var.I(0, false, false);
                                        t69Var.start();
                                    }
                                    fscVar3.x(gl.M(5.0f) + yc2Var.getChecksX() + (i3 - iArr[0]), f + yc2Var.getChecksY() + gl.M(6.0f), true);
                                    ov1Var.getMessagesController().v4(0L, "NEWCOMER_TICKS");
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
            case 20:
                ov1Var.e9();
                return;
            case 21:
                ov1Var.h9();
                return;
            case 22:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && ov1Var.hc != 5) {
                    as1Var.o1();
                    return;
                }
                return;
            case 23:
                je2 je2Var = ((je2[]) ov1Var.c0.b)[0];
                era eraVar = je2Var.d;
                era eraVar2 = je2Var.e;
                ov1Var.U1 = !ov1Var.U1;
                eraVar.setPivotX(0.0f);
                eraVar2.setPivotX(0.0f);
                if (ov1Var.U1) {
                    eraVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    eraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    eraVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    eraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                gl.e3(ov1Var.V1, 6000L);
                return;
            case 24:
                p31.b0(ov1Var).I(2131623982, ue6.M0(2131753275, null), ue6.M0(2131753276, null)).j();
                return;
            case 25:
                ov1Var.m5(false);
                return;
            case 26:
                ov1Var.Q9();
                return;
            case 27:
                if (ov1Var.getUserConfig().p()) {
                    ov1Var.Fc = null;
                    ov1Var.yd(true);
                    p31.b0(ov1Var).c(ue6.M0(2131754481, null)).j();
                    ov1Var.getMessagesController().n0(true);
                    return;
                }
                ov1Var.showDialog(new op8((e) ov1Var, 3, true));
                return;
            case 28:
                gl.C2(ov1Var.Z0);
                return;
            default:
                ov1Var.H9();
                return;
        }
    }
}
