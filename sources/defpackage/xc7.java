package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xc7 implements ld9 {
    public final e a;
    public final ed7 b;

    public xc7(ed7 ed7Var, e eVar) {
        this.b = ed7Var;
        this.a = eVar;
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        ae9 ae9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        ae9 ae9Var3;
        ae9 ae9Var4 = ae9Var;
        if (ae9Var4 != null) {
            ed7 ed7Var = this.b;
            wc7 wc7Var = ed7Var.e0;
            uc7 uc7Var = ed7Var.a0;
            int i = ed7Var.c;
            if (wc7Var != null) {
                if (!ilc.h(i).p() && ae9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yd2 yd2Var = ed7Var.Q;
                if (yd2Var != null) {
                    db7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = ae9Var4.c;
                        int i2 = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
                        b = 4;
                        int i3 = message.flags2;
                        if (i2 == 0) {
                            message.flags2 = i3 & (-5);
                            message.effect = 0L;
                            z5 = true;
                        } else {
                            message.flags2 = i3 | 4;
                            message.effect = j3;
                            z5 = false;
                        }
                        if (!z3) {
                            yd2 yd2Var2 = ed7Var.Q;
                            ya7 j4 = ed7Var.j(messageObject);
                            if (ed7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yd2Var2.B3(messageObject, j4, z6, false, false, false);
                            wc7 wc7Var2 = ed7Var.e0;
                            if (z5) {
                                ae9Var3 = null;
                            } else {
                                ae9Var3 = ae9Var4;
                            }
                            wc7Var2.setSelectedReactionAnimated(ae9Var3);
                            if (ed7Var.e0.getReactionsWindow() != null && ed7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var = ed7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    ae9Var4 = null;
                                }
                                v73Var.setSelectedReaction(ae9Var4);
                                ed7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        uc7Var.c();
                        if (!z5) {
                            uc7Var.n(ed7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        vc7 vc7Var = ed7Var.X;
                        if (vc7Var != null) {
                            vc7Var.setEffect(messageObject.k.effect);
                        }
                        ed7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (ed7Var.l0 != null) {
                        long j5 = ae9Var4.c;
                        if (j5 == ed7Var.I) {
                            ed7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            ed7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        vc7 vc7Var2 = ed7Var.X;
                        if (vc7Var2 != null) {
                            vc7Var2.setEffect(j);
                        }
                        ed7Var.m(ed7Var.I);
                        if (!z3) {
                            if (ed7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = oj7.s1(i).Z0(ed7Var.I);
                            }
                            om omVar = ed7Var.J;
                            if (omVar != null) {
                                if (ed7Var.I != 0 && Z0 != null) {
                                    omVar.g(ry3.g(Z0.emoticon), true);
                                } else {
                                    omVar.g(null, true);
                                }
                            }
                            wc7 wc7Var3 = ed7Var.e0;
                            if (z4) {
                                ae9Var2 = null;
                            } else {
                                ae9Var2 = ae9Var4;
                            }
                            wc7Var3.setSelectedReactionAnimated(ae9Var2);
                            if (ed7Var.e0.getReactionsWindow() != null && ed7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = ed7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    ae9Var4 = null;
                                }
                                v73Var2.setSelectedReaction(ae9Var4);
                                ed7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        uc7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = ed7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            ed7Var.a0.d(null, 0, null, new db7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(ed7Var.G, ed7Var.b).Q(2131624214, 36, bm.Q2(ki6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                ed7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
