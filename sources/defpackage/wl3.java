package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wl3 implements fkc {
    public final byte a;
    public final Object b;

    public wl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        int i;
        boolean z;
        TLRPC.User user;
        hvb hvbVar;
        hvb hvbVar2;
        String str;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((cm3) obj2).M((TLRPC.User) obj);
                return;
            case 1:
                kh7.s1(((jm3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                return;
            case 2:
                TLRPC.User user2 = (TLRPC.User) obj;
                z3a z3aVar = (z3a) ((qn3) obj2);
                yk3 yk3Var = z3aVar.L0;
                if (user2 != null) {
                    rl3 rl3Var = yk3Var.M0;
                    if (rl3Var != null) {
                        rl3Var.g3();
                    }
                    kh7.s1(yk3Var.K0).H3(null, user2, null, 0, null, false, false);
                    z3aVar.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                dp3 dp3Var = (dp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (dp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(dp3Var.B())) {
                            if (dp3Var.J == null) {
                                dp3Var.J = dp3Var.B();
                            }
                            dp3Var.G(false);
                            dp3Var.y(charSequence2);
                            dp3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                dp3Var.getClass();
                return;
            case 4:
                fs3 fs3Var = (fs3) obj2;
                emc emcVar = (emc) obj;
                e97 e97Var = fs3Var.c;
                if (e97Var != null) {
                    e97Var.r0 = emcVar;
                    MediaController.z().j0(fs3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                zx3 zx3Var = (zx3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zx3Var != null) {
                    zx3Var.run();
                    return;
                }
                return;
            case 7:
                l54 l54Var = (l54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (l54Var.e) {
                    i = 2;
                } else if (l54Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
                if (intValue != i) {
                    if (intValue == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l54Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    l54Var.e = z2;
                    op0 op0Var = l54Var.h;
                    if (op0Var != null) {
                        op0Var.a(Boolean.valueOf(l54Var.c), Boolean.valueOf(l54Var.d), Boolean.valueOf(l54Var.e));
                    }
                    if (l54Var.d && l54Var.getParentLayout() != null) {
                        for (e eVar : l54Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof rl3) {
                                jk3 jk3Var = ((rl3) eVar).H3;
                                if (jk3Var.c()) {
                                    jk3Var.a();
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                Boolean bool = (Boolean) obj;
                ((nk4) obj2).e.g0(true);
                return;
            case 9:
                tn4 tn4Var = (tn4) obj2;
                tn4Var.h(-1.0f);
                pl.f3(new vh4(tn4Var, (Runnable) obj, (byte) 7), 80L);
                return;
            case 10:
                ((cx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + pl.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                return;
            case 11:
                ((jz4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((p15) obj2).a();
                return;
            case 13:
                sa saVar = (sa) obj2;
                if (((String) obj) == null) {
                    z4 = true;
                }
                saVar.a(Boolean.valueOf(z4));
                return;
            case 14:
                String str2 = (String) obj;
                b95.m("approve session", str2);
                ((p85) obj2).a(str2);
                return;
            case 15:
                s95 s95Var = (s95) obj2;
                s95Var.w = s95Var.d[((Integer) obj).intValue()];
                s95Var.Z(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((cd5) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((ik5) obj2).c(true);
                return;
            case 18:
                rk5 rk5Var = (rk5) obj2;
                rk5Var.f = (ArrayList) obj;
                wa waVar = rk5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                du5 du5Var = (du5) obj2;
                oja ojaVar = (oja) obj;
                eh9 eh9Var = du5Var.a;
                if (ojaVar != null) {
                    float currentWeight = eh9Var.getCurrentWeight();
                    ojaVar.f = currentWeight;
                    double d = du5Var.p;
                    if (d > 0.0d) {
                        ojaVar.f = (float) ((d / du5Var.q) * currentWeight);
                    }
                    if (ojaVar.a.n() == 4) {
                        ojaVar.k *= ojaVar.f;
                    }
                }
                u38 painting = eh9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new p38(painting, ojaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((d56) obj2).run();
                return;
            case 21:
                ((u86) obj2).k1((HashMap) obj);
                return;
            case 22:
                na6 na6Var = (na6) obj2;
                Long l = (Long) obj;
                int i3 = na6Var.b;
                na6Var.c();
                if (l != null && l.longValue() > 0) {
                    user = kh7.s1(i3).X1(l);
                } else {
                    user = null;
                }
                if (user != null && user.bot) {
                    ir0.a(LaunchActivity.S(), i3, user);
                    return;
                } else {
                    wub.y(null, 2131747812, na6.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((zc6) obj2).d0();
                return;
            case 24:
                ml6 ml6Var = (ml6) obj2;
                String str4 = (String) obj;
                ef4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    ml6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                cm6 cm6Var = (cm6) obj2;
                List list = (List) obj;
                if (cm6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = cm6Var.getContext();
                        ki0 a = gm4.a(context, (llc) list.get(0));
                        dm6 dm6Var = cm6Var.h0;
                        hvbVar = ((e) dm6Var).resourceProvider;
                        rqb rqbVar = new rqb(context, hvbVar);
                        if (a.b != null) {
                            rqbVar.g(ag6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            rqbVar.g(ag6.M0(2131750477, null), ag6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = ag6.M0(2131750478, null);
                            if (a.c.startsWith("+")) {
                                str = nd8.g().f(a.c);
                            } else {
                                str = a.c;
                            }
                            rqbVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(rqbVar, j0f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        hvbVar2 = ((e) dm6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, context);
                        String M02 = ag6.M0(2131750474, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M02;
                        qdVar.U = ag6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(ag6.M0(2131750479, null), new y54(cm6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        qdVar.setOnDismissListener(new lf(cm6Var, qdVar, zArr, (byte) 6));
                        cm6Var.d0 = qdVar;
                        qdVar.show();
                        return;
                    }
                    cm6Var.t(false);
                    return;
                }
                return;
            case 26:
                a38 a38Var = (a38) obj2;
                TextureView textureView = (TextureView) obj;
                a38Var.y0 = textureView;
                if (textureView != null) {
                    a38Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                ga7 ga7Var = (ga7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = ga7Var.e.a;
                l97 l97Var = ga7Var.f;
                if (((da7) arrayList2.get(l97Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((da7) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (l97Var.getCurrentPosition() != i2) {
                        l97Var.D(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                aa7 aa7Var = (aa7) obj2;
                aa7Var.n.y(aa7Var.f.U((View) obj));
                return;
            default:
                eb7 eb7Var = (eb7) obj2;
                Integer num2 = (Integer) obj;
                eb7Var.getClass();
                if (num2.intValue() - eb7Var.d.d > pl.M(20.0f)) {
                    z3 = true;
                }
                eb7Var.b0 = z3;
                float f = eb7Var.c0;
                if (z3) {
                    f = Math.min(f, (eb7Var.F.getHeight() - num2.intValue()) - eb7Var.d0.getMeasuredHeight());
                }
                eb7Var.d0.animate().translationY(f - eb7Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                return;
        }
    }
}
