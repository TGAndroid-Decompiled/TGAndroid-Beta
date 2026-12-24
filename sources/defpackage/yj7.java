package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yj7 implements am9 {
    public final e a;
    public final fk7 b;

    public yj7(fk7 fk7Var, e eVar) {
        this.b = fk7Var;
        this.a = eVar;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect a1;
        pm9 pm9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        pm9 pm9Var3;
        pm9 pm9Var4 = pm9Var;
        if (pm9Var4 != null) {
            fk7 fk7Var = this.b;
            xj7 xj7Var = fk7Var.h0;
            vj7 vj7Var = fk7Var.d0;
            int i = fk7Var.c;
            if (xj7Var != null) {
                if (!hwc.h(i).p() && pm9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                eg2 eg2Var = fk7Var.T;
                if (eg2Var != null) {
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = pm9Var4.c;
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
                            eg2 eg2Var2 = fk7Var.T;
                            ai7 j4 = fk7Var.j(messageObject);
                            if (fk7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            eg2Var2.L3(messageObject, j4, z6, false, false);
                            xj7 xj7Var2 = fk7Var.h0;
                            if (z5) {
                                pm9Var3 = null;
                            } else {
                                pm9Var3 = pm9Var4;
                            }
                            xj7Var2.setSelectedReactionAnimated(pm9Var3);
                            if (fk7Var.h0.getReactionsWindow() != null && fk7Var.h0.getReactionsWindow().m != null) {
                                ca3 ca3Var = fk7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    pm9Var4 = null;
                                }
                                ca3Var.setSelectedReaction(pm9Var4);
                                fk7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vj7Var.c();
                        if (!z5) {
                            vj7Var.n(fk7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        wj7 wj7Var = fk7Var.a0;
                        if (wj7Var != null) {
                            wj7Var.setEffect(messageObject.k.effect);
                        }
                        fk7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (fk7Var.o0 != null) {
                        long j5 = pm9Var4.c;
                        if (j5 == fk7Var.L) {
                            fk7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            fk7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        wj7 wj7Var2 = fk7Var.a0;
                        if (wj7Var2 != null) {
                            wj7Var2.setEffect(j);
                        }
                        fk7Var.m(fk7Var.L);
                        if (!z3) {
                            if (fk7Var.L == 0) {
                                a1 = null;
                            } else {
                                a1 = pq7.v1(i).a1(fk7Var.L);
                            }
                            pn pnVar = fk7Var.M;
                            if (pnVar != null) {
                                if (fk7Var.L != 0 && a1 != null) {
                                    pnVar.g(u24.g(a1.emoticon), true);
                                } else {
                                    pnVar.g(null, true);
                                }
                            }
                            xj7 xj7Var3 = fk7Var.h0;
                            if (z4) {
                                pm9Var2 = null;
                            } else {
                                pm9Var2 = pm9Var4;
                            }
                            xj7Var3.setSelectedReactionAnimated(pm9Var2);
                            if (fk7Var.h0.getReactionsWindow() != null && fk7Var.h0.getReactionsWindow().m != null) {
                                ca3 ca3Var2 = fk7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    pm9Var4 = null;
                                }
                                ca3Var2.setSelectedReaction(pm9Var4);
                                fk7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        vj7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = fk7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            fk7Var.d0.d(null, 0, null, new fi7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new d61(fk7Var.J, fk7Var.b).Q(2131624228, 36, cn.R2(xo6.M0(2131754206, null), -1, 2, new ti0(eVar, b), null)).j();
                }
                fk7Var.K.invalidate();
            }
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
