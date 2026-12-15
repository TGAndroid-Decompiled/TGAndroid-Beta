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
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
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
public final class xk4 implements of9 {
    public final byte a;
    public final Object b;

    public xk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        ni7 ni7Var;
        boolean z;
        nm3 nm3Var;
        ni7 ni7Var2;
        long j;
        long j2;
        int i2;
        int i3;
        int i4;
        String M0;
        String str;
        kd kdVar;
        e41 K;
        int i5;
        List arrayList;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        lu8 lu8Var;
        TLRPC.Document document;
        q89 q89Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yk4 yk4Var = (yk4) obj;
                ow2 ow2Var = yk4Var.p1;
                ArrayList arrayList2 = ((yk4) yk4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    ni7Var = (ni7) arrayList2.get(i);
                } else {
                    ni7Var = null;
                }
                if (view instanceof py0) {
                    z = ((py0) view).e;
                } else {
                    z = false;
                }
                nm3 nm3Var2 = (nm3) ((ui2) ow2Var.b).b;
                ArrayList arrayList3 = nm3Var2.K2;
                ArrayList y0 = yk4.y0(nm3Var2, ni7Var, arrayList3, true, false);
                if (!z) {
                    if (ni7Var != null) {
                        i2 = ni7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > nm3Var2.getMessagesController().n4.k1.f() && !nm3Var2.getUserConfig().p()) || size > nm3Var2.getMessagesController().n4.l1.f()) {
                        Context context = nm3Var2.fragmentView.getContext();
                        i3 = ((e) nm3Var2).currentAccount;
                        nm3Var2.showDialog(new za6(4, i3, null, context, nm3Var2));
                        yk4Var.dismiss();
                        return;
                    }
                }
                if (ni7Var != null) {
                    LongSparseIntArray longSparseIntArray = ni7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ni7Var.i.add((Long) arrayList3.get(i10));
                            ni7Var.h.remove(arrayList3.get(i10));
                        }
                        ni7 ni7Var3 = ni7Var;
                        kj4.A0(ni7Var3, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, longSparseIntArray, false, false, true, true, false, nm3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView w3 = nm3Var2.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), ni7Var3, null, null);
                        }
                        nm3Var = nm3Var2;
                    } else {
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                ni7Var.i.remove(y0.get(i11));
                            }
                            ni7Var.h.addAll(y0);
                            ni7Var2 = ni7Var;
                            kj4.A0(ni7Var2, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, longSparseIntArray, false, false, true, true, false, nm3Var2, null);
                        } else {
                            ni7Var2 = ni7Var;
                        }
                        nm3Var = nm3Var2;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView w32 = nm3Var.w3();
                        if (w32 != null) {
                            w32.k(j, 20, Integer.valueOf(y0.size()), ni7Var2, null, null);
                        }
                    }
                } else {
                    nm3Var = nm3Var2;
                    nm3Var.presentFragment(new kj4(null, y0));
                }
                nm3Var.A3(true);
                yk4Var.dismiss();
                return;
            case 1:
                gp4 gp4Var = (gp4) obj;
                Runnable runnable = ((yo4) gp4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    gp4Var.c(false);
                    return;
                }
                return;
            case 2:
                kr4 kr4Var = (kr4) obj;
                ArrayList arrayList4 = kr4Var.X1;
                ArrayList arrayList5 = kr4Var.Z1;
                if ((view instanceof hj5) && (i4 = (i - 1) - kr4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = ri3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (kr4Var.Y1.contains(Long.valueOf(n))) {
                            int i12 = -kr4Var.t2;
                            kr4Var.t2 = i12;
                            bm.D3(i12, view, null);
                            gy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = kr4Var.n1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (bf2.V(M02)) {
                                    M0 = fi6.M0(2131750630, null);
                                } else {
                                    M0 = fi6.M0(2131750631, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (kr4Var.u2 != n || System.currentTimeMillis() - kr4Var.v2 > 1500) {
                                kr4Var.u2 = n;
                                kr4Var.v2 = System.currentTimeMillis();
                                e41 g = new m41(kr4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((hj5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((hj5) view).c(true, true);
                    }
                    kr4Var.X0(true);
                    kr4Var.Y0();
                    kr4Var.T0(false);
                    return;
                }
                return;
            case 3:
                w05 w05Var = (w05) obj;
                ArrayList arrayList7 = w05Var.j1;
                HashSet hashSet = w05Var.k1;
                if (!w05Var.K1 && !(view instanceof r05)) {
                    if (i == 0) {
                        if (w05Var.n1 == Integer.MAX_VALUE) {
                            boolean y02 = w05Var.y0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((s05) obj2).a);
                                if (y02) {
                                    hashSet.remove(valueOf);
                                } else {
                                    hashSet.add(valueOf);
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        s05 s05Var = (s05) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(s05Var.a))) {
                            if (hashSet.size() >= w05Var.n1) {
                                bm.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = w05Var.o1;
                                if (str3 != null && (kdVar = w05Var.E1) != null) {
                                    new m41(kdVar, w05Var.H0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(s05Var.a));
                        }
                    }
                    w05Var.C0();
                    return;
                }
                return;
            case 4:
                jj5 jj5Var = (jj5) obj;
                if (jj5Var.getParentActivity() != null) {
                    if (i != jj5Var.n && i != 0) {
                        if (i == jj5Var.s) {
                            if (jj5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", jj5Var.f.link);
                                    jj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, fi6.M0(2131748831, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == jj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jj5Var.getParentActivity());
                            alertDialog$Builder.a.U = fi6.M0(2131745665, null);
                            alertDialog$Builder.a.S = fi6.M0(2131745662, null);
                            alertDialog$Builder.j(fi6.M0(2131745663, null), new x55(jj5Var, (byte) 9));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            jj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (jj5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jj5Var.f.link));
                            m41.j(jj5Var).j();
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((uj5) obj).g0(i, view);
                return;
            case 6:
                zj5 zj5Var = (zj5) obj;
                if (i == zj5Var.Y1) {
                    zj5Var.W1.a.V0(true);
                    zj5Var.dismiss();
                    return;
                } else if (view instanceof cq6) {
                    cq6 cq6Var = (cq6) view;
                    if (!zj5Var.V1.contains(Long.valueOf(cq6Var.getUserId()))) {
                        zj5Var.W1.a.Z0(cq6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((qy5) obj).f0(i, view);
                return;
            case 8:
                vk8 vk8Var = (vk8) obj;
                f48 f48Var = (f48) f48.a().get(i);
                vk8Var.V0.setTypeface(f48Var.a);
                nf8 e3 = nf8.e(vk8Var.q1);
                String str4 = f48Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                e74 e74Var = vk8Var.t0;
                if (e74Var instanceof pvb) {
                    ((pvb) e74Var).setTypeface(f48Var);
                }
                vk8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                za6 za6Var = (za6) obj;
                HashSet hashSet2 = za6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    za6Var.q1();
                    return;
                } else if (view instanceof hj5) {
                    if (za6Var.P1 || ((i5 = za6Var.Y1) != 11 && i5 != 34)) {
                        hj5 hj5Var = (hj5) view;
                        Object object = hj5Var.getObject();
                        if (hj5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -za6Var.L2;
                                za6Var.L2 = i14;
                                bm.D3(i14, hj5Var, null);
                                gy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = klc.l(ij7.s1(za6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = ij7.s1(za6Var.a).N3();
                                ViewGroup viewGroup = za6Var.b;
                                if (N3) {
                                    K = new m41((FrameLayout) viewGroup, za6Var.H0).Q(2131624214, 36, bm.V2(fi6.a0(null, null, 2131743318, str2)));
                                } else {
                                    K = new m41((FrameLayout) viewGroup, za6Var.H0).K(2131624214, bm.V2(fi6.a0(null, null, 2131743318, str2)), fi6.M0(2131743317, null), new ja6(za6Var, (byte) 0));
                                }
                                K.j();
                                return;
                            }
                            return;
                        }
                        if (hashSet2.contains(object)) {
                            hashSet2.remove(object);
                        } else {
                            hashSet2.add(object);
                        }
                        hj5Var.c(hashSet2.contains(object), true);
                        za6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((v67) obj).h(view);
                return;
            case 13:
                ((yc7) obj).onBackPressed();
                return;
            case 14:
                id7 id7Var = (id7) obj;
                int i15 = id7Var.J;
                if (i >= i15 && i < id7Var.K) {
                    xa7 xa7Var = (xa7) id7Var.y.get(i - i15);
                    if (xa7Var.y4()) {
                        if (!id7Var.e0(xa7Var)) {
                            id7Var.getOrCreateStoryViewer().J(id7Var.getParentActivity(), xa7Var.l, ggb.a(id7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = xa7.B0(xa7Var.k);
                    Bundle bundle = new Bundle();
                    if (ri3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", xa7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (id7Var.getMessagesController().C(bundle, id7Var, null, null)) {
                        id7Var.presentFragment(new gw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                o38 o38Var = (o38) obj;
                o38Var.k3.accept(Integer.valueOf(o38Var.j3.b(i)));
                nf8 nf8Var = o38Var.j3;
                nf8Var.c.put(Integer.valueOf(nf8Var.f), Integer.valueOf(nf8Var.b(i)));
                nf8Var.e = true;
                return;
            case 16:
                rkb rkbVar = (rkb) obj;
                f48 f48Var2 = (f48) f48.a().get(i);
                rkbVar.M0.setTypeface(f48Var2.a);
                nf8 e4 = nf8.e(rkbVar.g1);
                String str5 = f48Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                e74 e74Var2 = rkbVar.k0;
                if (e74Var2 instanceof pvb) {
                    ((pvb) e74Var2).setTypeface(f48Var2);
                }
                rkbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                tc8 tc8Var = (tc8) obj;
                tc8Var.a(i, true);
                fc8 fc8Var = tc8Var.h;
                if (fc8Var != null) {
                    fc8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                wh8 wh8Var = (wh8) obj;
                ArrayList arrayList8 = wh8Var.n;
                ArrayList arrayList9 = wh8Var.f;
                gu6 gu6Var = wh8Var.K;
                if (gu6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            vh8 vh8Var = wh8Var.u0;
                            if (vh8Var != null) {
                                vh8Var.n(str6);
                                return;
                            }
                            wh8Var.Q.getSearchField().setText(str6);
                            wh8Var.Q.getSearchField().setSelection(str6.length());
                            wh8Var.h0(wh8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wh8Var.getParentActivity());
                            alertDialog$Builder2.a.S = fi6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = fi6.M0(2131752020, null);
                            alertDialog$Builder2.j(fi6.M0(2131752058, null), new ph8(wh8Var, (byte) 0));
                            alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            wh8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    fx4 fx4Var = gu6Var.f;
                    if (fx4Var != null) {
                        arrayList = new zx4(Collections.EMPTY_LIST, fx4Var.e, gu6Var.g);
                    } else {
                        arrayList = new ArrayList(gu6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = wh8Var.Q;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    if (wh8Var.Z) {
                        wh8Var.g0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = wh8Var.U;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            i8 = 10;
                            if (b2 != 10) {
                                if (wh8Var.V == null) {
                                    i8 = 4;
                                } else {
                                    i6 = 0;
                                }
                            }
                        }
                        i6 = i8;
                    } else {
                        i6 = 1;
                    }
                    PhotoViewer.r0().T1(null, wh8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = wh8Var.I;
                    boolean z5 = wh8Var.J;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().o1(arrayList, i, i6, wh8Var.m0, wh8Var.y0, wh8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof ju6) {
                        ((ju6) obj3).s = photoViewer.l0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = photoViewer.g7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 21:
                nq8 nq8Var = (nq8) obj;
                boolean[] zArr = nq8Var.x;
                if (i == nq8Var.p0) {
                    nq8Var.i0();
                    return;
                } else if (view instanceof tub) {
                    tub tubVar = (tub) view;
                    boolean z6 = nq8Var.M;
                    uob uobVar = nq8Var.R;
                    if (uobVar != null) {
                        uobVar.f();
                    }
                    if (nq8Var.J) {
                        int i17 = -nq8Var.P;
                        nq8Var.P = i17;
                        bm.D3(i17, tubVar, null);
                        gy0.APP_ERROR.a();
                        return;
                    }
                    if (i == nq8Var.s0) {
                        z2 = !nq8Var.H;
                        nq8Var.H = z2;
                    } else {
                        int i18 = nq8Var.v0;
                        if (i == i18) {
                            z2 = !nq8Var.I;
                            nq8Var.I = z2;
                        } else {
                            if (i == nq8Var.w0) {
                                z3 = !nq8Var.K;
                                nq8Var.K = z3;
                                nq8Var.w0();
                                int i19 = nq8Var.v0;
                                if (i19 >= 0 && i18 < 0) {
                                    nq8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    nq8Var.b.s(i18);
                                }
                            } else if (i == nq8Var.t0) {
                                boolean z7 = nq8Var.L;
                                z3 = !z7;
                                nq8Var.L = z3;
                                if (!z7 && nq8Var.M) {
                                    int i20 = nq8Var.k0;
                                    nq8Var.M = false;
                                    nq8Var.w0();
                                    bh9 M = nq8Var.c.M(nq8Var.u0);
                                    if (M != null) {
                                        ((tub) M.a).setChecked(false);
                                    } else {
                                        nq8Var.b.g(nq8Var.u0);
                                    }
                                    nq8Var.b.q(i20, 2);
                                }
                            } else if (nq8Var.O == 0) {
                                z2 = !nq8Var.M;
                                nq8Var.M = z2;
                                int i21 = nq8Var.k0;
                                nq8Var.w0();
                                boolean z8 = nq8Var.M;
                                lq8 lq8Var = nq8Var.b;
                                if (z8) {
                                    lq8Var.p(nq8Var.k0, 2);
                                } else {
                                    lq8Var.q(i21, 2);
                                }
                                if (nq8Var.M && nq8Var.L) {
                                    nq8Var.L = false;
                                    bh9 M2 = nq8Var.c.M(nq8Var.t0);
                                    if (M2 != null) {
                                        ((tub) M2.a).setChecked(false);
                                    } else {
                                        nq8Var.b.g(nq8Var.t0);
                                    }
                                }
                                if (nq8Var.M) {
                                    boolean z9 = false;
                                    for (int i22 = 0; i22 < zArr.length; i22++) {
                                        if (z9) {
                                            zArr[i22] = false;
                                        } else if (zArr[i22]) {
                                            z9 = true;
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                            z2 = z3;
                        }
                    }
                    if (nq8Var.N && !nq8Var.M) {
                        nq8Var.c.getChildCount();
                        nq8Var.h.a();
                    }
                    for (int i23 = nq8Var.o0; i23 < nq8Var.o0 + nq8Var.E; i23++) {
                        bh9 M3 = nq8Var.c.M(i23);
                        if (M3 != null) {
                            View view2 = M3.a;
                            if (view2 instanceof qq8) {
                                qq8 qq8Var = (qq8) view2;
                                qq8Var.n(nq8Var.M, true);
                                qq8Var.r.a(zArr[i23 - nq8Var.o0], z6);
                                if (qq8Var.getTop() > bm.M(40.0f) && i == nq8Var.u0 && !nq8Var.N) {
                                    nq8Var.h.c(qq8Var.getCheckBox());
                                    nq8Var.N = true;
                                }
                            }
                        }
                    }
                    tubVar.setChecked(z2);
                    nq8Var.l0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                ju8 ju8Var = (ju8) obj;
                PremiumPreviewFragment premiumPreviewFragment = ju8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                gu8 gu8Var = ju8Var.e;
                if (view.isEnabled() && (view instanceof xu8)) {
                    xu8 xu8Var = (xu8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(xu8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    xu8Var.c(true, true);
                    for (int i24 = 0; i24 < gu8Var.getChildCount(); i24++) {
                        View childAt = gu8Var.getChildAt(i24);
                        if (childAt instanceof xu8) {
                            xu8 xu8Var2 = (xu8) childAt;
                            if (xu8Var2.getTier() != xu8Var.getTier()) {
                                xu8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < gu8Var.getHiddenChildCount(); i25++) {
                        View Y = gu8Var.Y(i25);
                        if (Y instanceof xu8) {
                            xu8 xu8Var3 = (xu8) Y;
                            if (xu8Var3.getTier() != xu8Var.getTier()) {
                                xu8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < gu8Var.getCachedChildCount(); i26++) {
                        View R = gu8Var.R(i26);
                        if (R instanceof xu8) {
                            xu8 xu8Var4 = (xu8) R;
                            if (xu8Var4.getTier() != xu8Var.getTier()) {
                                xu8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < gu8Var.getAttachedScrapChildCount(); i27++) {
                        View Q = gu8Var.Q(i27);
                        if (Q instanceof xu8) {
                            xu8 xu8Var5 = (xu8) Q;
                            if (xu8Var5.getTier() != xu8Var.getTier()) {
                                xu8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((lu8Var = premiumPreviewFragment.f) == null || lu8Var.a.months >= ((lu8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    bm.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                it8 it8Var = (it8) obj;
                if (view != null) {
                    it8Var.G1(view, true);
                    it8Var.m3 = false;
                    it8Var.B0(0, view.getTop() - ((it8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                nw8 nw8Var = (nw8) obj;
                boolean z10 = nw8Var.E;
                if (i == nw8Var.x) {
                    de deVar2 = dk.L(nw8Var.getParentActivity(), fi6.M0(2131747555, null), fi6.M0(2131747556, null), fi6.M0(2131751557, null), new in6(nw8Var, (byte) 16), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                } else if (i == nw8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new vi3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        nm3 nm3Var3 = new nm3(bundle2);
                        eVar2.a = nm3Var3;
                        nm3Var3.E2 = new si3(eVar2);
                        nm3Var3.onFragmentCreate();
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
                        contactsActivity.V = new si3(eVar2);
                        contactsActivity.onFragmentCreate();
                        nw8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle j4 = zu2.j("isNeverShare", true);
                    if (z10) {
                        j4.putInt("chatAddType", 2);
                    }
                    zi5 zi5Var = new zi5(j4);
                    zi5Var.x = new kw8(nw8Var);
                    nw8Var.presentFragment(zi5Var);
                    return;
                } else if (i >= nw8Var.r && i < nw8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", nw8Var.getMessagesController().z0.keyAt(i - nw8Var.r));
                        nw8Var.presentFragment(new ProfileActivity(bundle4, null));
                        return;
                    }
                    throw null;
                } else {
                    return;
                }
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).K2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).h0(i, view);
                return;
            default:
                p89 p89Var = (p89) obj;
                if ((view instanceof x79) && (document = ((x79) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        s89 s89Var = p89Var.a;
                        if (s89Var.d != null) {
                            if (!s89Var.getUserConfig().p() && ((q89Var = s89Var.h) == null || !q89Var.I.contains(Long.valueOf(j5)))) {
                                g99 g99Var = s89Var.d;
                                g99Var.getClass();
                                g99Var.d1(0, fi6.M0(2131746117, null), fi6.M0(2131746115, null));
                                g99Var.i0();
                                return;
                            }
                            g99 g99Var2 = s89Var.d;
                            g99Var2.getClass();
                            String str7 = "c:" + j5;
                            HashMap hashMap = g99Var2.K;
                            if (!hashMap.containsKey(str7)) {
                                qm l = qm.l(g99Var2.b, 2, document);
                                l.b(g99Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = g99Var2.J;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            g99Var2.c();
                            g99Var2.i0();
                            q89 q89Var2 = s89Var.h;
                            if (q89Var2 != null) {
                                ArrayList a = q89Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    go4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                ij7.s1(q89Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                q89Var2.K = true;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
