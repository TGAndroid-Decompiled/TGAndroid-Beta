package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xa7 implements ya9 {
    public final e a;
    public final eb7 b;

    public xa7(eb7 eb7Var, e eVar) {
        this.b = eb7Var;
        this.a = eVar;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        nb9 nb9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        nb9 nb9Var3;
        nb9 nb9Var4 = nb9Var;
        if (nb9Var4 != null) {
            eb7 eb7Var = this.b;
            wa7 wa7Var = eb7Var.e0;
            ua7 ua7Var = eb7Var.a0;
            int i = eb7Var.c;
            if (wa7Var != null) {
                if (!nic.h(i).p() && nb9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ld2 ld2Var = eb7Var.Q;
                if (ld2Var != null) {
                    e97 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = nb9Var4.c;
                        int i2 = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
                        int i3 = message.flags2;
                        if (i2 == 0) {
                            message.flags2 = i3 & (-5);
                            message.effect = 0L;
                            z5 = true;
                        } else {
                            message.flags2 = i3 | 4;
                            message.effect = j4;
                            z5 = false;
                        }
                        if (!z3) {
                            ld2 ld2Var2 = eb7Var.Q;
                            j2 = j3;
                            z87 j5 = eb7Var.j(messageObject);
                            if (eb7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ld2Var2.z3(messageObject, j5, z6, false, false, false);
                            wa7 wa7Var2 = eb7Var.e0;
                            if (z5) {
                                nb9Var3 = null;
                            } else {
                                nb9Var3 = nb9Var4;
                            }
                            wa7Var2.setSelectedReactionAnimated(nb9Var3);
                            if (eb7Var.e0.getReactionsWindow() != null && eb7Var.e0.getReactionsWindow().m != null) {
                                z63 z63Var = eb7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    nb9Var4 = null;
                                }
                                z63Var.setSelectedReaction(nb9Var4);
                                eb7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        ua7Var.c();
                        if (!z5) {
                            ua7Var.n(eb7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        va7 va7Var = eb7Var.X;
                        if (va7Var != null) {
                            va7Var.setEffect(messageObject.k.effect);
                        }
                        eb7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (eb7Var.l0 != null) {
                    long j6 = nb9Var4.c;
                    if (j6 == eb7Var.I) {
                        eb7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        eb7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    va7 va7Var2 = eb7Var.X;
                    if (va7Var2 != null) {
                        va7Var2.setEffect(j);
                    }
                    eb7Var.m(eb7Var.I);
                    if (!z3) {
                        if (eb7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = kh7.s1(i).Z0(eb7Var.I);
                        }
                        cm cmVar = eb7Var.J;
                        if (cmVar != null) {
                            if (eb7Var.I != 0 && Z0 != null) {
                                cmVar.g(ux3.g(Z0.emoticon), true);
                            } else {
                                cmVar.g(null, true);
                            }
                        }
                        wa7 wa7Var3 = eb7Var.e0;
                        if (z4) {
                            nb9Var2 = null;
                        } else {
                            nb9Var2 = nb9Var4;
                        }
                        wa7Var3.setSelectedReactionAnimated(nb9Var2);
                        if (eb7Var.e0.getReactionsWindow() != null && eb7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = eb7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                nb9Var4 = null;
                            }
                            z63Var2.setSelectedReaction(nb9Var4);
                            eb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ua7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = eb7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        eb7Var.a0.d(null, 0, null, new e97(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new c41(eb7Var.G, eb7Var.b).Q(2131624213, 36, pl.P2(ag6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                eb7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
