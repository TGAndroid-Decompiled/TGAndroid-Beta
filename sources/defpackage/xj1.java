package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class xj1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ksb ksbVar;
        int[] iArr;
        lj5 lj5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        gx1 gx1Var;
        byte b = this.a;
        a87 a87Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ak1 ak1Var = (ak1) obj2;
                zj1 zj1Var = (zj1) obj;
                yc2 yc2Var = ak1Var.a;
                zj1 zj1Var2 = ak1Var.E;
                if (zj1Var == zj1Var2) {
                    zj1Var2.n.c(false);
                    zj1 zj1Var3 = ak1Var.E;
                    if (zj1Var3.g) {
                        if (yc2Var.getDelegate() != null) {
                            yc2Var.getDelegate().o2();
                        }
                    } else {
                        TLObject tLObject = zj1Var3.o;
                        yc2 yc2Var2 = ak1Var.a;
                        if (yc2Var2.getDelegate() != null) {
                            yc2Var2.getDelegate().I1(yc2Var2, tLObject, true);
                        }
                    }
                }
                ak1Var.E = null;
                ak1Var.F = null;
                ak1Var.A = false;
                ak1Var.z = false;
                ak1Var.x.c(false);
                VelocityTracker velocityTracker = ak1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    ak1Var.C = null;
                    return;
                }
                return;
            case 1:
                rl1 rl1Var = (rl1) obj2;
                rl1Var.g1.k(rl1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 2:
                rl1 rl1Var2 = (rl1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = rl1Var2.getMessageObject().e1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(rl1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new tf2(rl1Var2, (e) obj, (byte) 4));
                return;
            case 3:
                p31.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                return;
            case 4:
                ov1 ov1Var = (ov1) obj2;
                ksb[] ksbVarArr = (ksb[]) obj;
                if (!ov1Var.dc && (ksbVar = ksbVarArr[0]) != null) {
                    ksbVarArr[0] = null;
                    if (ov1Var.y0 == ksbVar) {
                        ov1Var.y0 = null;
                    }
                    gl.C2(ksbVar);
                    return;
                }
                return;
            case 5:
                ov1 ov1Var2 = (ov1) obj2;
                yc2 yc2Var3 = (yc2) obj;
                yc2Var3.getLocationInWindow(new int[2]);
                ov1Var2.O1.setTranslationY(yc2Var3.getTimeY() + ((iArr[1] - lj5Var.getTop()) - gl.M(120.0f)));
                ov1Var2.O1.p(0.0f, ((((-gl.M(16.0f)) + iArr[0]) + yc2Var3.P9) + yc2Var3.N9) - (yc2Var3.Q9 / 2.0f));
                ov1Var2.O1.w();
                return;
            case 6:
                ov1 ov1Var3 = (ov1) obj2;
                ov1Var3.getClass();
                ov1Var3.presentFragment(ProfileActivity.P2(((TLRPC.User[]) obj)[0].id));
                return;
            case 7:
                ((ov1) obj2).p9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 8:
                ((tu0) obj2).a((TLRPC.User) obj);
                return;
            case 9:
                ov1 ov1Var4 = (ov1) obj2;
                Activity parentActivity = ov1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (ov1Var4.y8 != 0) {
                    z = false;
                }
                y01.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 10:
                ((ov1) obj2).Ca((ix5) obj);
                return;
            case 11:
                ((ov1) obj2).u9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 12:
                ov1 ov1Var5 = (ov1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ov1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    ij.t0(ve6.M0(2131745022, null), ov1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    ij.t0(ve6.M0(2131753940, null), ov1Var5);
                    return;
                } else {
                    ij.t0(tL_error.text, ov1Var5);
                    return;
                }
            case 13:
                ((ov1) obj2).y6((wo1) obj);
                return;
            case 14:
                ov1 ov1Var6 = (ov1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    ov1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((ov1) obj2).za((TLRPC.Chat) obj);
                return;
            case 16:
                gl6 gl6Var = (gl6) obj2;
                p pVar = (p) obj;
                if (gl6Var.m() == 1 && gl6Var.n(0) != null && ((ArrayList) gl6Var.n(0)).size() == 1) {
                    a87Var = (a87) ((ArrayList) gl6Var.n(0)).get(0);
                }
                if (a87Var != null && (message = a87Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < a87Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = a87Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            gl.d3(new xj1(pVar, a87Var.k.media.webpage, (byte) 17));
                            return;
                        }
                    }
                }
                gl.d3(new no1(pVar, (byte) 3));
                return;
            case 17:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 18:
                ov1 ov1Var7 = (ov1) obj2;
                View view = (View) obj;
                if (ov1Var7.getParentActivity() != null) {
                    ov1Var7.Z0.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                    ov1Var7.Z0.l(ov1Var7.L);
                    ov1Var7.Z0.r(16.0f);
                    ov1Var7.Z0.q(true);
                    ov1Var7.Z0.u(ve6.M0(2131753087, null));
                    ov1Var7.Z0.o(0.0f, 96.0f);
                    ov1Var7.Z0.setTranslationY(gl.M(10.0f) + ((view.getTop() - ov1Var7.Za) - ov1Var7.m1.getHeight()));
                    ov1Var7.m1.addView(ov1Var7.Z0, uxe.e(-1, 100, 87));
                    lj5 lj5Var2 = ov1Var7.Z0;
                    lj5Var2.r0 = new yy(ov1Var7, (byte) 28);
                    lj5Var2.w();
                    nj5.x.b();
                    return;
                }
                return;
            case 19:
                ((ov1) obj2).m1.removeView((us1) obj);
                return;
            case 20:
                a87 a87Var2 = (a87) obj;
                ov1 ov1Var8 = ((mq1) obj2).s;
                SparseArray[] sparseArrayArr = ov1Var8.G6;
                a87 a87Var3 = (a87) sparseArrayArr[0].get(a87Var2.e1());
                if (a87Var3 != null && a87Var3 != a87Var2) {
                    a87 a87Var4 = (a87) sparseArrayArr[0].get(a87Var2.e1());
                    a87Var4.k.reactions = a87Var2.k.reactions;
                    a87Var2 = a87Var4;
                }
                ov1Var8.Wc(a87Var2, true);
                i99.f();
                return;
            case 21:
                rl1 rl1Var3 = (rl1) obj;
                ov1 ov1Var9 = ((st1) ((pt1) obj2).f).a.R;
                int i2 = ov1.Ed;
                ov1Var9.gb();
                rl1Var3.getMessageObject().r = false;
                rl1Var3.invalidate();
                return;
            case 22:
                lj5 lj5Var3 = (lj5) obj;
                ov1 ov1Var10 = ((yu1) obj2).a;
                ov1Var10.m1.removeView(lj5Var3);
                if (lj5Var3 == ov1Var10.P1) {
                    ov1Var10.P1 = null;
                    return;
                }
                return;
            case 23:
                Long l = (Long) obj;
                ov1 ov1Var11 = ((su1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = ov1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                p31 b0 = p31.b0(ov1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = ve6.M0(2131745901, null);
                } else {
                    a0 = ve6.a0(null, null, 2131745902, str);
                }
                m00.v(a0, b0, 2131623990, 36);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.X7;
                ((bw1) obj).run();
                r4f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.X7;
                if (chatActivityEnterView2.Q3 == tL_document && (gx1Var = chatActivityEnterView2.f1) != null && gx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.B1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.X7;
                ij.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new red((qw1) obj), chatActivityEnterView3.K4);
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                ix5 ix5Var = (ix5) obj;
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView4.x7 == ix5Var) {
                    chatActivityEnterView4.x7 = null;
                    return;
                }
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.X7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
            default:
                ((rsc) obj2).setPillAlpha(1.0f);
                gl.C2((FrameLayout) obj);
                return;
        }
    }
}
