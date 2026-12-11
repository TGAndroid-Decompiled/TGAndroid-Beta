package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wb7 implements dc9 {
    public final e a;
    public final dc7 b;

    public wb7(dc7 dc7Var, e eVar) {
        this.b = dc7Var;
        this.a = eVar;
    }

    @Override
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        sc9 sc9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        sc9 sc9Var3;
        sc9 sc9Var4 = sc9Var;
        if (sc9Var4 != null) {
            dc7 dc7Var = this.b;
            vb7 vb7Var = dc7Var.e0;
            tb7 tb7Var = dc7Var.a0;
            int i = dc7Var.c;
            if (vb7Var != null) {
                if (!djc.h(i).p() && sc9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                td2 td2Var = dc7Var.Q;
                if (td2Var != null) {
                    ca7 messageObject = td2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = sc9Var4.c;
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
                            td2 td2Var2 = dc7Var.Q;
                            x97 j4 = dc7Var.j(messageObject);
                            if (dc7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            td2Var2.A3(messageObject, j4, z6, false, false, false);
                            vb7 vb7Var2 = dc7Var.e0;
                            if (z5) {
                                sc9Var3 = null;
                            } else {
                                sc9Var3 = sc9Var4;
                            }
                            vb7Var2.setSelectedReactionAnimated(sc9Var3);
                            if (dc7Var.e0.getReactionsWindow() != null && dc7Var.e0.getReactionsWindow().m != null) {
                                h73 h73Var = dc7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    sc9Var4 = null;
                                }
                                h73Var.setSelectedReaction(sc9Var4);
                                dc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        tb7Var.c();
                        if (!z5) {
                            tb7Var.n(dc7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        ub7 ub7Var = dc7Var.X;
                        if (ub7Var != null) {
                            ub7Var.setEffect(messageObject.k.effect);
                        }
                        dc7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (dc7Var.l0 != null) {
                        long j5 = sc9Var4.c;
                        if (j5 == dc7Var.I) {
                            dc7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            dc7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        ub7 ub7Var2 = dc7Var.X;
                        if (ub7Var2 != null) {
                            ub7Var2.setEffect(j);
                        }
                        dc7Var.m(dc7Var.I);
                        if (!z3) {
                            if (dc7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = li7.s1(i).Z0(dc7Var.I);
                            }
                            nm nmVar = dc7Var.J;
                            if (nmVar != null) {
                                if (dc7Var.I != 0 && Z0 != null) {
                                    nmVar.g(ay3.g(Z0.emoticon), true);
                                } else {
                                    nmVar.g(null, true);
                                }
                            }
                            vb7 vb7Var3 = dc7Var.e0;
                            if (z4) {
                                sc9Var2 = null;
                            } else {
                                sc9Var2 = sc9Var4;
                            }
                            vb7Var3.setSelectedReactionAnimated(sc9Var2);
                            if (dc7Var.e0.getReactionsWindow() != null && dc7Var.e0.getReactionsWindow().m != null) {
                                h73 h73Var2 = dc7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    sc9Var4 = null;
                                }
                                h73Var2.setSelectedReaction(sc9Var4);
                                dc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        tb7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = dc7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            dc7Var.a0.d(null, 0, null, new ca7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(dc7Var.G, dc7Var.b).Q(2131624214, 36, am.Q2(jh6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                dc7Var.H.invalidate();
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
    public final void t() {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
