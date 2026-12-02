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
public final class wl3 implements qic {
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
        stb stbVar;
        stb stbVar2;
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
                zg7.s1(((jm3) obj2).Q).F3(null, (TLRPC.User) obj, null, 0, null, false, false);
                return;
            case 2:
                TLRPC.User user2 = (TLRPC.User) obj;
                s2a s2aVar = (s2a) ((qn3) obj2);
                yk3 yk3Var = s2aVar.L0;
                if (user2 != null) {
                    rl3 rl3Var = yk3Var.M0;
                    if (rl3Var != null) {
                        rl3Var.g3();
                    }
                    zg7.s1(yk3Var.K0).F3(null, user2, null, 0, null, false, false);
                    s2aVar.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                cp3 cp3Var = (cp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (cp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(cp3Var.B())) {
                            if (cp3Var.J == null) {
                                cp3Var.J = cp3Var.B();
                            }
                            cp3Var.G(false);
                            cp3Var.y(charSequence2);
                            cp3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                cp3Var.getClass();
                return;
            case 4:
                ds3 ds3Var = (ds3) obj2;
                pkc pkcVar = (pkc) obj;
                t87 t87Var = ds3Var.c;
                if (t87Var != null) {
                    t87Var.r0 = pkcVar;
                    MediaController.y().i0(ds3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                xx3 xx3Var = (xx3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (xx3Var != null) {
                    xx3Var.run();
                    return;
                }
                return;
            case 7:
                k54 k54Var = (k54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (k54Var.e) {
                    i = 2;
                } else if (k54Var.d) {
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
                    k54Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    k54Var.e = z2;
                    np0 np0Var = k54Var.h;
                    if (np0Var != null) {
                        np0Var.a(Boolean.valueOf(k54Var.c), Boolean.valueOf(k54Var.d), Boolean.valueOf(k54Var.e));
                    }
                    if (k54Var.d && k54Var.getParentLayout() != null) {
                        for (e eVar : k54Var.getParentLayout().getFragmentStack()) {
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
                ((dk4) obj2).e.g0(true);
                return;
            case 9:
                jn4 jn4Var = (jn4) obj2;
                jn4Var.h(-1.0f);
                ol.e3(new ji4(jn4Var, (Runnable) obj, (byte) 5), 80L);
                return;
            case 10:
                ((sw4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + ol.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                return;
            case 11:
                ((az4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((g15) obj2).a();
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
                s85.m("approve session", str2);
                ((g85) obj2).a(str2);
                return;
            case 15:
                j95 j95Var = (j95) obj2;
                j95Var.w = j95Var.d[((Integer) obj).intValue()];
                j95Var.Z(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((tc5) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((zj5) obj2).c(true);
                return;
            case 18:
                ik5 ik5Var = (ik5) obj2;
                ik5Var.f = (ArrayList) obj;
                wa waVar = ik5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                vt5 vt5Var = (vt5) obj2;
                hia hiaVar = (hia) obj;
                zf9 zf9Var = vt5Var.a;
                if (hiaVar != null) {
                    float currentWeight = zf9Var.getCurrentWeight();
                    hiaVar.f = currentWeight;
                    double d = vt5Var.p;
                    if (d > 0.0d) {
                        hiaVar.f = (float) ((d / vt5Var.q) * currentWeight);
                    }
                    if (hiaVar.a.n() == 4) {
                        hiaVar.k *= hiaVar.f;
                    }
                }
                m28 painting = zf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new i28(painting, hiaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((t46) obj2).run();
                return;
            case 21:
                ((j86) obj2).k1((HashMap) obj);
                return;
            case 22:
                ca6 ca6Var = (ca6) obj2;
                Long l = (Long) obj;
                int i3 = ca6Var.b;
                ca6Var.c();
                if (l != null && l.longValue() > 0) {
                    user = zg7.s1(i3).X1(l);
                } else {
                    user = null;
                }
                if (user != null && user.bot) {
                    hr0.a(LaunchActivity.S(), i3, user);
                    return;
                } else {
                    utb.x(null, 2131747852, ca6.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((oc6) obj2).d0();
                return;
            case 24:
                al6 al6Var = (al6) obj2;
                String str4 = (String) obj;
                ve4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    al6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                rl6 rl6Var = (rl6) obj2;
                List list = (List) obj;
                if (rl6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = rl6Var.getContext();
                        ji0 a = xl4.a(context, (wjc) list.get(0));
                        sl6 sl6Var = rl6Var.h0;
                        stbVar = ((e) sl6Var).resourceProvider;
                        epb epbVar = new epb(context, stbVar);
                        if (a.b != null) {
                            epbVar.g(pf6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            epbVar.g(pf6.M0(2131750477, null), pf6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = pf6.M0(2131750478, null);
                            if (a.c.startsWith("+")) {
                                str = fc8.f().e(a.c);
                            } else {
                                str = a.c;
                            }
                            epbVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(epbVar, tye.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        stbVar2 = ((e) sl6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
                        String M02 = pf6.M0(2131750474, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M02;
                        pdVar.U = pf6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(pf6.M0(2131750479, null), new x54(rl6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        pdVar.setOnDismissListener(new kf(rl6Var, pdVar, zArr, (byte) 6));
                        rl6Var.d0 = pdVar;
                        pdVar.show();
                        return;
                    }
                    rl6Var.t(false);
                    return;
                }
                return;
            case 26:
                t18 t18Var = (t18) obj2;
                TextureView textureView = (TextureView) obj;
                t18Var.y0 = textureView;
                if (textureView != null) {
                    t18Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                v97 v97Var = (v97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = v97Var.e.a;
                a97 a97Var = v97Var.f;
                if (((s97) arrayList2.get(a97Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((s97) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (a97Var.getCurrentPosition() != i2) {
                        a97Var.D(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p97 p97Var = (p97) obj2;
                p97Var.n.y(p97Var.f.U((View) obj));
                return;
            default:
                ta7 ta7Var = (ta7) obj2;
                Integer num2 = (Integer) obj;
                ta7Var.getClass();
                if (num2.intValue() - ta7Var.d.d > ol.M(20.0f)) {
                    z3 = true;
                }
                ta7Var.b0 = z3;
                float f = ta7Var.c0;
                if (z3) {
                    f = Math.min(f, (ta7Var.F.getHeight() - num2.intValue()) - ta7Var.d0.getMeasuredHeight());
                }
                ta7Var.d0.animate().translationY(f - ta7Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                return;
        }
    }
}
