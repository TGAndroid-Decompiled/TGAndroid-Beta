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
public final class xk1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        wde wdeVar;
        wn1 wn1Var;
        xqd xqdVar;
        int[] iArr;
        ns5 ns5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat O0;
        mz1 mz1Var;
        byte b = this.a;
        vh7 vh7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((fl1) obj2).l0((String) obj);
                return;
            case 1:
                jm1 jm1Var = (jm1) obj2;
                opc opcVar = (opc) obj;
                jm1Var.t0 = opcVar;
                if (opcVar != null) {
                    jm1Var.u0 = opcVar.level;
                }
                cee ceeVar = jm1Var.a1;
                if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                    wdeVar.O(true);
                    return;
                }
                return;
            case 2:
                ((jm1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 3:
                mm1 mm1Var = (mm1) obj2;
                lm1 lm1Var = (lm1) obj;
                wf2 wf2Var = mm1Var.a;
                lm1 lm1Var2 = mm1Var.E;
                if (lm1Var == lm1Var2) {
                    lm1Var2.n.c(false);
                    lm1 lm1Var3 = mm1Var.E;
                    if (lm1Var3.g) {
                        if (wf2Var.getDelegate() != null) {
                            wf2Var.getDelegate().k2();
                        }
                    } else {
                        TLObject tLObject = lm1Var3.o;
                        wf2 wf2Var2 = mm1Var.a;
                        if (wf2Var2.getDelegate() != null) {
                            wf2Var2.getDelegate().F1(wf2Var2, tLObject, true);
                        }
                    }
                }
                mm1Var.E = null;
                mm1Var.F = null;
                mm1Var.A = false;
                mm1Var.z = false;
                mm1Var.x.c(false);
                VelocityTracker velocityTracker = mm1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    mm1Var.C = null;
                    return;
                }
                return;
            case 4:
                zn1 zn1Var = (zn1) obj2;
                if (zn1Var.g0 == ((vh7) obj) && (wn1Var = zn1Var.o0) != null) {
                    wn1Var.w0(zn1Var);
                    return;
                }
                return;
            case 5:
                rx1 rx1Var = (rx1) obj2;
                xqd[] xqdVarArr = (xqd[]) obj;
                if (!rx1Var.sc && (xqdVar = xqdVarArr[0]) != null) {
                    xqdVarArr[0] = null;
                    if (rx1Var.C0 == xqdVar) {
                        rx1Var.C0 = null;
                    }
                    an.F2(xqdVar);
                    return;
                }
                return;
            case 6:
                rx1 rx1Var2 = (rx1) obj2;
                wf2 wf2Var3 = (wf2) obj;
                wf2Var3.getLocationInWindow(new int[2]);
                rx1Var2.S1.setTranslationY(wf2Var3.getTimeY() + ((iArr[1] - ns5Var.getTop()) - an.M(120.0f)));
                rx1Var2.S1.q(0.0f, ((((-an.M(16.0f)) + iArr[0]) + wf2Var3.X9) + wf2Var3.V9) - (wf2Var3.Y9 / 2.0f));
                rx1Var2.S1.y();
                return;
            case 7:
                ((rx1) obj2).B9((o3c) obj);
                return;
            case 8:
                ((yw0) obj2).a((TLRPC.User) obj);
                return;
            case 9:
                rx1 rx1Var3 = (rx1) obj2;
                rx1Var3.getClass();
                rx1Var3.presentFragment(ProfileActivity.m3(((TLRPC.User[]) obj)[0].id));
                return;
            case 10:
                ((rx1) obj2).Oa((y66) obj);
                return;
            case 11:
                rx1 rx1Var4 = (rx1) obj2;
                Activity parentActivity = rx1Var4.getParentActivity();
                String str2 = ((o1c) obj).url;
                if (rx1Var4.E8 != 0) {
                    z = false;
                }
                g31.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 12:
                ((rx1) obj2).G9((ebd) obj);
                return;
            case 13:
                rx1 rx1Var5 = (rx1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                rx1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dl.t0(qo6.M0(2131744829, null), rx1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dl.t0(qo6.M0(2131753908, null), rx1Var5);
                    return;
                } else {
                    dl.t0(tL_error.text, rx1Var5);
                    return;
                }
            case 14:
                rx1 rx1Var6 = (rx1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    rx1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((rx1) obj2).G6((fr1) obj);
                return;
            case 16:
                ((rx1) obj2).La((TLRPC.Chat) obj);
                return;
            case 17:
                fv6 fv6Var = (fv6) obj2;
                o oVar = (o) obj;
                if (fv6Var.m() == 1 && fv6Var.n(0) != null && ((ArrayList) fv6Var.n(0)).size() == 1) {
                    vh7Var = (vh7) ((ArrayList) fv6Var.n(0)).get(0);
                }
                if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < vh7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = vh7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            an.h3(new xk1(oVar, vh7Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                an.h3(new tq1(oVar, (byte) 4));
                return;
            case 18:
                ((o) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 19:
                rx1 rx1Var7 = (rx1) obj2;
                View view = (View) obj;
                if (rx1Var7.getParentActivity() != null) {
                    rx1Var7.d1.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                    rx1Var7.d1.l(rx1Var7.P, null);
                    rx1Var7.d1.s(16.0f);
                    rx1Var7.d1.r(true);
                    rx1Var7.d1.v(qo6.M0(2131753057, null));
                    rx1Var7.d1.p(0.0f, 96.0f);
                    rx1Var7.d1.setTranslationY(an.M(10.0f) + ((view.getTop() - rx1Var7.jb) - rx1Var7.q1.getHeight()));
                    rx1Var7.q1.addView(rx1Var7.d1, tzg.e(-1, 100, 87));
                    ns5 ns5Var2 = rx1Var7.d1;
                    ns5Var2.u0 = new b10(rx1Var7, (byte) 2);
                    ns5Var2.y();
                    ps5.x.b();
                    return;
                }
                return;
            case 20:
                ((rx1) obj2).q1.removeView((wu1) obj);
                return;
            case 21:
                vh7 vh7Var2 = (vh7) obj;
                rx1 rx1Var8 = ((ts1) obj2).s;
                SparseArray[] sparseArrayArr = rx1Var8.L6;
                vh7 vh7Var3 = (vh7) sparseArrayArr[0].get(vh7Var2.i1());
                if (vh7Var3 != null && vh7Var3 != vh7Var2) {
                    vh7 vh7Var4 = (vh7) sparseArrayArr[0].get(vh7Var2.i1());
                    vh7Var4.k.reactions = vh7Var2.k.reactions;
                    vh7Var2 = vh7Var4;
                }
                rx1Var8.rd(vh7Var2, true);
                fm9.f();
                return;
            case 22:
                zn1 zn1Var2 = (zn1) obj;
                rx1 rx1Var9 = ((tv1) ((qv1) obj2).f).a.U;
                int i2 = rx1.Yd;
                rx1Var9.sb();
                zn1Var2.getMessageObject().r = false;
                zn1Var2.invalidate();
                return;
            case 23:
                ns5 ns5Var3 = (ns5) obj;
                rx1 rx1Var10 = ((bx1) obj2).a;
                rx1Var10.q1.removeView(ns5Var3);
                if (ns5Var3 == rx1Var10.T1) {
                    rx1Var10.T1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                rx1 rx1Var11 = ((vw1) obj2).U2.a;
                if (l.longValue() < 0 && (O0 = rx1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) != null) {
                    str = O0.title;
                } else {
                    str = "";
                }
                x51 b0 = x51.b0(rx1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = qo6.M0(2131745744, null);
                } else {
                    a0 = qo6.a0(null, null, 2131745745, str);
                }
                w50.w(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((fy1) obj).run();
                y6h.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (mz1Var = chatActivityEnterView2.i1) != null && mz1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                dl.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new mgf((yy1) obj, (byte) 17), chatActivityEnterView3.N4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                y66 y66Var = (y66) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == y66Var) {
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
