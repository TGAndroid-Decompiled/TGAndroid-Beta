package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xq2 implements omc, sz7, pmc {
    public final byte a;
    public final ir2 b;

    public xq2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = ir2.L1;
        Object obj = zhcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        ir2 ir2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = bf2.V(chat);
            TLRPC.Chat chat2 = ir2Var.l1;
            if (chat2 != null && (chat.creator || bf2.y(27, chat2))) {
                z = true;
            } else {
                z = false;
            }
            j = j2;
            z3 = V;
            z2 = false;
        } else {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j3 = user.id;
                boolean v = klc.v(user);
                TLRPC.Chat chat3 = ir2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || bf2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                j = j3;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        if (z) {
            q06 I = q06.I(ir2Var.c, null, view);
            I.b(2131232097, fi6.M0(2131751874, null), new kn1(ir2Var, z2, z3, j, (byte) 2), true);
            I.Z(ir2Var.q1.d.b1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        ir2 ir2Var = this.b;
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                ir2Var.B0(zhcVar);
                return;
            case 1:
            default:
                int i2 = ir2.L1;
                ir2Var.y0(zhcVar);
                return;
            case 2:
                int i3 = ir2.L1;
                ir2Var.B0(zhcVar);
                return;
            case 3:
                int i4 = ir2.L1;
                e eVar = ir2Var.p1;
                if (!ir2Var.y0(zhcVar)) {
                    int i5 = zhcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        ir2Var.m1 = !ir2Var.m1;
                        ij7.s1(ir2Var.a).t5(ir2Var.k1, ir2Var.m1);
                        if (view instanceof sub) {
                            ((sub) view).getCheckBox().c(ir2Var.m1, true);
                            return;
                        } else {
                            ir2Var.q1.d.h3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        ir2Var.j1.E(1);
                        ir2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = zhcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = bf2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = rr2.b(ir2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                t26 t26Var = new t26(ir2Var.getContext(), chat, null, ir2Var.p1, ir2Var.H0);
                                t26Var.o1 = new m41((FrameLayout) ir2Var.b, ir2Var.H0);
                                t26Var.show();
                                return;
                            } else if (b2 == 4) {
                                m41 m41Var = new m41((FrameLayout) ir2Var.b, ir2Var.H0);
                                if (z) {
                                    i = 2131751889;
                                } else {
                                    i = 2131751886;
                                }
                                zu2.u(null, i, m41Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar;
                            TLRPC.Chat chat3 = gw1Var.e;
                            TLRPC.User h = gw1Var.h();
                            if ((chat3 != null && chat3.id == (-j)) || (h != null && h.id == j)) {
                                ir2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (bf2.c0(chat)) {
                            if (bf2.a(chat)) {
                                gw1 gw1Var2 = new gw1(bundle);
                                ms4.a(gw1Var2, vl7.a(j, ij7.s1(ir2Var.a).a4.getLong(a37.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(gw1Var2);
                            } else {
                                eVar.presentFragment(new s9c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new gw1(bundle));
                        }
                        ir2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        bdd bddVar = eddVar.a;
        sw5 f = bddVar.f(527);
        ir2 ir2Var = this.b;
        ir2Var.J1 = f;
        ir2Var.K1 = bddVar.f(519);
        ir2Var.v1.j(bm.M(56.0f) + ir2Var.J1.b, ir2Var.J1.d, false);
        ir2Var.x1.invalidate();
        return edd.b;
    }
}
