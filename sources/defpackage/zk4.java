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
public final class zk4 implements rf9 {
    public final byte a;
    public final Object b;

    public zk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        qi7 qi7Var;
        boolean z;
        om3 om3Var;
        qi7 qi7Var2;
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
        ou8 ou8Var;
        TLRPC.Document document;
        t89 t89Var;
        byte b = this.a;
        int i8 = 3;
        String str2 = "";
        boolean z4 = true;
        int i9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                al4 al4Var = (al4) obj;
                ow2 ow2Var = al4Var.p1;
                ArrayList arrayList2 = ((al4) al4Var.j1.e).q1;
                if (i < arrayList2.size()) {
                    qi7Var = (qi7) arrayList2.get(i);
                } else {
                    qi7Var = null;
                }
                if (view instanceof py0) {
                    z = ((py0) view).e;
                } else {
                    z = false;
                }
                om3 om3Var2 = (om3) ((ui2) ow2Var.b).b;
                ArrayList arrayList3 = om3Var2.K2;
                ArrayList y0 = al4.y0(om3Var2, qi7Var, arrayList3, true, false);
                if (!z) {
                    if (qi7Var != null) {
                        i2 = qi7Var.h.size();
                    } else {
                        i2 = 0;
                    }
                    int size = y0.size() + i2;
                    if ((size > om3Var2.getMessagesController().n4.k1.f() && !om3Var2.getUserConfig().p()) || size > om3Var2.getMessagesController().n4.l1.f()) {
                        Context context = om3Var2.fragmentView.getContext();
                        i3 = ((e) om3Var2).currentAccount;
                        om3Var2.showDialog(new bb6(4, i3, null, context, om3Var2));
                        al4Var.dismiss();
                        return;
                    }
                }
                if (qi7Var != null) {
                    LongSparseIntArray longSparseIntArray = qi7Var.j;
                    if (z) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            qi7Var.i.add((Long) arrayList3.get(i10));
                            qi7Var.h.remove(arrayList3.get(i10));
                        }
                        qi7 qi7Var3 = qi7Var;
                        mj4.A0(qi7Var3, qi7Var.g, qi7Var.b, qi7Var.c, qi7Var.n, qi7Var.m, qi7Var.h, qi7Var.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        if (arrayList3.size() == 1) {
                            j2 = ((Long) arrayList3.get(0)).longValue();
                        } else {
                            j2 = 0;
                        }
                        UndoView w3 = om3Var2.w3();
                        if (w3 != null) {
                            w3.k(j2, 21, Integer.valueOf(arrayList3.size()), qi7Var3, null, null);
                        }
                        om3Var = om3Var2;
                    } else {
                        if (!y0.isEmpty()) {
                            for (int i11 = 0; i11 < y0.size(); i11++) {
                                qi7Var.i.remove(y0.get(i11));
                            }
                            qi7Var.h.addAll(y0);
                            qi7Var2 = qi7Var;
                            mj4.A0(qi7Var2, qi7Var.g, qi7Var.b, qi7Var.c, qi7Var.n, qi7Var.m, qi7Var.h, qi7Var.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        } else {
                            qi7Var2 = qi7Var;
                        }
                        om3Var = om3Var2;
                        if (y0.size() == 1) {
                            j = ((Long) y0.get(0)).longValue();
                        } else {
                            j = 0;
                        }
                        UndoView w32 = om3Var.w3();
                        if (w32 != null) {
                            w32.k(j, 20, Integer.valueOf(y0.size()), qi7Var2, null, null);
                        }
                    }
                } else {
                    om3Var = om3Var2;
                    om3Var.presentFragment(new mj4(null, y0));
                }
                om3Var.A3(true);
                al4Var.dismiss();
                return;
            case 1:
                ip4 ip4Var = (ip4) obj;
                Runnable runnable = ((ap4) ip4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    ip4Var.c(false);
                    return;
                }
                return;
            case 2:
                mr4 mr4Var = (mr4) obj;
                ArrayList arrayList4 = mr4Var.X1;
                ArrayList arrayList5 = mr4Var.Z1;
                if ((view instanceof jj5) && (i4 = (i - 1) - mr4Var.i2) >= 0 && i4 < arrayList4.size()) {
                    long n = si3.n((TLRPC.Peer) arrayList4.get(i4));
                    if (arrayList5.contains(Long.valueOf(n))) {
                        if (mr4Var.Y1.contains(Long.valueOf(n))) {
                            int i12 = -mr4Var.t2;
                            mr4Var.t2 = i12;
                            bm.D3(i12, view, null);
                            gy0.APP_ERROR.a();
                            ArrayList arrayList6 = new ArrayList();
                            int i13 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                            e eVar = mr4Var.n1;
                            if (i13 >= 0) {
                                arrayList6.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                                str = "beep boop.";
                            } else {
                                TLRPC.Chat M02 = eVar.getMessagesController().M0(Long.valueOf(-n));
                                if (bf2.V(M02)) {
                                    M0 = hi6.M0(2131750630, null);
                                } else {
                                    M0 = hi6.M0(2131750631, null);
                                }
                                arrayList6.add(M02);
                                str = M0;
                            }
                            if (mr4Var.u2 != n || System.currentTimeMillis() - mr4Var.v2 > 1500) {
                                mr4Var.u2 = n;
                                mr4Var.v2 = System.currentTimeMillis();
                                e41 g = new m41(mr4Var.b2, null).g(str, arrayList6);
                                g.j = 1500;
                                g.j();
                                return;
                            }
                            return;
                        }
                        arrayList5.remove(Long.valueOf(n));
                        ((jj5) view).c(false, true);
                    } else {
                        arrayList5.add(Long.valueOf(n));
                        ((jj5) view).c(true, true);
                    }
                    mr4Var.X0(true);
                    mr4Var.Y0();
                    mr4Var.T0(false);
                    return;
                }
                return;
            case 3:
                y05 y05Var = (y05) obj;
                ArrayList arrayList7 = y05Var.j1;
                HashSet hashSet = y05Var.k1;
                if (!y05Var.K1 && !(view instanceof t05)) {
                    if (i == 0) {
                        if (y05Var.n1 == Integer.MAX_VALUE) {
                            boolean y02 = y05Var.y0();
                            int size2 = arrayList7.size();
                            while (i9 < size2) {
                                Object obj2 = arrayList7.get(i9);
                                i9++;
                                Long valueOf = Long.valueOf(((u05) obj2).a);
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
                        u05 u05Var = (u05) arrayList7.get(i - 1);
                        if (!hashSet.remove(Long.valueOf(u05Var.a))) {
                            if (hashSet.size() >= y05Var.n1) {
                                bm.D3(-3.0f, view, null);
                                try {
                                    view.performHapticFeedback(3);
                                } catch (Throwable unused) {
                                }
                                String str3 = y05Var.o1;
                                if (str3 != null && (kdVar = y05Var.E1) != null) {
                                    new m41(kdVar, y05Var.H0).Q(2131623982, 36, str3).j();
                                    return;
                                }
                                return;
                            }
                            hashSet.add(Long.valueOf(u05Var.a));
                        }
                    }
                    y05Var.C0();
                    return;
                }
                return;
            case 4:
                lj5 lj5Var = (lj5) obj;
                if (lj5Var.getParentActivity() != null) {
                    if (i != lj5Var.n && i != 0) {
                        if (i == lj5Var.s) {
                            if (lj5Var.f != null) {
                                try {
                                    Intent intent = new Intent("android.intent.action.SEND");
                                    intent.setType("text/plain");
                                    intent.putExtra("android.intent.extra.TEXT", lj5Var.f.link);
                                    lj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, hi6.M0(2131748831, null)), 500);
                                    return;
                                } catch (Exception e) {
                                    bg4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        } else if (i == lj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj5Var.getParentActivity());
                            alertDialog$Builder.a.U = hi6.M0(2131745665, null);
                            alertDialog$Builder.a.S = hi6.M0(2131745662, null);
                            alertDialog$Builder.j(hi6.M0(2131745663, null), new z55(lj5Var, (byte) 9));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            lj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        } else {
                            return;
                        }
                    } else if (lj5Var.f != null) {
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lj5Var.f.link));
                            m41.j(lj5Var).j();
                            return;
                        } catch (Exception e2) {
                            bg4.g(e2, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ((wj5) obj).g0(i, view);
                return;
            case 6:
                bk5 bk5Var = (bk5) obj;
                if (i == bk5Var.Y1) {
                    bk5Var.W1.a.V0(true);
                    bk5Var.dismiss();
                    return;
                } else if (view instanceof eq6) {
                    eq6 eq6Var = (eq6) view;
                    if (!bk5Var.V1.contains(Long.valueOf(eq6Var.getUserId()))) {
                        bk5Var.W1.a.Z0(eq6Var.getUserId(), true);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 7:
                ((sy5) obj).f0(i, view);
                return;
            case 8:
                yk8 yk8Var = (yk8) obj;
                j48 j48Var = (j48) j48.a().get(i);
                yk8Var.V0.setTypeface(j48Var.a);
                qf8 e3 = qf8.e(yk8Var.q1);
                String str4 = j48Var.a;
                e3.j = str4;
                e3.a.edit().putString("typeface", str4).apply();
                g74 g74Var = yk8Var.t0;
                if (g74Var instanceof wvb) {
                    ((wvb) g74Var).setTypeface(j48Var);
                }
                yk8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                bb6 bb6Var = (bb6) obj;
                HashSet hashSet2 = bb6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    bb6Var.q1();
                    return;
                } else if (view instanceof jj5) {
                    if (bb6Var.P1 || ((i5 = bb6Var.Y1) != 11 && i5 != 34)) {
                        jj5 jj5Var = (jj5) view;
                        Object object = jj5Var.getObject();
                        if (jj5Var.P) {
                            if (object instanceof TLRPC.User) {
                                long j3 = ((TLRPC.User) object).id;
                                int i14 = -bb6Var.L2;
                                bb6Var.L2 = i14;
                                bm.D3(i14, jj5Var, null);
                                gy0.APP_ERROR.a();
                                if (j3 >= 0) {
                                    str2 = rlc.l(lj7.s1(bb6Var.a).X1(Long.valueOf(j3)));
                                }
                                boolean N3 = lj7.s1(bb6Var.a).N3();
                                ViewGroup viewGroup = bb6Var.b;
                                if (N3) {
                                    K = new m41((FrameLayout) viewGroup, bb6Var.H0).Q(2131624214, 36, bm.V2(hi6.a0(null, null, 2131743318, str2)));
                                } else {
                                    K = new m41((FrameLayout) viewGroup, bb6Var.H0).K(2131624214, bm.V2(hi6.a0(null, null, 2131743318, str2)), hi6.M0(2131743317, null), new la6(bb6Var, (byte) 0));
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
                        jj5Var.c(hashSet2.contains(object), true);
                        bb6Var.q1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 11:
            case 12:
                ((y67) obj).h(view);
                return;
            case 13:
                ((bd7) obj).onBackPressed();
                return;
            case 14:
                ld7 ld7Var = (ld7) obj;
                int i15 = ld7Var.J;
                if (i >= i15 && i < ld7Var.K) {
                    ab7 ab7Var = (ab7) ld7Var.y.get(i - i15);
                    if (ab7Var.y4()) {
                        if (!ld7Var.e0(ab7Var)) {
                            ld7Var.getOrCreateStoryViewer().J(ld7Var.getParentActivity(), ab7Var.l, jgb.a(ld7Var.f));
                            return;
                        }
                        return;
                    }
                    long B0 = ab7.B0(ab7Var.k);
                    Bundle bundle = new Bundle();
                    if (si3.D(B0)) {
                        bundle.putLong("user_id", B0);
                    } else {
                        bundle.putLong("chat_id", -B0);
                    }
                    bundle.putInt("message_id", ab7Var.f1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (ld7Var.getMessagesController().C(bundle, ld7Var, null, null)) {
                        ld7Var.presentFragment(new gw1(bundle));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                s38 s38Var = (s38) obj;
                s38Var.k3.accept(Integer.valueOf(s38Var.j3.b(i)));
                qf8 qf8Var = s38Var.j3;
                qf8Var.c.put(Integer.valueOf(qf8Var.f), Integer.valueOf(qf8Var.b(i)));
                qf8Var.e = true;
                return;
            case 16:
                ykb ykbVar = (ykb) obj;
                j48 j48Var2 = (j48) j48.a().get(i);
                ykbVar.M0.setTypeface(j48Var2.a);
                qf8 e4 = qf8.e(ykbVar.g1);
                String str5 = j48Var2.a;
                e4.j = str5;
                e4.a.edit().putString("typeface", str5).apply();
                g74 g74Var2 = ykbVar.k0;
                if (g74Var2 instanceof wvb) {
                    ((wvb) g74Var2).setTypeface(j48Var2);
                }
                ykbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                wc8 wc8Var = (wc8) obj;
                wc8Var.a(i, true);
                ic8 ic8Var = wc8Var.h;
                if (ic8Var != null) {
                    ic8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                zh8 zh8Var = (zh8) obj;
                ArrayList arrayList8 = zh8Var.n;
                ArrayList arrayList9 = zh8Var.f;
                iu6 iu6Var = zh8Var.K;
                if (iu6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    arrayList = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str6 = (String) arrayList8.get(i);
                            yh8 yh8Var = zh8Var.u0;
                            if (yh8Var != null) {
                                yh8Var.n(str6);
                                return;
                            }
                            zh8Var.Q.getSearchField().setText(str6);
                            zh8Var.Q.getSearchField().setSelection(str6.length());
                            zh8Var.h0(zh8Var.Q.getSearchField());
                            return;
                        } else if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zh8Var.getParentActivity());
                            alertDialog$Builder2.a.S = hi6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = hi6.M0(2131752020, null);
                            alertDialog$Builder2.j(hi6.M0(2131752058, null), new sh8(zh8Var, (byte) 0));
                            alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            zh8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    hx4 hx4Var = iu6Var.f;
                    if (hx4Var != null) {
                        arrayList = new by4(Collections.EMPTY_LIST, hx4Var.e, iu6Var.g);
                    } else {
                        arrayList = new ArrayList(iu6Var.e);
                    }
                }
                if (i >= 0 && i < arrayList.size()) {
                    t7 t7Var = zh8Var.Q;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    if (zh8Var.Z) {
                        zh8Var.g0(view, arrayList.get(i));
                        return;
                    }
                    byte b2 = zh8Var.U;
                    if (b2 != 1 && b2 != 3) {
                        if (b2 != 2) {
                            i8 = 10;
                            if (b2 != 10) {
                                if (zh8Var.V == null) {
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
                    PhotoViewer.r0().T1(null, zh8Var, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    int i16 = zh8Var.I;
                    boolean z5 = zh8Var.J;
                    r0.h = i16;
                    r0.n = z5;
                    PhotoViewer.r0().o1(arrayList, i, i6, zh8Var.m0, zh8Var.y0, zh8Var.V);
                    return;
                }
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i7 = photoViewer.O4) >= 0 && i7 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof lu6) {
                        ((lu6) obj3).s = photoViewer.l0();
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
                qq8 qq8Var = (qq8) obj;
                boolean[] zArr = qq8Var.x;
                if (i == qq8Var.p0) {
                    qq8Var.i0();
                    return;
                } else if (view instanceof avb) {
                    avb avbVar = (avb) view;
                    boolean z6 = qq8Var.M;
                    bpb bpbVar = qq8Var.R;
                    if (bpbVar != null) {
                        bpbVar.f();
                    }
                    if (qq8Var.J) {
                        int i17 = -qq8Var.P;
                        qq8Var.P = i17;
                        bm.D3(i17, avbVar, null);
                        gy0.APP_ERROR.a();
                        return;
                    }
                    if (i == qq8Var.s0) {
                        z2 = !qq8Var.H;
                        qq8Var.H = z2;
                    } else {
                        int i18 = qq8Var.v0;
                        if (i == i18) {
                            z2 = !qq8Var.I;
                            qq8Var.I = z2;
                        } else {
                            if (i == qq8Var.w0) {
                                z3 = !qq8Var.K;
                                qq8Var.K = z3;
                                qq8Var.w0();
                                int i19 = qq8Var.v0;
                                if (i19 >= 0 && i18 < 0) {
                                    qq8Var.b.i(i19);
                                } else if (i18 >= 0 && i19 < 0) {
                                    qq8Var.b.s(i18);
                                }
                            } else if (i == qq8Var.t0) {
                                boolean z7 = qq8Var.L;
                                z3 = !z7;
                                qq8Var.L = z3;
                                if (!z7 && qq8Var.M) {
                                    int i20 = qq8Var.k0;
                                    qq8Var.M = false;
                                    qq8Var.w0();
                                    eh9 M = qq8Var.c.M(qq8Var.u0);
                                    if (M != null) {
                                        ((avb) M.a).setChecked(false);
                                    } else {
                                        qq8Var.b.g(qq8Var.u0);
                                    }
                                    qq8Var.b.q(i20, 2);
                                }
                            } else if (qq8Var.O == 0) {
                                z2 = !qq8Var.M;
                                qq8Var.M = z2;
                                int i21 = qq8Var.k0;
                                qq8Var.w0();
                                boolean z8 = qq8Var.M;
                                oq8 oq8Var = qq8Var.b;
                                if (z8) {
                                    oq8Var.p(qq8Var.k0, 2);
                                } else {
                                    oq8Var.q(i21, 2);
                                }
                                if (qq8Var.M && qq8Var.L) {
                                    qq8Var.L = false;
                                    eh9 M2 = qq8Var.c.M(qq8Var.t0);
                                    if (M2 != null) {
                                        ((avb) M2.a).setChecked(false);
                                    } else {
                                        qq8Var.b.g(qq8Var.t0);
                                    }
                                }
                                if (qq8Var.M) {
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
                    if (qq8Var.N && !qq8Var.M) {
                        qq8Var.c.getChildCount();
                        qq8Var.h.a();
                    }
                    for (int i23 = qq8Var.o0; i23 < qq8Var.o0 + qq8Var.E; i23++) {
                        eh9 M3 = qq8Var.c.M(i23);
                        if (M3 != null) {
                            View view2 = M3.a;
                            if (view2 instanceof tq8) {
                                tq8 tq8Var = (tq8) view2;
                                tq8Var.n(qq8Var.M, true);
                                tq8Var.r.a(zArr[i23 - qq8Var.o0], z6);
                                if (tq8Var.getTop() > bm.M(40.0f) && i == qq8Var.u0 && !qq8Var.N) {
                                    qq8Var.h.c(tq8Var.getCheckBox());
                                    qq8Var.N = true;
                                }
                            }
                        }
                    }
                    avbVar.setChecked(z2);
                    qq8Var.l0();
                    return;
                } else {
                    return;
                }
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                mu8 mu8Var = (mu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = mu8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                ju8 ju8Var = mu8Var.e;
                if (view.isEnabled() && (view instanceof av8)) {
                    av8 av8Var = (av8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(av8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    av8Var.c(true, true);
                    for (int i24 = 0; i24 < ju8Var.getChildCount(); i24++) {
                        View childAt = ju8Var.getChildAt(i24);
                        if (childAt instanceof av8) {
                            av8 av8Var2 = (av8) childAt;
                            if (av8Var2.getTier() != av8Var.getTier()) {
                                av8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < ju8Var.getHiddenChildCount(); i25++) {
                        View Y = ju8Var.Y(i25);
                        if (Y instanceof av8) {
                            av8 av8Var3 = (av8) Y;
                            if (av8Var3.getTier() != av8Var.getTier()) {
                                av8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i26 = 0; i26 < ju8Var.getCachedChildCount(); i26++) {
                        View R = ju8Var.R(i26);
                        if (R instanceof av8) {
                            av8 av8Var4 = (av8) R;
                            if (av8Var4.getTier() != av8Var.getTier()) {
                                av8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i27 = 0; i27 < ju8Var.getAttachedScrapChildCount(); i27++) {
                        View Q = ju8Var.Q(i27);
                        if (Q instanceof av8) {
                            av8 av8Var5 = (av8) Q;
                            if (av8Var5.getTier() != av8Var.getTier()) {
                                av8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((ou8Var = premiumPreviewFragment.f) == null || ou8Var.a.months >= ((ou8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z4 = false;
                    }
                    bm.U3(frameLayout, z4);
                    return;
                }
                return;
            case 24:
                lt8 lt8Var = (lt8) obj;
                if (view != null) {
                    lt8Var.G1(view, true);
                    lt8Var.m3 = false;
                    lt8Var.B0(0, view.getTop() - ((lt8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                qw8 qw8Var = (qw8) obj;
                boolean z10 = qw8Var.E;
                if (i == qw8Var.x) {
                    de deVar2 = dk.L(qw8Var.getParentActivity(), hi6.M0(2131747555, null), hi6.M0(2131747556, null), hi6.M0(2131751557, null), new kn6(qw8Var, (byte) 16), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                } else if (i == qw8Var.f) {
                    if (z10) {
                        ?? eVar2 = new e(null);
                        eVar2.d = new Paint();
                        eVar2.f = new wi3[2];
                        eVar2.x = true;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("onlySelect", true);
                        bundle2.putBoolean("checkCanWrite", false);
                        bundle2.putBoolean("resetDelegate", false);
                        bundle2.putInt("dialogsType", 9);
                        om3 om3Var3 = new om3(bundle2);
                        eVar2.a = om3Var3;
                        om3Var3.E2 = new ti3(eVar2);
                        om3Var3.onFragmentCreate();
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
                        contactsActivity.V = new ti3(eVar2);
                        contactsActivity.onFragmentCreate();
                        qw8Var.presentFragment((e) eVar2);
                        return;
                    }
                    Bundle j4 = zu2.j("isNeverShare", true);
                    if (z10) {
                        j4.putInt("chatAddType", 2);
                    }
                    bj5 bj5Var = new bj5(j4);
                    bj5Var.x = new nw8(qw8Var);
                    qw8Var.presentFragment(bj5Var);
                    return;
                } else if (i >= qw8Var.r && i < qw8Var.s) {
                    if (z10) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("user_id", qw8Var.getMessagesController().z0.keyAt(i - qw8Var.r));
                        qw8Var.presentFragment(new ProfileActivity(bundle4, null));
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
                s89 s89Var = (s89) obj;
                if ((view instanceof a89) && (document = ((a89) view).e) != null) {
                    long j5 = document.id;
                    if (j5 != 0) {
                        v89 v89Var = s89Var.a;
                        if (v89Var.d != null) {
                            if (!v89Var.getUserConfig().p() && ((t89Var = v89Var.h) == null || !t89Var.I.contains(Long.valueOf(j5)))) {
                                j99 j99Var = v89Var.d;
                                j99Var.getClass();
                                j99Var.d1(0, hi6.M0(2131746117, null), hi6.M0(2131746115, null));
                                j99Var.i0();
                                return;
                            }
                            j99 j99Var2 = v89Var.d;
                            j99Var2.getClass();
                            String str7 = "c:" + j5;
                            HashMap hashMap = j99Var2.K;
                            if (!hashMap.containsKey(str7)) {
                                qm l = qm.l(j99Var2.b, 2, document);
                                l.b(j99Var2);
                                hashMap.put(str7, l);
                            }
                            if (!str7.startsWith("c:")) {
                                str7 = str7.replace("️", "");
                            }
                            ArrayList arrayList11 = j99Var2.J;
                            int indexOf2 = arrayList11.indexOf(str7);
                            if (indexOf2 >= 0) {
                                arrayList11.remove(indexOf2);
                            } else {
                                if (arrayList11.size() >= 6) {
                                    arrayList11.remove(0);
                                }
                                arrayList11.add(str7);
                            }
                            j99Var2.c();
                            j99Var2.i0();
                            t89 t89Var2 = v89Var.h;
                            if (t89Var2 != null) {
                                ArrayList a = t89Var2.a();
                                a.remove(Long.valueOf(j5));
                                a.add(0, Long.valueOf(j5));
                                while (a.size() > 21) {
                                    io4.v(1, a);
                                }
                                StringBuilder sb = new StringBuilder();
                                while (i9 < a.size()) {
                                    if (i9 > 0) {
                                        sb.append(',');
                                    }
                                    sb.append(a.get(i9));
                                    i9++;
                                }
                                lj7.s1(t89Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                                t89Var2.K = true;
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
