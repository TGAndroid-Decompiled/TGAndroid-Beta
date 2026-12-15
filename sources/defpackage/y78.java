package defpackage;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class y78 implements xmc, NativeLifecycleLock.NativePointerCallable, zb6, ci8, eh8, OnSuccessListener, vd, hm0, qb4, n8, wz7, tmc, eq6, r56, sb9, uf9 {
    public final byte a;
    public final Object b;

    public y78(sh3 sh3Var, fi9 fi9Var) {
        this.a = (byte) 28;
        this.b = sh3Var;
    }

    @Override
    public final void b() {
        ((er8) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        qc9 qc9Var;
        rc9 rc9Var = (rc9) this.b;
        ArrayList arrayList = rc9Var.n;
        if (rc9Var.f.d(i) == 0 && (qc9Var = rc9Var.G) != null) {
            qc9Var.j(bb7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(fq6 fq6Var, boolean z) {
        qw8 qw8Var = (qw8) this.b;
        if (z) {
            qw8Var.d.a0((Long) fq6Var.getTag(), fq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((nf8) this.b).y0(true);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((jw8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    ip2 ip2Var = new ip2(2131232253, 0);
                    ip2Var.r = bm.M(2.0f);
                    ip2Var.s = bm.M(1.0f);
                    spannableString.setSpan(ip2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ii6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ii6.H(',', "Stars", num2.intValue());
        }
        return ii6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        sh8 sh8Var = (sh8) ((t82) this.b).e;
        if (i == sh8Var.b) {
            sh8Var.H = i2;
        } else if (i == sh8Var.r) {
            sh8Var.Q = i2;
        } else if (i == sh8Var.d) {
            sh8Var.J = i2;
        } else if (i == sh8Var.c) {
            sh8Var.I = i2;
        } else if (i == sh8Var.f) {
            sh8Var.K = i2;
        } else if (i == sh8Var.e) {
            sh8Var.L = i2;
        } else if (i == sh8Var.w) {
            sh8Var.S = i2;
        } else if (i == sh8Var.s) {
            sh8Var.R = i2;
        } else if (i == sh8Var.x) {
            sh8Var.T = i2;
        } else if (i == sh8Var.y) {
            sh8Var.V = i2;
        } else if (i == sh8Var.h) {
            sh8Var.M = i2;
        } else if (i == sh8Var.n) {
            sh8Var.N = i2;
        }
        sj4 sj4Var = sh8Var.m0;
        if (sj4Var != null) {
            sj4Var.b(true, false, false);
        }
        sh8Var.d();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).e0((iic) obj, (View) obj2);
                return;
            case 13:
                hs8 hs8Var = (hs8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((iic) obj).H;
                if (obj4 instanceof bb7) {
                    bb7 bb7Var = (bb7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (bb7.B0(bb7Var.k) > 0L ? 1 : (bb7.B0(bb7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = bb7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", bb7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -bb7.B0(message));
                    }
                    bundle.putInt("message_id", bb7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = hs8Var.a;
                    om3.C3(gw1Var, bb7Var);
                    eVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 27:
                eg9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((eg9) obj3).o2);
                return;
            default:
                ok9 ok9Var = (ok9) obj3;
                iic iicVar = (iic) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                pk9 pk9Var = ok9Var.w;
                if (iicVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ok9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(iicVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = pk9.r1;
                            pk9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ok9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(iicVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = pk9.r1;
                            pk9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ok9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = pk9.r1;
                            pk9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = iicVar.m;
                    int i5 = pk9.r1;
                    pk9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Exception exc) {
        RectF rectF = ProfileActivity.s7;
        cg4.e("mlkit: failed to detect language in selection", exc);
        ((pu) this.b).run();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((rm8) obj).j(canvas, i);
                return;
            default:
                la9 la9Var = (la9) obj;
                canvas.save();
                RectF rectF = la9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                la9Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    bm.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 9:
                ((rq8) obj).finishFragment();
                return;
            case 10:
                ((lq8) obj).a.S.p();
                return;
            case 12:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((yx8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((e78) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    hoa.i((goa) obj2);
                }
                if (hoa.x1 == null) {
                    proxyListActivity.d = false;
                }
                sv7.e().n(proxyListActivity, 283);
                sv7.e().k(283, new Object[0]);
                sv7.e().b(proxyListActivity, 283);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (hoa.x1 == null) {
                        t82Var.h(ProxyListActivity.b0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                aa9 aa9Var = (aa9) ((pw8) obj).b;
                ea9 f = ea9.f(aa9.d0(aa9Var));
                ArrayList arrayList2 = aa9Var.b;
                int i4 = f.a;
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i5)).intValue()) == null) {
                        arrayList2.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        da9 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = mj7.s1(i4).Y1(glc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                am7.a0(i4).p2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = mj7.s1(i4).Y1(glc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                am7.a0(i4).p2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    am7 a0 = am7.a0(i4);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    sv7.f(i4).k(124, new Object[0]);
                }
                aa9Var.f0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        mi8 mi8Var = (mi8) this.b;
        gob gobVar = (gob) obj;
        mi8Var.E0 = true;
        mi8Var.D0 = false;
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                vw5 I0 = bm.I0(pddVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                eg9 eg9Var = premiumPreviewFragment.a;
                vw5 vw5Var = premiumPreviewFragment.p0;
                bm.y3(eg9Var, vw5Var.a, 0, vw5Var.c, 0);
                nu8 nu8Var = premiumPreviewFragment.V;
                vw5 vw5Var2 = premiumPreviewFragment.p0;
                nu8Var.setPadding(vw5Var2.a, 0, vw5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    vw5 vw5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, vw5Var3.c, vw5Var3.d);
                }
                return pdd.b;
            default:
                y49 y49Var = (y49) obj;
                y49Var.I = pddVar.a.f(647);
                y49Var.h.requestLayout();
                return pdd.b;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        sp8 sp8Var = (sp8) this.b;
        wva wvaVar = sp8Var.f;
        wt4.d(wvaVar, sp8Var.I.e);
        int i2 = eyb.u6;
        gw1 gw1Var = sp8Var.d;
        wvaVar.setTextColor(hp2.f(sp8Var.J.e, eyb.u0(i2, gw1Var.getResourceProvider()), eyb.u0(eyb.j7, gw1Var.getResourceProvider())));
    }

    public y78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
