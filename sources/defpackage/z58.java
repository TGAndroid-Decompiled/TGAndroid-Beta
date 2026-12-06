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
public final class z58 implements kkc, NativeLifecycleLock.NativePointerCallable, v96, bg8, df8, OnSuccessListener, td, bm0, wa4, n8, by7, gkc, bo6, p36, r99, sd9 {
    public final byte a;
    public final Object b;

    public z58(ch3 ch3Var, eg9 eg9Var) {
        this.a = (byte) 28;
        this.b = ch3Var;
    }

    @Override
    public final void b() {
        ((fp8) this.b).e();
    }

    @Override
    public final boolean c(co6 co6Var, boolean z) {
        ru8 ru8Var = (ru8) this.b;
        if (z) {
            ru8Var.d.Z((Long) co6Var.getTag(), co6Var);
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(int i, View view) {
        oa9 oa9Var;
        pa9 pa9Var = (pa9) this.b;
        ArrayList arrayList = pa9Var.n;
        if (pa9Var.f.d(i) == 0 && (oa9Var = pa9Var.G) != null) {
            oa9Var.h(k97.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((ld8) this.b).y0(true);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((ku8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    ro2 ro2Var = new ro2(2131232251, 0);
                    ro2Var.r = ul.M(2.0f);
                    ro2Var.s = ul.M(1.0f);
                    spannableString.setSpan(ro2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) fg6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return fg6.H(',', "Stars", num2.intValue());
        }
        return fg6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        rf8 rf8Var = (rf8) ((v30) this.b).e;
        if (i == rf8Var.b) {
            rf8Var.H = i2;
        } else if (i == rf8Var.r) {
            rf8Var.Q = i2;
        } else if (i == rf8Var.d) {
            rf8Var.J = i2;
        } else if (i == rf8Var.c) {
            rf8Var.I = i2;
        } else if (i == rf8Var.f) {
            rf8Var.K = i2;
        } else if (i == rf8Var.e) {
            rf8Var.L = i2;
        } else if (i == rf8Var.w) {
            rf8Var.S = i2;
        } else if (i == rf8Var.s) {
            rf8Var.R = i2;
        } else if (i == rf8Var.x) {
            rf8Var.T = i2;
        } else if (i == rf8Var.y) {
            rf8Var.V = i2;
        } else if (i == rf8Var.h) {
            rf8Var.M = i2;
        } else if (i == rf8Var.n) {
            rf8Var.N = i2;
        }
        zi4 zi4Var = rf8Var.m0;
        if (zi4Var != null) {
            zi4Var.b(true, false, false);
        }
        rf8Var.d();
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).d0((yfc) obj, (View) obj2);
                return;
            case 13:
                iq8 iq8Var = (iq8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((yfc) obj).H;
                if (obj4 instanceof k97) {
                    k97 k97Var = (k97) obj4;
                    Bundle bundle = new Bundle();
                    int i = (k97.B0(k97Var.k) > 0L ? 1 : (k97.B0(k97Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = k97Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", k97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -k97.B0(message));
                    }
                    bundle.putInt("message_id", k97Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = iq8Var.a;
                    xl3.B3(gw1Var, k97Var);
                    eVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 27:
                ce9.T0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((ce9) obj3).o2);
                return;
            default:
                ni9 ni9Var = (ni9) obj3;
                yfc yfcVar = (yfc) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                oi9 oi9Var = ni9Var.w;
                if (yfcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ni9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(yfcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = oi9.r1;
                            oi9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ni9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(yfcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = oi9.r1;
                            oi9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ni9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = oi9.r1;
                            oi9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = yfcVar.m;
                    int i5 = oi9.r1;
                    oi9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((qk8) obj).j(canvas, i);
                return;
            default:
                k89 k89Var = (k89) obj;
                canvas.save();
                RectF rectF = k89Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + ul.M(30.0f));
                k89Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void n(Exception exc) {
        RectF rectF = ProfileActivity.s7;
        if4.e("mlkit: failed to detect language in selection", exc);
        ((ju) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        lg8 lg8Var = (lg8) this.b;
        tlb tlbVar = (tlb) obj;
        lg8Var.E0 = true;
        lg8Var.D0 = false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        rn8 rn8Var = (rn8) this.b;
        tta ttaVar = rn8Var.f;
        ct4.d(ttaVar, rn8Var.I.e);
        int i2 = svb.A6;
        gw1 gw1Var = rn8Var.d;
        ttaVar.setTextColor(qo2.f(rn8Var.J.e, svb.w0(i2, gw1Var.getResourceProvider()), svb.w0(svb.p7, gw1Var.getResourceProvider())));
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((r41) obj).c;
                try {
                    ul.t2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.B(false, false);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 9:
                ((qo8) obj).finishFragment();
                return;
            case 10:
                ((ko8) obj).a.S.p();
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
                    if4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((yv8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((d58) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    fma.i((ema) obj2);
                }
                if (fma.w1 == null) {
                    proxyListActivity.d = false;
                }
                yt7.e().n(proxyListActivity, 283);
                yt7.e().k(283, new Object[0]);
                yt7.e().b(proxyListActivity, 283);
                proxyListActivity.h0(true);
                v30 v30Var = proxyListActivity.a;
                if (v30Var != null) {
                    if (fma.w1 == null) {
                        v30Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                z79 z79Var = (z79) ((qu8) obj).b;
                d89 f = d89.f(z79.c0(z79Var));
                ArrayList arrayList2 = z79Var.b;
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
                        c89 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new sg2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = qh7.s1(i4).Y1(uic.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                gk7.a0(i4).m2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = qh7.s1(i4).Y1(uic.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                gk7.a0(i4).m2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    gk7 a0 = gk7.a0(i4);
                    a0.a.b(new u51(a0, arrayList2, (byte) 24));
                    yt7.f(i4).k(124, new Object[0]);
                }
                z79Var.e0();
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                uu5 I0 = ul.I0(zadVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, ul.M(48.0f) + premiumPreviewFragment.p0.d);
                ce9 ce9Var = premiumPreviewFragment.a;
                uu5 uu5Var = premiumPreviewFragment.p0;
                ul.x3(ce9Var, uu5Var.a, 0, uu5Var.c, 0);
                os8 os8Var = premiumPreviewFragment.V;
                uu5 uu5Var2 = premiumPreviewFragment.p0;
                os8Var.setPadding(uu5Var2.a, 0, uu5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = ul.M(14.0f);
                    uu5 uu5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, uu5Var3.c, uu5Var3.d);
                }
                return zad.b;
            default:
                s29 s29Var = (s29) obj;
                s29Var.I = zadVar.a.f(647);
                s29Var.h.requestLayout();
                return zad.b;
        }
    }

    public z58(Object obj, byte b) {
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
    public final void J(float f, int i) {
    }
}
