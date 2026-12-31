package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class xi1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xi1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        boolean z;
        kgf kgfVar;
        tl1 tl1Var;
        jue jueVar;
        int[] iArr;
        wj5 wj5Var;
        fac facVar;
        mfc mfcVar;
        tcd tcdVar;
        String str;
        String a0;
        iqb O0;
        rw1 rw1Var;
        byte b = this.a;
        z77 z77Var = null;
        boolean z2 = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ej1 ej1Var = (ej1) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = ej1Var.j0;
                ej1Var.h0 = false;
                if (tLObject != null && ej1Var.getParentActivity() != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ej1Var.P.removeView((View) arrayList.get(i));
                    }
                    arrayList.clear();
                    wld wldVar = (wld) tLObject;
                    for (int i2 = 0; i2 < wldVar.chats.size(); i2++) {
                        nb nbVar = new nb(ej1Var.getParentActivity(), new yi1(ej1Var, (byte) 0), false, 0);
                        iqb iqbVar = wldVar.chats.get(i2);
                        if (i2 == wldVar.chats.size() - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nbVar.a(z, iqbVar);
                        arrayList.add(nbVar);
                        ej1Var.P.addView(nbVar, g2i.o(-1, 72));
                    }
                    ej1Var.t0();
                    return;
                }
                return;
            case 1:
                gk1 gk1Var = (gk1) obj2;
                osd osdVar = (osd) obj;
                gk1Var.t0 = osdVar;
                if (osdVar != null) {
                    gk1Var.u0 = osdVar.level;
                }
                pgf pgfVar = gk1Var.a1;
                if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                    kgfVar.O(true);
                    return;
                }
                return;
            case 2:
                ((gk1) obj2).E((rrd) obj);
                return;
            case 3:
                jk1 jk1Var = (jk1) obj2;
                ik1 ik1Var = (ik1) obj;
                hc2 hc2Var = jk1Var.a;
                ik1 ik1Var2 = jk1Var.E;
                if (ik1Var == ik1Var2) {
                    ik1Var2.n.c(false);
                    ik1 ik1Var3 = jk1Var.E;
                    if (ik1Var3.g) {
                        if (hc2Var.getDelegate() != null) {
                            hc2Var.getDelegate().i2();
                        }
                    } else {
                        TLObject tLObject2 = ik1Var3.o;
                        hc2 hc2Var2 = jk1Var.a;
                        if (hc2Var2.getDelegate() != null) {
                            hc2Var2.getDelegate().I1(hc2Var2, tLObject2, true);
                        }
                    }
                }
                jk1Var.E = null;
                jk1Var.F = null;
                jk1Var.A = false;
                jk1Var.z = false;
                jk1Var.x.c(false);
                VelocityTracker velocityTracker = jk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    jk1Var.C = null;
                    return;
                }
                return;
            case 4:
                wl1 wl1Var = (wl1) obj2;
                if (wl1Var.g0 == ((z77) obj) && (tl1Var = wl1Var.o0) != null) {
                    tl1Var.z0(wl1Var);
                    return;
                }
                return;
            case 5:
                wu1 wu1Var = (wu1) obj2;
                jue[] jueVarArr = (jue[]) obj;
                if (!wu1Var.sc && (jueVar = jueVarArr[0]) != null) {
                    jueVarArr[0] = null;
                    if (wu1Var.C0 == jueVar) {
                        wu1Var.C0 = null;
                    }
                    pm.F2(jueVar);
                    return;
                }
                return;
            case 6:
                wu1 wu1Var2 = (wu1) obj2;
                hc2 hc2Var3 = (hc2) obj;
                hc2Var3.getLocationInWindow(new int[2]);
                wu1Var2.S1.setTranslationY(hc2Var3.getTimeY() + ((iArr[1] - wj5Var.getTop()) - pm.M(120.0f)));
                wu1Var2.S1.q(0.0f, ((((-pm.M(16.0f)) + iArr[0]) + hc2Var3.ka) + hc2Var3.ia) - (hc2Var3.la / 2.0f));
                wu1Var2.S1.y();
                return;
            case 7:
                wu1 wu1Var3 = (wu1) obj2;
                wu1Var3.getClass();
                wu1Var3.presentFragment(ProfileActivity.m3(((s8d[]) obj)[0].id));
                return;
            case 8:
                ((wu1) obj2).B9((izb) obj);
                return;
            case 9:
                ((nv0) obj2).a((s8d) obj);
                return;
            case 10:
                wu1 wu1Var4 = (wu1) obj2;
                Activity parentActivity = wu1Var4.getParentActivity();
                String str2 = ((clb) obj).url;
                if (wu1Var4.E8 != 0) {
                    z2 = false;
                }
                j4h.r(parentActivity, Uri.parse(str2), z2, false);
                return;
            case 11:
                ((wu1) obj2).G9((afe) obj);
                return;
            case 12:
                wu1 wu1Var5 = (wu1) obj2;
                jxb jxbVar = (jxb) obj;
                wu1Var5.getClass();
                if (jxbVar.text.startsWith("SLOWMODE_WAIT_")) {
                    sk.t0(rf6.M0(2131744794, null), wu1Var5);
                    return;
                } else if (jxbVar.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    sk.t0(rf6.M0(2131753908, null), wu1Var5);
                    return;
                } else {
                    sk.t0(jxbVar.text, wu1Var5);
                    return;
                }
            case 13:
                ((wu1) obj2).Oa((wx5) obj);
                return;
            case 14:
                ((wu1) obj2).G6((yo1) obj);
                return;
            case 15:
                wu1 wu1Var6 = (wu1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    wu1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 16:
                ((wu1) obj2).La((iqb) obj);
                return;
            case 17:
                bm6 bm6Var = (bm6) obj2;
                p pVar = (p) obj;
                if (bm6Var.m() == 1 && bm6Var.n(0) != null && ((ArrayList) bm6Var.n(0)).size() == 1) {
                    z77Var = (z77) ((ArrayList) bm6Var.n(0)).get(0);
                }
                if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null && (tcdVar = mfcVar.webpage) != null && tcdVar.attributes != null) {
                    for (int i3 = 0; i3 < z77Var.k.media.webpage.attributes.size(); i3++) {
                        ucd ucdVar = z77Var.k.media.webpage.attributes.get(i3);
                        if ((ucdVar instanceof zcd) && ((zcd) ucdVar).storyItem != null) {
                            pm.h3(new xi1(pVar, z77Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                pm.h3(new ro1(pVar, (byte) 4));
                return;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (tcd) obj);
                return;
            case 19:
                wu1 wu1Var7 = (wu1) obj2;
                View view = (View) obj;
                if (wu1Var7.getParentActivity() != null) {
                    wu1Var7.d1.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                    wu1Var7.d1.l(wu1Var7.P, null);
                    wu1Var7.d1.s(16.0f);
                    wu1Var7.d1.r(true);
                    wu1Var7.d1.v(rf6.M0(2131753057, null));
                    wu1Var7.d1.p(0.0f, 96.0f);
                    wu1Var7.d1.setTranslationY(pm.M(10.0f) + ((view.getTop() - wu1Var7.jb) - wu1Var7.q1.getHeight()));
                    wu1Var7.q1.addView(wu1Var7.d1, g2i.e(-1, 100, 87));
                    wj5 wj5Var2 = wu1Var7.d1;
                    wj5Var2.u0 = new i00(wu1Var7, (byte) 2);
                    wj5Var2.y();
                    yj5.x.b();
                    return;
                }
                return;
            case 20:
                ((wu1) obj2).q1.removeView((ms1) obj);
                return;
            case 21:
                z77 z77Var2 = (z77) obj;
                wu1 wu1Var8 = ((qq1) obj2).s;
                SparseArray[] sparseArrayArr = wu1Var8.L6;
                z77 z77Var3 = (z77) sparseArrayArr[0].get(z77Var2.j1());
                if (z77Var3 != null && z77Var3 != z77Var2) {
                    z77 z77Var4 = (z77) sparseArrayArr[0].get(z77Var2.j1());
                    z77Var4.k.reactions = z77Var2.k.reactions;
                    z77Var2 = z77Var4;
                }
                wu1Var8.td(z77Var2, true);
                l99.f();
                return;
            case 22:
                wl1 wl1Var2 = (wl1) obj;
                wu1 wu1Var9 = ((ht1) ((eu1) obj2).f).a.U;
                int i4 = wu1.Yd;
                wu1Var9.sb();
                wl1Var2.getMessageObject().r = false;
                wl1Var2.invalidate();
                return;
            case 23:
                wj5 wj5Var3 = (wj5) obj;
                wu1 wu1Var10 = ((iu1) obj2).a;
                wu1Var10.q1.removeView(wj5Var3);
                if (wj5Var3 == wu1Var10.T1) {
                    wu1Var10.T1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                wu1 wu1Var11 = ((iu1) ((fu1) obj2).V2).a;
                if (l.longValue() < 0 && (O0 = wu1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) != null) {
                    str = O0.title;
                } else {
                    str = "";
                }
                j41 b0 = j41.b0(wu1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = rf6.M0(2131745711, null);
                } else {
                    a0 = rf6.a0(null, null, 2131745712, str);
                }
                c50.w(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((jv1) obj).run();
                i9i.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (rw1Var = chatActivityEnterView2.i1) != null && rw1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.I1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                sk.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new jt2((cw1) obj, (byte) 19), chatActivityEnterView3.N4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                wx5 wx5Var = (wx5) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == wx5Var) {
                    chatActivityEnterView4.Q8 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                return;
        }
    }
}
