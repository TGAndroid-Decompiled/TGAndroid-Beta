package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
public final class wh4 implements z89 {
    public final byte a;
    public final Object b;

    public wh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void e(int i, View view) {
        id7 id7Var;
        boolean z;
        id7 id7Var2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        w21 K;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        yn8 yn8Var;
        TLRPC.Document document;
        x19 x19Var;
        t59 t59Var;
        byte b = this.a;
        String str2 = "";
        long j = 0;
        int i8 = 0;
        r14 = false;
        r14 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                xh4 xh4Var = (xh4) obj;
                qt2 qt2Var = xh4Var.t1;
                ArrayList arrayList = ((xh4) xh4Var.n1.e).u1;
                if (i < arrayList.size()) {
                    id7Var = (id7) arrayList.get(i);
                } else {
                    id7Var = null;
                }
                if (view instanceof hx0) {
                    z = ((hx0) view).e;
                } else {
                    z = false;
                }
                dk3 dk3Var = (dk3) ((tg2) qt2Var.b).b;
                ArrayList arrayList2 = dk3Var.K2;
                ArrayList E0 = xh4.E0(dk3Var, id7Var, arrayList2, true, false);
                if (!z) {
                    if (id7Var != null) {
                        i2 = id7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = E0.size() + i2;
                    if ((size > dk3Var.getMessagesController().l4.j1.f() && !dk3Var.getUserConfig().p()) || size > dk3Var.getMessagesController().l4.k1.f()) {
                        Context context = dk3Var.fragmentView.getContext();
                        i3 = ((e) dk3Var).currentAccount;
                        dk3Var.showDialog(new o56(4, i3, null, context, dk3Var));
                        xh4Var.dismiss();
                        return;
                    }
                }
                if (id7Var != null) {
                    LongSparseIntArray longSparseIntArray = id7Var.j;
                    if (z) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            id7Var.i.add((Long) arrayList2.get(i9));
                            id7Var.h.remove(arrayList2.get(i9));
                        }
                        id7 id7Var3 = id7Var;
                        kg4.y0(id7Var3, id7Var.g, id7Var.b, id7Var.c, id7Var.n, id7Var.m, id7Var.h, id7Var.i, longSparseIntArray, false, false, true, true, false, dk3Var, null);
                        if (arrayList2.size() == 1) {
                            j = ((Long) arrayList2.get(0)).longValue();
                        }
                        long j2 = j;
                        UndoView v3 = dk3Var.v3();
                        if (v3 != null) {
                            v3.k(j2, 21, Integer.valueOf(arrayList2.size()), id7Var3, null, null);
                        }
                        dk3Var = dk3Var;
                    } else {
                        id7 id7Var4 = id7Var;
                        if (!E0.isEmpty()) {
                            for (int i10 = 0; i10 < E0.size(); i10++) {
                                id7Var4.i.remove(E0.get(i10));
                            }
                            id7Var4.h.addAll(E0);
                            id7Var2 = id7Var4;
                            kg4.y0(id7Var2, id7Var4.g, id7Var4.b, id7Var4.c, id7Var4.n, id7Var4.m, id7Var4.h, id7Var4.i, longSparseIntArray, false, false, true, true, false, dk3Var, null);
                        } else {
                            id7Var2 = id7Var4;
                        }
                        dk3Var = dk3Var;
                        if (E0.size() == 1) {
                            j = ((Long) E0.get(0)).longValue();
                        }
                        long j3 = j;
                        id7 id7Var5 = id7Var2;
                        UndoView v32 = dk3Var.v3();
                        if (v32 != null) {
                            v32.k(j3, 20, Integer.valueOf(E0.size()), id7Var5, null, null);
                        }
                    }
                } else {
                    dk3Var.presentFragment(new kg4(null, E0));
                }
                dk3Var.z3(true);
                xh4Var.dismiss();
                return;
            case 1:
                hm4 hm4Var = (hm4) obj;
                Runnable runnable = ((zl4) hm4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    hm4Var.c(false);
                    return;
                }
                return;
            case 2:
                no4 no4Var = (no4) obj;
                ArrayList arrayList3 = no4Var.b2;
                ArrayList arrayList4 = no4Var.d2;
                if ((view instanceof zd5) && (i4 = (i - 1) - no4Var.m2) >= 0 && i4 < arrayList3.size()) {
                    long n = fg3.n((TLRPC.Peer) arrayList3.get(i4));
                    if (arrayList4.contains(Long.valueOf(n))) {
                        if (no4Var.c2.contains(Long.valueOf(n))) {
                            int i11 = -no4Var.x2;
                            no4Var.x2 = i11;
                            gl.B3(i11, view, null);
                            yw0.APP_ERROR.a();
                            ArrayList arrayList5 = new ArrayList();
                            int i12 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = no4Var.r1;
                            if (i12 >= 0) {
                                arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (fd2.V(M02)) {
                                    M0 = sc6.M0(2131750628, null);
                                } else {
                                    M0 = sc6.M0(2131750629, null);
                                }
                                arrayList5.add(M02);
                                str = M0;
                            }
                            if (no4Var.y2 != n || System.currentTimeMillis() - no4Var.z2 > 1500) {
                                no4Var.y2 = n;
                                no4Var.z2 = System.currentTimeMillis();
                                w21 g = new e31(no4Var.f2, null).g(str, arrayList5);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList4.remove(Long.valueOf(n));
                        ((zd5) view).c(false, true);
                    } else {
                        arrayList4.add(Long.valueOf(n));
                        ((zd5) view).c(true, true);
                    }
                    no4Var.d1(true);
                    no4Var.e1();
                    no4Var.Z0(false);
                    return;
                }
                return;
            case 3:
                be5 be5Var = (be5) obj;
                if (be5Var.getParentActivity() != null) {
                    if (i != be5Var.n && i != 0) {
                        if (i == be5Var.s) {
                            if (be5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", be5Var.f.link);
                                    be5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, sc6.M0(2131748856, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == be5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(be5Var.getParentActivity());
                            alertDialog$Builder.a.U = sc6.M0(2131745745, null);
                            alertDialog$Builder.a.S = sc6.M0(2131745742, null);
                            alertDialog$Builder.j(sc6.M0(2131745743, null), new b15(be5Var, (byte) 9));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            be5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (be5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", be5Var.f.link));
                            e31.j(be5Var).j();
                            return;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((le5) obj).d0(i, view);
                return;
            case 5:
                qe5 qe5Var = (qe5) obj;
                if (i == qe5Var.c2) {
                    qe5Var.a2.a.b1(true);
                    qe5Var.dismiss();
                    return;
                } else if (view instanceof qk6) {
                    qk6 qk6Var = (qk6) view;
                    if (!qe5Var.Z1.contains(Long.valueOf(qk6Var.getUserId()))) {
                        qe5Var.a2.a.f1(qk6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 6:
                ((ht5) obj).c0(i, view);
                return;
            case 7:
                he8 he8Var = (he8) obj;
                sx7 sx7Var = (sx7) sx7.a().get(i);
                he8Var.e1.setTypeface(sx7Var.a);
                y88 e3 = y88.e(he8Var.z1);
                String str3 = sx7Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                q44 q44Var = he8Var.C0;
                if (q44Var instanceof hob) {
                    ((hob) q44Var).setTypeface(sx7Var);
                }
                he8Var.B0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).g0(i, view);
                return;
            case 9:
                o56 o56Var = (o56) obj;
                HashSet hashSet = o56Var.t2;
                if (view instanceof jb) {
                    jb jbVar = (jb) view;
                    TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    jbVar.r.a(hashSet.contains(currentChannel), true);
                    o56Var.w1();
                    return;
                } else if (view instanceof zd5) {
                    if (o56Var.T1 || ((i5 = o56Var.c2) != 11 && i5 != 34)) {
                        zd5 zd5Var = (zd5) view;
                        Object object = zd5Var.getObject();
                        if (zd5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j4 = ((TLRPC.User) object).id;
                                int i13 = -o56Var.P2;
                                o56Var.P2 = i13;
                                gl.B3(i13, zd5Var, null);
                                yw0.APP_ERROR.a();
                                if (j4 >= 0) {
                                    str2 = cec.l(ce7.s1(o56Var.a).X1(Long.valueOf(j4)));
                                }
                                boolean M3 = ce7.s1(o56Var.a).M3();
                                ViewGroup viewGroup = o56Var.b;
                                if (M3) {
                                    K = new e31((FrameLayout) viewGroup, o56Var.J0).Q(2131624213, 36, gl.T2(sc6.a0(null, null, 2131743407, str2)));
                                } else {
                                    K = new e31((FrameLayout) viewGroup, o56Var.J0).K(2131624213, gl.T2(sc6.a0(null, null, 2131743407, str2)), sc6.M0(2131743406, null), new y46(o56Var, (byte) 0));
                                }
                                K.j();
                                return;
                            }
                            return;
                        }
                        if (hashSet.contains(object)) {
                            hashSet.remove(object);
                        } else {
                            hashSet.add(object);
                        }
                        zd5Var.c(hashSet.contains(object), true);
                        o56Var.w1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 10:
            case 11:
                ((x17) obj).h(view);
                return;
            case 12:
                ((x77) obj).onBackPressed();
                return;
            case 13:
                g87 g87Var = (g87) obj;
                int i14 = g87Var.J;
                if (i >= i14 && i < g87Var.K) {
                    y57 y57Var = (y57) g87Var.y.get(i - i14);
                    if (y57Var.w4()) {
                        if (!g87Var.b0(y57Var)) {
                            g87Var.getOrCreateStoryViewer().J(g87Var.getParentActivity(), y57Var.l, a9b.a(g87Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = y57.B0(y57Var.k);
                    Bundle bundle = new Bundle();
                    if (fg3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", y57Var.e1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (g87Var.getMessagesController().C(bundle, g87Var, null, null)) {
                        g87Var.presentFragment(new cv1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                cx7 cx7Var = (cx7) obj;
                cx7Var.j3.accept(Integer.valueOf(cx7Var.i3.b(i)));
                y88 y88Var = cx7Var.i3;
                y88Var.c.put(Integer.valueOf(y88Var.f), Integer.valueOf(y88Var.b(i)));
                y88Var.e = true;
                return;
            case 15:
                ndb ndbVar = (ndb) obj;
                sx7 sx7Var2 = (sx7) sx7.a().get(i);
                ndbVar.V0.setTypeface(sx7Var2.a);
                y88 e4 = y88.e(ndbVar.p1);
                String str4 = sx7Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                q44 q44Var2 = ndbVar.t0;
                if (q44Var2 instanceof hob) {
                    ((hob) q44Var2).setTypeface(sx7Var2);
                }
                ndbVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).q0(i, view);
                return;
            case 17:
                f68 f68Var = (f68) obj;
                f68Var.a(i, true);
                r58 r58Var = f68Var.h;
                if (r58Var != null) {
                    r58Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                jb8 jb8Var = (jb8) obj;
                ArrayList arrayList6 = jb8Var.n;
                ArrayList arrayList7 = jb8Var.f;
                hp6 hp6Var = jb8Var.K;
                if (hp6Var == null) {
                    if (arrayList7.isEmpty()) {
                        if (i < arrayList6.size()) {
                            String str5 = (String) arrayList6.get(i);
                            ib8 ib8Var = jb8Var.u0;
                            if (ib8Var != null) {
                                ib8Var.F(str5);
                                return;
                            }
                            jb8Var.Q.getSearchField().setText(str5);
                            jb8Var.Q.getSearchField().setSelection(str5.length());
                            jb8Var.e0(jb8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jb8Var.getParentActivity());
                            alertDialog$Builder2.a.S = sc6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = sc6.M0(2131752018, null);
                            alertDialog$Builder2.j(sc6.M0(2131752056, null), new bb8(jb8Var, (byte) 0));
                            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder2.a;
                            jb8Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    arrayList7 = hp6Var.e;
                }
                if (i >= 0 && i < arrayList7.size()) {
                    r7 r7Var = jb8Var.Q;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    if (jb8Var.Z) {
                        jb8Var.d0(view, arrayList7.get(i));
                        return;
                    }
                    byte b2 = jb8Var.U;
                    if (b2 != 1) {
                        i6 = 3;
                        if (b2 != 3) {
                            if (b2 != 2) {
                                i6 = 10;
                                if (b2 != 10) {
                                    if (jb8Var.V == null) {
                                        i8 = 4;
                                    }
                                    i6 = i8;
                                }
                            }
                            PhotoViewer.q0().T1(null, jb8Var, null);
                            PhotoViewer q0 = PhotoViewer.q0();
                            int i15 = jb8Var.I;
                            boolean z5 = jb8Var.J;
                            q0.h = i15;
                            q0.n = z5;
                            PhotoViewer.q0().o1(arrayList7, i, i6, jb8Var.m0, jb8Var.y0, jb8Var.V);
                            return;
                        }
                    }
                    i6 = 1;
                    PhotoViewer.q0().T1(null, jb8Var, null);
                    PhotoViewer q02 = PhotoViewer.q0();
                    int i152 = jb8Var.I;
                    boolean z52 = jb8Var.J;
                    q02.h = i152;
                    q02.n = z52;
                    PhotoViewer.q0().o1(arrayList7, i, i6, jb8Var.m0, jb8Var.y0, jb8Var.V);
                    return;
                }
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                ArrayList arrayList8 = photoViewer.f7;
                if (!arrayList8.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < arrayList8.size()) {
                    Object obj2 = arrayList8.get(photoViewer.O4);
                    if (obj2 instanceof kp6) {
                        ((kp6) obj2).s = photoViewer.k0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = arrayList8.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 20:
                yj8 yj8Var = (yj8) obj;
                boolean[] zArr = yj8Var.x;
                if (i == yj8Var.p0) {
                    yj8Var.f0();
                    return;
                } else if (view instanceof lnb) {
                    lnb lnbVar = (lnb) view;
                    boolean z6 = yj8Var.M;
                    qhb qhbVar = yj8Var.R;
                    if (qhbVar != null) {
                        qhbVar.f();
                    }
                    if (yj8Var.J) {
                        int i16 = -yj8Var.P;
                        yj8Var.P = i16;
                        gl.B3(i16, lnbVar, null);
                        yw0.APP_ERROR.a();
                        return;
                    }
                    if (i == yj8Var.s0) {
                        z2 = !yj8Var.H;
                        yj8Var.H = z2;
                    } else {
                        int i17 = yj8Var.v0;
                        if (i == i17) {
                            z2 = !yj8Var.I;
                            yj8Var.I = z2;
                        } else {
                            if (i == yj8Var.w0) {
                                z3 = !yj8Var.K;
                                yj8Var.K = z3;
                                yj8Var.t0();
                                int i18 = yj8Var.v0;
                                if (i18 >= 0 && i17 < 0) {
                                    yj8Var.b.i(i18);
                                } else if (i17 >= 0 && i18 < 0) {
                                    yj8Var.b.s(i17);
                                }
                            } else if (i == yj8Var.t0) {
                                boolean z7 = yj8Var.L;
                                z3 = !z7;
                                yj8Var.L = z3;
                                if (!z7 && yj8Var.M) {
                                    int i19 = yj8Var.k0;
                                    yj8Var.M = false;
                                    yj8Var.t0();
                                    na9 L = yj8Var.c.L(yj8Var.u0);
                                    if (L != null) {
                                        ((lnb) L.a).setChecked(false);
                                    } else {
                                        yj8Var.b.g(yj8Var.u0);
                                    }
                                    yj8Var.b.q(i19, 2);
                                }
                            } else if (yj8Var.O == 0) {
                                z2 = !yj8Var.M;
                                yj8Var.M = z2;
                                int i20 = yj8Var.k0;
                                yj8Var.t0();
                                boolean z8 = yj8Var.M;
                                wj8 wj8Var = yj8Var.b;
                                if (z8) {
                                    wj8Var.p(yj8Var.k0, 2);
                                } else {
                                    wj8Var.q(i20, 2);
                                }
                                if (yj8Var.M && yj8Var.L) {
                                    yj8Var.L = false;
                                    na9 L2 = yj8Var.c.L(yj8Var.t0);
                                    if (L2 != null) {
                                        ((lnb) L2.a).setChecked(false);
                                    } else {
                                        yj8Var.b.g(yj8Var.t0);
                                    }
                                }
                                if (yj8Var.M) {
                                    int i21 = 0;
                                    boolean z9 = false;
                                    while (i21 < zArr.length) {
                                        if (z9) {
                                            zArr[i21] = false;
                                        } else if (zArr[i21]) {
                                            z9 = true;
                                        }
                                        i21++;
                                        z9 = z9;
                                    }
                                }
                            } else {
                                return;
                            }
                            z2 = z3;
                        }
                    }
                    if (yj8Var.N && !yj8Var.M) {
                        yj8Var.c.getChildCount();
                        yj8Var.h.a();
                    }
                    for (int i22 = yj8Var.o0; i22 < yj8Var.o0 + yj8Var.E; i22++) {
                        na9 L3 = yj8Var.c.L(i22);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof bk8) {
                                bk8 bk8Var = (bk8) view2;
                                bk8Var.n(yj8Var.M, true);
                                bk8Var.r.a(zArr[i22 - yj8Var.o0], z6);
                                if (bk8Var.getTop() > gl.M(40.0f) && i == yj8Var.u0 && !yj8Var.N) {
                                    yj8Var.h.c(bk8Var.getCheckBox());
                                    yj8Var.N = true;
                                }
                            }
                        }
                    }
                    lnbVar.setChecked(z2);
                    yj8Var.i0();
                    return;
                } else {
                    return;
                }
            case 21:
                ((PremiumPreviewFragment) obj).r0(i, view);
                return;
            case 22:
                wn8 wn8Var = (wn8) obj;
                PremiumPreviewFragment premiumPreviewFragment = wn8Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                tn8 tn8Var = wn8Var.e;
                if (view.isEnabled() && (view instanceof jo8)) {
                    jo8 jo8Var = (jo8) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(jo8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    jo8Var.c(true, true);
                    for (int i23 = 0; i23 < tn8Var.getChildCount(); i23++) {
                        View childAt = tn8Var.getChildAt(i23);
                        if (childAt instanceof jo8) {
                            jo8 jo8Var2 = (jo8) childAt;
                            if (jo8Var2.getTier() != jo8Var.getTier()) {
                                jo8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < tn8Var.getHiddenChildCount(); i24++) {
                        View X = tn8Var.X(i24);
                        if (X instanceof jo8) {
                            jo8 jo8Var3 = (jo8) X;
                            if (jo8Var3.getTier() != jo8Var.getTier()) {
                                jo8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < tn8Var.getCachedChildCount(); i25++) {
                        View Q = tn8Var.Q(i25);
                        if (Q instanceof jo8) {
                            jo8 jo8Var4 = (jo8) Q;
                            if (jo8Var4.getTier() != jo8Var.getTier()) {
                                jo8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < tn8Var.getAttachedScrapChildCount(); i26++) {
                        View P = tn8Var.P(i26);
                        if (P instanceof jo8) {
                            jo8 jo8Var5 = (jo8) P;
                            if (jo8Var5.getTier() != jo8Var.getTier()) {
                                jo8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((yn8Var = premiumPreviewFragment.f) != null && yn8Var.a.months < ((yn8) arrayList9.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z4 = true;
                    }
                    gl.S3(frameLayout, z4);
                    return;
                }
                return;
            case 23:
                um8 um8Var = (um8) obj;
                if (view != null) {
                    um8Var.C1(view, true);
                    um8Var.l3 = false;
                    um8Var.z0(0, view.getTop() - ((um8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), gl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                bq8 bq8Var = (bq8) obj;
                boolean z10 = bq8Var.E;
                if (i == bq8Var.x) {
                    hd hdVar2 = ij.L(bq8Var.getParentActivity(), sc6.M0(2131747632, null), sc6.M0(2131747633, null), sc6.M0(2131751555, null), new uh6(bq8Var, (byte) 16), null).a;
                    hdVar2.show();
                    hdVar2.h();
                    return;
                } else if (i == bq8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new jg3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        dk3 dk3Var2 = new dk3(bundle2);
                        eVar2.a = dk3Var2;
                        dk3Var2.E2 = new gg3(eVar2);
                        dk3Var2.onFragmentCreate();
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("onlyUsers", true);
                        bundle3.putBoolean("destroyAfterSelect", true);
                        bundle3.putBoolean("returnAsResult", true);
                        bundle3.putBoolean("disableSections", true);
                        bundle3.putBoolean("needFinishFragment", false);
                        bundle3.putBoolean("resetDelegate", false);
                        bundle3.putBoolean("allowSelf", false);
                        ContactsActivity contactsActivity = new ContactsActivity(bundle3);
                        eVar2.b = contactsActivity;
                        contactsActivity.V = new gg3(eVar2);
                        contactsActivity.onFragmentCreate();
                        bq8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle l = ks2.l("isNeverShare", true);
                    if (z10) {
                        l.putInt("chatAddType", 2);
                    }
                    pd5 pd5Var = new pd5(l);
                    pd5Var.x = new zp8(bq8Var);
                    bq8Var.presentFragment(pd5Var);
                    return;
                } else if (i >= bq8Var.r && i < bq8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", bq8Var.getMessagesController().x0.keyAt(i - bq8Var.r));
                        bq8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).y2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).e0(i, view);
                return;
            case 28:
                w19 w19Var = (w19) obj;
                if ((view instanceof e19) && (document = ((e19) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        z19 z19Var = w19Var.a;
                        if (z19Var.d != null) {
                            if (!z19Var.getUserConfig().p() && ((x19Var = z19Var.h) == null || !x19Var.I.contains(Long.valueOf(j5)))) {
                                n29 n29Var = z19Var.d;
                                n29Var.getClass();
                                n29Var.d1(0, sc6.M0(2131746194, null), sc6.M0(2131746192, null));
                                n29Var.i0();
                                return;
                            }
                            n29 n29Var2 = z19Var.d;
                            n29Var2.getClass();
                            String str6 = "c:" + j5;
                            HashMap hashMap = n29Var2.K;
                            if (!hashMap.containsKey(str6)) {
                                vl l2 = vl.l(n29Var2.b, 2, document);
                                l2.b(n29Var2);
                                hashMap.put(str6, l2);
                            }
                            if (!str6.startsWith("c:")) {
                                str6 = str6.replace("️", "");
                            }
                            ArrayList arrayList10 = n29Var2.J;
                            int indexOf2 = arrayList10.indexOf(str6);
                            if (indexOf2 >= 0) {
                                arrayList10.remove(indexOf2);
                            } else {
                                if (arrayList10.size() >= 6) {
                                    arrayList10.remove(0);
                                }
                                arrayList10.add(str6);
                            }
                            n29Var2.c();
                            n29Var2.i0();
                            x19 x19Var2 = z19Var.h;
                            if (x19Var2 != null) {
                                ArrayList a = x19Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    me4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                for (int i27 = 0; i27 < a.size(); i27++) {
                                    if (i27 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i27));
                                }
                                ce7.s1(x19Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                x19Var2.K = true;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                w59 w59Var = (w59) obj;
                ArrayList arrayList11 = w59Var.n;
                int d = w59Var.f.d(i);
                if (d == 0) {
                    v59 v59Var = w59Var.F;
                    if (v59Var != null) {
                        v59Var.h(y57.B1(((TLRPC.MessagePeerReaction) arrayList11.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList11.get(i));
                        return;
                    }
                    return;
                } else if (d == 1 && (t59Var = w59Var.H) != null) {
                    t59Var.c(w59Var.J);
                    return;
                } else {
                    return;
                }
        }
    }
}
