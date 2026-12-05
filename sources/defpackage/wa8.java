package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
public final class wa8 implements NativeLifecycleLock.NativeCallable, yj7, ll3, tg9, a62, nd, sy9, qec, pjb, qr5, uuc, rj7, e11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wa8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        rc8 rc8Var = (rc8) this.b;
        wc8 wc8Var = rc8Var.x;
        wc8Var.getStoriesController().q(wc8Var.v1, str, new xr7(rc8Var, (TL_stories.StoryItem) this.c, (w73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nn9 nn9Var = (nn9) this.b;
        kl0 kl0Var = (kl0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            rn9 rn9Var = nn9Var.Q.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) kl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            rn9 rn9Var2 = nn9Var.Q.R3;
            if (rn9Var2 != null) {
                rn9Var2.h();
            }
            w22Var.W(true);
            nn9Var.Q.post(new um9(nn9Var, kl0Var, (byte) 0));
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        nyb nybVar = (nyb) this.b;
        dg2 dg2Var = (dg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        or5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = dg2Var.b;
            if (drawable instanceof yl7) {
                yl7 yl7Var = (yl7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                yl7Var.u(i, nyb.f(bitmap));
                yl7Var.v(nybVar.M);
                nybVar.invalidate();
            }
        }
    }

    @Override
    public final void c(vuc vucVar) {
        String M0;
        esc escVar = (esc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        wuc wucVar = (wuc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            pl.r(escVar.S0);
            escVar.R0 = false;
            if (escVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = ag6.M0(2131754726, null);
                } else {
                    M0 = ag6.M0(2131754725, null);
                }
                vucVar.announceForAccessibility(M0);
            }
            wucVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo25call() {
        g41 g41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    g41Var = null;
                } else {
                    try {
                        g41Var = new g41(obj2);
                    } catch (t41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(g41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new g41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (t41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, float f) {
        fqa fqaVar = (fqa) this.b;
        ad9 ad9Var = (ad9) this.c;
        int[] iArr = (int[]) this.d;
        fqaVar.c(canvas, rectF, f);
        fqaVar.f(canvas, rectF, f);
        if (fqaVar.h) {
            fqaVar.b(canvas, rectF, f);
        } else {
            fqaVar.e(canvas, rectF, f);
        }
        if (ad9Var != null && ad9Var.b0 && ad9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ad9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void g(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        psc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u8a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        org.telegram.ui.ActionBar.e eVar;
        byte b = this.a;
        String str = null;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                lp9 lp9Var = (lp9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (lp9Var.a) {
                        case 0:
                            ap9 ap9Var = lp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            ap9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            ap9 ap9Var2 = lp9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            ap9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                oha ohaVar = (oha) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ohaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new cq7(ohaVar, tL_authorization, (byte) 23));
                ((yfa) obj3).d.dismiss();
                return;
            case 13:
                bqa bqaVar = (bqa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zcb) obj2).F(arrayList);
                c41.b0(bqaVar.y1).Q(2131624052, 36, ag6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                bqaVar.F(false);
                return;
            case 16:
                ((fhb) obj3).B0((dhb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (lvb.j0(((g0) obj2).d, (jvb) obj, true)) {
                    lvb.r1(false, false);
                    kvb kvbVar = lvb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    lvb.I1(kvbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                c1d c1dVar = (c1d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (c1dVar.getParentLayout() != null && c1dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) c1dVar.getParentLayout().getFragmentStack().get(c1dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                r78.a(cVar.a, new sb((byte) 7), null, null, null, new op0(cVar, new xx9(c1dVar, eVar, (byte) 23), (byte) 4), false, true, new g54((qk4) null, (z55) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                k11 g = qdVar.g(i, true, true);
                g.d();
                z0d z0dVar = new z0d((c1d) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, z0dVar, (s65) obj, (byte) 18));
                return;
            default:
                x1d x1dVar = (x1d) obj3;
                n52 n52Var = (n52) obj2;
                ii2 ii2Var = (ii2) obj;
                x1dVar.getClass();
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -x1dVar.p0;
                    x1dVar.p0 = i3;
                    pl.C3(i3, n52Var, null);
                    return;
                }
                String trim3 = n52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                x1dVar.h0 = str;
                x1dVar.i0 = !ii2Var.b();
                boolean isEmpty = TextUtils.isEmpty(x1dVar.h0);
                TextView textView = x1dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(x1dVar.h0);
                    x1dVar.Q.setVisibility(0);
                }
                x1dVar.E0();
                qdVar.dismiss();
                x1dVar.s0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((le2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        hvb hvbVar;
        float f;
        rn2 rn2Var = (rn2) this.b;
        Integer num = (Integer) obj;
        ef4.b("wear-auth: /answer delivered to " + ((String) rn2Var.e));
        ((b61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) rn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    hvbVar = S.getResourceProvider();
                } else {
                    hvbVar = null;
                }
                ly0 ly0Var = q4d.c;
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    q4d.c = null;
                }
                ly0 h = io9.h(1, hvbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout i2 = io9.i(context, 1);
                frameLayout.addView(i2, j0f.e(-1, -1, 119));
                TextView b = n8f.b(context, 20.0f, lvb.j5, true, hvbVar);
                io9.p(b, 17, null, 2131742446);
                i2.addView(b, j0f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qx3 f2 = ux3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    rt7.i(imageView);
                    int M = pl.M(80.0f);
                    int i4 = lvb.Fi;
                    ShapeDrawable K = lvb.K(M, lvb.p1(0.15f, lvb.v0(i4, hvbVar)));
                    fwb K2 = jwb.K(0.15f, i4);
                    imageView.setBackground(K);
                    jwb.j(imageView, K, K2, null, hvbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, j0f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, j0f.t(-2, -2, 49, 32, 12, 32, 12));
                b61 i5 = wub.i(24, hvbVar, context, true);
                i5.setText(ag6.M0(2131742445, null));
                i2.addView(i5, j0f.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = lvb.a7;
                h.p0(i6);
                h.H(i6);
                q4d.c = h;
                h.show();
                i5.setOnClickListener(new ie(i5, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        long j;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                bw1 bw1Var = (bw1) obj;
                PhotoViewer photoViewer = ((ph8) obj3).b;
                if (arrayList.size() <= 1 && ((zj7) arrayList.get(0)).a != nic.h(photoViewer.U).e() && charSequence == null) {
                    zj7 zj7Var = (zj7) arrayList.get(0);
                    long j3 = zj7Var.a;
                    Bundle l = zt2.l("scrollToTopOnResume", true);
                    if (uh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (uh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    bw1 bw1Var2 = new bw1(l);
                    if (zj7Var.b != 0) {
                        tr4.a(bw1Var2, zj7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(bw1Var2, true, false)) {
                        bw1Var2.cc(arrayList2);
                    } else {
                        rl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((zj7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            kea.B(photoViewer.U).q0(iea.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        kea.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                    if (bw1Var != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((zj7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                sx8 sx8Var = (sx8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                rl3 rl3Var2 = (rl3) obj;
                long j5 = ((zj7) arrayList.get(0)).a;
                ProfileActivity profileActivity = sx8Var.b;
                TLRPC.Chat M0 = kh7.s1(ProfileActivity.t0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new ot0(sx8Var, j5, rl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ag6.M0(2131754456, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    qdVar.U = pl.U2(ag6.a0("AddMembersAlertNamesText", null, 2131754392, bjc.r(user), str));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ag6.M0(2131754456, null), new zo1(sx8Var, j5, rl3Var, user, (byte) 8));
                    profileActivity.showDialog(qdVar);
                }
                return true;
            default:
                d2b d2bVar = (d2b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                rl3 rl3Var3 = (rl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((zj7) arrayList.get(0)).a;
                Long l2 = (Long) qg2.e(d2bVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    rj.k0(d2bVar.getContext(), d2bVar.H0, d2bVar.a, tL_starGiftUnique, j2, new s79(d2bVar, j6, tL_starGiftUnique, rl3Var3, (byte) 4));
                    return true;
                }
                qg2.e(d2bVar.a).q(j6, new owb(null, tL_starGiftUnique.slug), null, true);
                rl3Var3.presentFragment(bw1.ga(j6), true);
                return true;
        }
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public wa8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
