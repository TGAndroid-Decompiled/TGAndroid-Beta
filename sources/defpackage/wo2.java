package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wo2 implements lgc, qu7, mgc {
    public final byte a;
    public final hp2 b;

    public wo2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        x6d x6dVar = a7dVar.a;
        os5 f = x6dVar.f(527);
        hp2 hp2Var = this.b;
        hp2Var.N1 = f;
        hp2Var.O1 = x6dVar.f(519);
        hp2Var.z1.j(hl.M(56.0f) + hp2Var.N1.b, hp2Var.N1.d, false);
        hp2Var.B1.invalidate();
        return a7d.b;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = hp2.P1;
        Object obj = accVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        hp2 hp2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = gd2.V(chat);
            TLRPC.Chat chat2 = hp2Var.p1;
            if (chat2 != null && (chat.creator || gd2.y(27, chat2))) {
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
                boolean v = jfc.v(user);
                TLRPC.Chat chat3 = hp2Var.p1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || gd2.y(27, chat3))) {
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
            jw5 I = jw5.I(hp2Var.c, null, view);
            I.b(2131232095, xd6.M0(2131751872, null), new em1(hp2Var, z2, z3, j, (byte) 2), true);
            I.Z(hp2Var.u1.d.Y0(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        hp2 hp2Var = this.b;
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                hp2Var.H0(accVar);
                return;
            case 1:
            default:
                int i2 = hp2.P1;
                hp2Var.E0(accVar);
                return;
            case 2:
                int i3 = hp2.P1;
                hp2Var.H0(accVar);
                return;
            case 3:
                int i4 = hp2.P1;
                e eVar = hp2Var.t1;
                if (!hp2Var.E0(accVar)) {
                    int i5 = accVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        hp2Var.q1 = !hp2Var.q1;
                        ef7.s1(hp2Var.a).s5(hp2Var.o1, hp2Var.q1);
                        if (view instanceof sob) {
                            ((sob) view).getCheckBox().c(hp2Var.q1, true);
                            return;
                        } else {
                            hp2Var.u1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        hp2Var.n1.F(1);
                        hp2Var.G1.e();
                        return;
                    } else {
                        Object obj3 = accVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = gd2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = qp2.b(hp2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                ny5 ny5Var = new ny5(hp2Var.getContext(), chat, null, hp2Var.t1, hp2Var.J0);
                                ny5Var.s1 = new e31((FrameLayout) hp2Var.b, hp2Var.J0);
                                ny5Var.show();
                                return;
                            } else if (b2 == 4) {
                                e31 e31Var = new e31((FrameLayout) hp2Var.b, hp2Var.J0);
                                if (z) {
                                    i = 2131751887;
                                } else {
                                    i = 2131751884;
                                }
                                ls2.u(null, i, e31Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar;
                            TLRPC.Chat chat3 = cv1Var.e;
                            TLRPC.User i6 = cv1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                hp2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (gd2.c0(chat)) {
                            if (gd2.a(chat)) {
                                cv1 cv1Var2 = new cv1(bundle);
                                up4.a(cv1Var2, th7.a(j, ef7.s1(hp2Var.a).Y3.getLong(uv6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(cv1Var2);
                            } else {
                                eVar.presentFragment(new r3c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new cv1(bundle));
                        }
                        hp2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
