package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yd7 implements gf9 {
    public final e a;
    public final fe7 b;

    public yd7(fe7 fe7Var, e eVar) {
        this.b = fe7Var;
        this.a = eVar;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        vf9 vf9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        vf9 vf9Var3;
        vf9 vf9Var4 = vf9Var;
        if (vf9Var4 != null) {
            fe7 fe7Var = this.b;
            xd7 xd7Var = fe7Var.e0;
            vd7 vd7Var = fe7Var.a0;
            int i = fe7Var.c;
            if (xd7Var != null) {
                if (!znc.h(i).p() && vf9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yd2 yd2Var = fe7Var.Q;
                if (yd2Var != null) {
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = vf9Var4.c;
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
                            yd2 yd2Var2 = fe7Var.Q;
                            ac7 j4 = fe7Var.j(messageObject);
                            if (fe7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yd2Var2.K3(messageObject, j4, z6, false, false);
                            xd7 xd7Var2 = fe7Var.e0;
                            if (z5) {
                                vf9Var3 = null;
                            } else {
                                vf9Var3 = vf9Var4;
                            }
                            xd7Var2.setSelectedReactionAnimated(vf9Var3);
                            if (fe7Var.e0.getReactionsWindow() != null && fe7Var.e0.getReactionsWindow().m != null) {
                                q73 q73Var = fe7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    vf9Var4 = null;
                                }
                                q73Var.setSelectedReaction(vf9Var4);
                                fe7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vd7Var.c();
                        if (!z5) {
                            vd7Var.n(fe7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        wd7 wd7Var = fe7Var.X;
                        if (wd7Var != null) {
                            wd7Var.setEffect(messageObject.k.effect);
                        }
                        fe7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (fe7Var.l0 != null) {
                        long j5 = vf9Var4.c;
                        if (j5 == fe7Var.I) {
                            fe7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            fe7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        wd7 wd7Var2 = fe7Var.X;
                        if (wd7Var2 != null) {
                            wd7Var2.setEffect(j);
                        }
                        fe7Var.m(fe7Var.I);
                        if (!z3) {
                            if (fe7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = pk7.u1(i).Z0(fe7Var.I);
                            }
                            om omVar = fe7Var.J;
                            if (omVar != null) {
                                if (fe7Var.I != 0 && Z0 != null) {
                                    omVar.g(sy3.g(Z0.emoticon), true);
                                } else {
                                    omVar.g(null, true);
                                }
                            }
                            xd7 xd7Var3 = fe7Var.e0;
                            if (z4) {
                                vf9Var2 = null;
                            } else {
                                vf9Var2 = vf9Var4;
                            }
                            xd7Var3.setSelectedReactionAnimated(vf9Var2);
                            if (fe7Var.e0.getReactionsWindow() != null && fe7Var.e0.getReactionsWindow().m != null) {
                                q73 q73Var2 = fe7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    vf9Var4 = null;
                                }
                                q73Var2.setSelectedReaction(vf9Var4);
                                fe7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vd7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = fe7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            fe7Var.a0.d(null, 0, null, new fc7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new j41(fe7Var.G, fe7Var.b).Q(2131624215, 36, bm.R2(wi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                fe7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void y() {
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
