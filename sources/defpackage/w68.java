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
import org.telegram.ui.ActionBar.e;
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
public final class w68 implements NativeLifecycleLock.NativeCallable, lh7, vk3, wc9, s52, fe, uu9, cac, gfb, jp5, fqc, fh7, f11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public w68(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void A(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        e eVar = (e) this.c;
        aoc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        r88 r88Var = (r88) this.b;
        x88 x88Var = r88Var.x;
        x88Var.getStoriesController().q(x88Var.r1, str, new e88(r88Var, (TL_stories.StoryItem) this.c, (f73) this.d, (byte) 2));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w68.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        qj9 qj9Var = (qj9) this.b;
        ml0 ml0Var = (ml0) this.c;
        o22 o22Var = (o22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            uj9 uj9Var = qj9Var.Q.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) ml0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            uj9 uj9Var2 = qj9Var.Q.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            o22Var.a(true);
            qj9Var.Q.post(new wi9(qj9Var, ml0Var, (byte) 0));
        }
    }

    @Override
    public final void c(gqc gqcVar) {
        String M0;
        pnc pncVar = (pnc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        hqc hqcVar = (hqc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            hm.r(pncVar.S0);
            pncVar.R0 = false;
            if (pncVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = nd6.M0(2131754726, null);
                } else {
                    M0 = nd6.M0(2131754725, null);
                }
                gqcVar.announceForAccessibility(M0);
            }
            hqcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo24call() {
        h41 h41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h41Var = null;
                } else {
                    try {
                        h41Var = new h41(obj2);
                    } catch (u41 e) {
                        androidx.car.app.utils.e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (u41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((u4a) this.b).Z0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f) {
        dma dmaVar = (dma) this.b;
        b99 b99Var = (b99) this.c;
        int[] iArr = (int[]) this.d;
        dmaVar.c(canvas, rectF, f);
        dmaVar.f(canvas, rectF, f);
        if (dmaVar.h) {
            dmaVar.b(canvas, rectF, f);
        } else {
            dmaVar.e(canvas, rectF, f);
        }
        if (b99Var != null && b99Var.b0 && b99Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            b99Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((be2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        wqb wqbVar;
        float f;
        hn2 hn2Var = (hn2) this.b;
        Integer num = (Integer) obj;
        fd4.b("wear-auth: /answer delivered to " + ((String) hn2Var.e));
        ((c61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) hn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                e S = LaunchActivity.S();
                if (S != null) {
                    wqbVar = S.getResourceProvider();
                } else {
                    wqbVar = null;
                }
                my0 my0Var = szc.c;
                if (my0Var != null) {
                    my0Var.dismiss();
                    szc.c = null;
                }
                my0 h = mk9.h(1, wqbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.O = frameLayout;
                LinearLayout j = mk9.j(context, 1);
                frameLayout.addView(j, dve.e(-1, -1, 119));
                TextView b = k3f.b(context, 20.0f, brb.j5, true, wqbVar);
                mk9.q(b, 17, null, 2131742546);
                j.addView(b, dve.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qw3 f2 = uw3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    op7.i(imageView);
                    int L = hm.L(80.0f);
                    int i3 = brb.Fi;
                    ShapeDrawable K = brb.K(L, brb.p1(0.15f, brb.v0(i3, wqbVar)));
                    wrb K2 = asb.K(0.15f, i3);
                    imageView.setBackground(K);
                    asb.j(imageView, K, K2, null, wqbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, dve.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, dve.t(-2, -2, 49, 32, 12, 32, 12));
                c61 i4 = yqb.i(24, wqbVar, context, true);
                i4.setText(nd6.M0(2131742545, null));
                j.addView(i4, dve.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = brb.a7;
                h.u0(i5);
                h.L(i5);
                szc.c = h;
                h.show();
                i4.setOnClickListener(new af(i4, i, h, (byte) 22));
            }
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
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
                zv1 zv1Var = (zv1) obj;
                PhotoViewer photoViewer = ((pd8) obj3).b;
                if (arrayList.size() <= 1 && ((mh7) arrayList.get(0)).a != aec.h(photoViewer.U).e() && charSequence == null) {
                    mh7 mh7Var = (mh7) arrayList.get(0);
                    long j3 = mh7Var.a;
                    Bundle l = ht2.l("scrollToTopOnResume", true);
                    if (fh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    zv1 zv1Var2 = new zv1(l);
                    if (mh7Var.b != 0) {
                        up4.a(zv1Var2, mh7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(zv1Var2, true, false)) {
                        zv1Var2.dc(arrayList2);
                    } else {
                        bl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((mh7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            jaa.B(photoViewer.U).q0(haa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        jaa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bl3Var.finishFragment();
                    if (zv1Var != null) {
                        zv1Var.i6();
                        UndoView undoView = zv1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((mh7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                rt8 rt8Var = (rt8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bl3 bl3Var2 = (bl3) obj;
                long j5 = ((mh7) arrayList.get(0)).a;
                ProfileActivity profileActivity = rt8Var.b;
                TLRPC.Chat N0 = ye7.t1(ProfileActivity.t0(profileActivity)).N0(Long.valueOf(-j5));
                if (N0 != null && (N0.creator || ((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(N0, user, new qt0(rt8Var, j5, bl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M0 = nd6.M0(2131754456, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    if (N0 == null) {
                        str = "";
                    } else {
                        str = N0.title;
                    }
                    ieVar.U = hm.S2(nd6.a0("AddMembersAlertNamesText", null, 2131754392, nec.r(user), str));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.j(nd6.M0(2131754456, null), new jo1(rt8Var, j5, bl3Var, user, (byte) 7));
                    profileActivity.showDialog(ieVar);
                }
                return true;
            default:
                sxa sxaVar = (sxa) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bl3 bl3Var3 = (bl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((mh7) arrayList.get(0)).a;
                Long l2 = (Long) gg2.e(sxaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    jk.k0(sxaVar.getContext(), sxaVar.J0, sxaVar.a, tL_starGiftUnique, j2, new o39(sxaVar, j6, tL_starGiftUnique, bl3Var3, (byte) 4));
                    return true;
                }
                gg2.e(sxaVar.a).q(j6, new fsb(null, tL_starGiftUnique.slug), null, true);
                bl3Var3.presentFragment(zv1.ha(j6), true);
                return true;
        }
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        e eVar;
        byte b = this.a;
        String str = null;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                pl9 pl9Var = (pl9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (pl9Var.a) {
                        case 0:
                            el9 el9Var = pl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            el9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            el9 el9Var2 = pl9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            el9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                nda ndaVar = (nda) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((e) ndaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new un7(ndaVar, tL_authorization, (byte) 23));
                ((xba) obj3).d.dismiss();
                return;
            case 13:
                zla zlaVar = (zla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((m8b) obj2).F(arrayList);
                d41.b0(zlaVar.y1).Q(2131624052, 36, nd6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                zlaVar.E(false);
                return;
            case 16:
                ((wcb) obj3).H0((ucb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (brb.j0(((g0) obj2).d, (zqb) obj, true)) {
                    brb.r1(false, false);
                    arb arbVar = brb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    brb.I1(arbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                mwc mwcVar = (mwc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (mwcVar.getParentLayout() != null && mwcVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) mwcVar.getParentLayout().getFragmentStack().get(mwcVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                q38.a(cVar.a, new sb((byte) 7), null, null, null, new qp0(cVar, new xt9(mwcVar, eVar, (byte) 23), (byte) 4), false, true, new h44((qi4) null, (y35) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                l11 g = ieVar.g(i, true, true);
                g.d();
                jwc jwcVar = new jwc((mwc) obj3, g, (byte) 0);
                c.P("disable backup: getting phrase...");
                cVar2.E(false, true, false, new p(cVar2, jwcVar, (s45) obj, (byte) 18));
                return;
            default:
                jxc jxcVar = (jxc) obj3;
                g52 g52Var = (g52) obj2;
                ai2 ai2Var = (ai2) obj;
                jxcVar.getClass();
                if (g52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -jxcVar.p0;
                    jxcVar.p0 = i3;
                    hm.A3(i3, g52Var, null);
                    return;
                }
                String trim3 = g52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                jxcVar.h0 = str;
                jxcVar.i0 = !ai2Var.b();
                boolean isEmpty = TextUtils.isEmpty(jxcVar.h0);
                TextView textView = jxcVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(jxcVar.h0);
                    jxcVar.Q.setVisibility(0);
                }
                jxcVar.E0();
                ieVar.dismiss();
                jxcVar.s0();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        cub cubVar = (cub) this.b;
        tf2 tf2Var = (tf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        hp5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = tf2Var.b;
            if (drawable instanceof lj7) {
                lj7 lj7Var = (lj7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                lj7Var.r(i, cub.f(bitmap));
                lj7Var.s(cubVar.M);
                cubVar.invalidate();
            }
        }
    }

    public w68(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
