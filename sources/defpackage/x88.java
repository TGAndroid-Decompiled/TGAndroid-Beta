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
public final class x88 implements NativeLifecycleLock.NativeCallable, ti7, sk3, xe9, n52, ed, uw9, ecc, ihb, oq5, isc, ni7, r01, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public x88(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        ra8 ra8Var = (ra8) this.b;
        xa8 xa8Var = ra8Var.x;
        xa8Var.getStoriesController().q(xa8Var.r1, str, new lq7(ra8Var, (TL_stories.StoryItem) this.c, (d73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x88.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ql9 ql9Var = (ql9) this.b;
        xk0 xk0Var = (xk0) this.c;
        j22 j22Var = (j22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            ul9 ul9Var = ql9Var.Q.R3;
            if (ul9Var != null) {
                ul9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) xk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            ul9 ul9Var2 = ql9Var.Q.R3;
            if (ul9Var2 != null) {
                ul9Var2.h();
            }
            j22Var.W(true);
            ql9Var.Q.post(new xk9(ql9Var, xk0Var, (byte) 0));
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        cwb cwbVar = (cwb) this.b;
        qf2 qf2Var = (qf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        mq5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = qf2Var.b;
            if (drawable instanceof tk7) {
                tk7 tk7Var = (tk7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                tk7Var.r(i, cwb.f(bitmap));
                tk7Var.s(cwbVar.M);
                cwbVar.invalidate();
            }
        }
    }

    @Override
    public final void c(jsc jscVar) {
        String M0;
        spc spcVar = (spc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        ksc kscVar = (ksc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(spcVar.S0);
            spcVar.R0 = false;
            if (spcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = ve6.M0(2131754726, null);
                } else {
                    M0 = ve6.M0(2131754725, null);
                }
                jscVar.announceForAccessibility(M0);
            }
            kscVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo25call() {
        t31 t31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    t31Var = null;
                } else {
                    try {
                        t31Var = new t31(obj2);
                    } catch (g41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(t31Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new t31(new FailureResponse((Exception) obj2)));
                    return;
                } catch (g41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((w6a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        dqc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        ioa ioaVar = (ioa) this.b;
        ab9 ab9Var = (ab9) this.c;
        int[] iArr = (int[]) this.d;
        ioaVar.c(canvas, rectF, f);
        ioaVar.f(canvas, rectF, f);
        if (ioaVar.h) {
            ioaVar.b(canvas, rectF, f);
        } else {
            ioaVar.e(canvas, rectF, f);
        }
        if (ab9Var != null && ab9Var.b0 && ab9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ab9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((yd2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        ysb ysbVar;
        float f;
        dn2 dn2Var = (dn2) this.b;
        Integer num = (Integer) obj;
        ae4.b("wear-auth: /answer delivered to " + ((String) dn2Var.e));
        ((o51) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) dn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    ysbVar = S.getResourceProvider();
                } else {
                    ysbVar = null;
                }
                yx0 yx0Var = b2d.c;
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    b2d.c = null;
                }
                yx0 h = mm9.h(1, ysbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout i2 = mm9.i(context, 1);
                frameLayout.addView(i2, uxe.e(-1, -1, 119));
                TextView b = u5f.b(context, 20.0f, ctb.j5, true, ysbVar);
                mm9.p(b, 17, null, 2131742497);
                i2.addView(b, uxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vw3 f2 = zw3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    nr7.i(imageView);
                    int M = gl.M(80.0f);
                    int i4 = ctb.Fi;
                    ShapeDrawable K = ctb.K(M, ctb.p1(0.15f, ctb.v0(i4, ysbVar)));
                    wtb K2 = aub.K(0.15f, i4);
                    imageView.setBackground(K);
                    aub.j(imageView, K, K2, null, ysbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, uxe.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, uxe.t(-2, -2, 49, 32, 12, 32, 12));
                o51 i5 = nsb.i(24, ysbVar, context, true);
                i5.setText(ve6.M0(2131742496, null));
                i2.addView(i5, uxe.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = ctb.a7;
                h.p0(i6);
                h.I(i6);
                b2d.c = h;
                h.show();
                i5.setOnClickListener(new zd(i5, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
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
                ov1 ov1Var = (ov1) obj;
                PhotoViewer photoViewer = ((rf8) obj3).b;
                if (arrayList.size() <= 1 && ((ui7) arrayList.get(0)).a != bgc.h(photoViewer.U).e() && charSequence == null) {
                    ui7 ui7Var = (ui7) arrayList.get(0);
                    long j3 = ui7Var.a;
                    Bundle l = et2.l("scrollToTopOnResume", true);
                    if (bh3.B(j3)) {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (bh3.D(j3)) {
                        l.putLong("user_id", j3);
                    } else {
                        l.putLong("chat_id", -j3);
                    }
                    ov1 ov1Var2 = new ov1(l);
                    if (ui7Var.b != 0) {
                        rq4.a(ov1Var2, ui7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(ov1Var2, true, false)) {
                        ov1Var2.ac(arrayList2);
                    } else {
                        yk3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((ui7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            nca.B(photoViewer.U).q0(lca.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        nca.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yk3Var.finishFragment();
                    if (ov1Var != null) {
                        ov1Var.h6();
                        UndoView undoView = ov1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((ui7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                uv8 uv8Var = (uv8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yk3 yk3Var2 = (yk3) obj;
                long j5 = ((ui7) arrayList.get(0)).a;
                ProfileActivity profileActivity = uv8Var.b;
                TLRPC.Chat M0 = fg7.s1(ProfileActivity.s0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new bt0(uv8Var, j5, yk3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ve6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    hdVar.U = gl.T2(ve6.a0("AddMembersAlertNamesText", null, 2131754392, ogc.r(user), str));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ve6.M0(2131754456, null), new xn1(uv8Var, j5, yk3Var, user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                }
                return true;
            default:
                wza wzaVar = (wza) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                yk3 yk3Var3 = (yk3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((ui7) arrayList.get(0)).a;
                Long l2 = (Long) dg2.e(wzaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ij.k0(wzaVar.getContext(), wzaVar.H0, wzaVar.a, tL_starGiftUnique, j2, new p59(wzaVar, j6, tL_starGiftUnique, yk3Var3, (byte) 4));
                    return true;
                }
                dg2.e(wzaVar.a).q(j6, new fub(null, tL_starGiftUnique.slug), null, true);
                yk3Var3.presentFragment(ov1.fa(j6), true);
                return true;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                pn9 pn9Var = (pn9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (pn9Var.a) {
                        case 0:
                            en9 en9Var = pn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            en9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            en9 en9Var2 = pn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            en9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                rfa rfaVar = (rfa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) rfaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new bp7(rfaVar, tL_authorization, (byte) 23));
                ((bea) obj3).d.dismiss();
                return;
            case 13:
                eoa eoaVar = (eoa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((qab) obj2).F(arrayList);
                p31.b0(eoaVar.y1).Q(2131624052, 36, ve6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                eoaVar.E(false);
                return;
            case 16:
                ((yeb) obj3).B0((web) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (ctb.j0(((g0) obj2).d, (atb) obj, true)) {
                    ctb.r1(false, false);
                    btb btbVar = ctb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    ctb.I1(btbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                ryc rycVar = (ryc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (rycVar.getParentLayout() != null && rycVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) rycVar.getParentLayout().getFragmentStack().get(rycVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                q58.a(cVar.a, new rb((byte) 7), null, null, null, new bp0(cVar, new yv9(rycVar, eVar, (byte) 23), (byte) 4), false, true, new l44((ql4) null, (w45) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                x01 g = hdVar.g(i, true, true);
                g.d();
                oyc oycVar = new oyc((ryc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, oycVar, (p55) obj, (byte) 18));
                return;
            default:
                nzc nzcVar = (nzc) obj3;
                a52 a52Var = (a52) obj2;
                vh2 vh2Var = (vh2) obj;
                nzcVar.getClass();
                if (a52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -nzcVar.p0;
                    nzcVar.p0 = i3;
                    gl.B3(i3, a52Var, null);
                    return;
                }
                String trim3 = a52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                nzcVar.h0 = str;
                nzcVar.i0 = !vh2Var.b();
                boolean isEmpty = TextUtils.isEmpty(nzcVar.h0);
                TextView textView = nzcVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(nzcVar.h0);
                    nzcVar.Q.setVisibility(0);
                }
                nzcVar.D0();
                hdVar.dismiss();
                nzcVar.r0();
                return;
        }
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    public x88(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
