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
public final class y88 implements NativeLifecycleLock.NativeCallable, ti7, sk3, ye9, n52, ed, vw9, gcc, jhb, nq5, ksc, mi7, r01, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public y88(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        sa8 sa8Var = (sa8) this.b;
        ya8 ya8Var = sa8Var.x;
        ya8Var.getStoriesController().q(ya8Var.r1, str, new mq7(sa8Var, (TL_stories.StoryItem) this.c, (d73) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y88.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        rl9 rl9Var = (rl9) this.b;
        xk0 xk0Var = (xk0) this.c;
        j22 j22Var = (j22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            vl9 vl9Var = rl9Var.Q.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) xk0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            vl9 vl9Var2 = rl9Var.Q.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            j22Var.W(true);
            rl9Var.Q.post(new yk9(rl9Var, xk0Var, (byte) 0));
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        ewb ewbVar = (ewb) this.b;
        qf2 qf2Var = (qf2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        lq5 p = imageReceiver.p();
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
                tk7Var.r(i, ewb.f(bitmap));
                tk7Var.s(ewbVar.M);
                ewbVar.invalidate();
            }
        }
    }

    @Override
    public final void c(lsc lscVar) {
        String M0;
        vpc vpcVar = (vpc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        msc mscVar = (msc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            gl.r(vpcVar.S0);
            vpcVar.R0 = false;
            if (vpcVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = ue6.M0(2131754726, null);
                } else {
                    M0 = ue6.M0(2131754725, null);
                }
                lscVar.announceForAccessibility(M0);
            }
            mscVar.d(2, !voIPService.isFrontFaceCamera(), false);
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
    public final void d(Canvas canvas, RectF rectF, float f) {
        joa joaVar = (joa) this.b;
        bb9 bb9Var = (bb9) this.c;
        int[] iArr = (int[]) this.d;
        joaVar.c(canvas, rectF, f);
        joaVar.f(canvas, rectF, f);
        if (joaVar.h) {
            joaVar.b(canvas, rectF, f);
        } else {
            joaVar.e(canvas, rectF, f);
        }
        if (bb9Var != null && bb9Var.b0 && bb9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            bb9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((x6a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void i(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        gqc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((yd2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        atb atbVar;
        float f;
        dn2 dn2Var = (dn2) this.b;
        Integer num = (Integer) obj;
        zd4.b("wear-auth: /answer delivered to " + ((String) dn2Var.e));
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
                    atbVar = S.getResourceProvider();
                } else {
                    atbVar = null;
                }
                yx0 yx0Var = c2d.c;
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    c2d.c = null;
                }
                yx0 h = nm9.h(1, atbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout i2 = nm9.i(context, 1);
                frameLayout.addView(i2, vxe.e(-1, -1, 119));
                TextView b = v5f.b(context, 20.0f, etb.j5, true, atbVar);
                nm9.p(b, 17, null, 2131742492);
                i2.addView(b, vxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    uw3 f2 = yw3.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    or7.i(imageView);
                    int M = gl.M(80.0f);
                    int i4 = etb.Fi;
                    ShapeDrawable K = etb.K(M, etb.p1(0.15f, etb.v0(i4, atbVar)));
                    ytb K2 = cub.K(0.15f, i4);
                    imageView.setBackground(K);
                    cub.j(imageView, K, K2, null, atbVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, vxe.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                i2.addView(linearLayout, vxe.t(-2, -2, 49, 32, 12, 32, 12));
                o51 i5 = psb.i(24, atbVar, context, true);
                i5.setText(ue6.M0(2131742491, null));
                i2.addView(i5, vxe.t(-1, 48, 7, 12, 12, 12, 8));
                int i6 = etb.a7;
                h.p0(i6);
                h.I(i6);
                c2d.c = h;
                h.show();
                i5.setOnClickListener(new zd(i5, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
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
                PhotoViewer photoViewer = ((sf8) obj3).b;
                if (arrayList.size() <= 1 && ((ui7) arrayList.get(0)).a != dgc.h(photoViewer.U).e() && charSequence == null) {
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
                        qq4.a(ov1Var2, ui7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(ov1Var2, true, false)) {
                        ov1Var2.bc(arrayList2);
                    } else {
                        yk3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((ui7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            oca.B(photoViewer.U).q0(mca.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        oca.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yk3Var.finishFragment();
                    if (ov1Var != null) {
                        ov1Var.i6();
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
                vv8 vv8Var = (vv8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                yk3 yk3Var2 = (yk3) obj;
                long j5 = ((ui7) arrayList.get(0)).a;
                ProfileActivity profileActivity = vv8Var.b;
                TLRPC.Chat M0 = fg7.s1(ProfileActivity.t0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new bt0(vv8Var, j5, yk3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = ue6.M0(2131754456, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    hdVar.U = gl.T2(ue6.a0("AddMembersAlertNamesText", null, 2131754392, rgc.r(user), str));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131754456, null), new xn1(vv8Var, j5, yk3Var, user, (byte) 8));
                    profileActivity.showDialog(hdVar);
                }
                return true;
            default:
                xza xzaVar = (xza) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                yk3 yk3Var3 = (yk3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((ui7) arrayList.get(0)).a;
                Long l2 = (Long) dg2.e(xzaVar.a).r.get(tL_starGiftUnique.slug);
                if (l2 != null) {
                    j2 = l2.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ij.k0(xzaVar.getContext(), xzaVar.H0, xzaVar.a, tL_starGiftUnique, j2, new r59(xzaVar, j6, tL_starGiftUnique, yk3Var3, (byte) 4));
                    return true;
                }
                dg2.e(xzaVar.a).q(j6, new hub(null, tL_starGiftUnique.slug), null, true);
                yk3Var3.presentFragment(ov1.ga(j6), true);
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
                qn9 qn9Var = (qn9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (qn9Var.a) {
                        case 0:
                            fn9 fn9Var = qn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            fn9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            fn9 fn9Var2 = qn9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            fn9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                sfa sfaVar = (sfa) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) sfaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new bp7(sfaVar, tL_authorization, (byte) 23));
                ((cea) obj3).d.dismiss();
                return;
            case 13:
                foa foaVar = (foa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((rab) obj2).F(arrayList);
                p31.b0(foaVar.y1).Q(2131624052, 36, ue6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                foaVar.E(false);
                return;
            case 16:
                ((zeb) obj3).B0((xeb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (etb.j0(((g0) obj2).d, (ctb) obj, true)) {
                    etb.r1(false, false);
                    dtb dtbVar = etb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    etb.I1(dtbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                syc sycVar = (syc) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (sycVar.getParentLayout() != null && sycVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) sycVar.getParentLayout().getFragmentStack().get(sycVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                s58.a(cVar.a, new rb((byte) 7), null, null, null, new bp0(cVar, new zv9(sycVar, eVar, (byte) 23), (byte) 4), false, true, new k44((lj4) null, (v45) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                x01 g = hdVar.g(i, true, true);
                g.d();
                pyc pycVar = new pyc((syc) obj3, g, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, pycVar, (o55) obj, (byte) 18));
                return;
            default:
                pzc pzcVar = (pzc) obj3;
                a52 a52Var = (a52) obj2;
                vh2 vh2Var = (vh2) obj;
                pzcVar.getClass();
                if (a52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -pzcVar.p0;
                    pzcVar.p0 = i3;
                    gl.B3(i3, a52Var, null);
                    return;
                }
                String trim3 = a52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                pzcVar.h0 = str;
                pzcVar.i0 = !vh2Var.b();
                boolean isEmpty = TextUtils.isEmpty(pzcVar.h0);
                TextView textView = pzcVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(pzcVar.h0);
                    pzcVar.Q.setVisibility(0);
                }
                pzcVar.E0();
                hdVar.dismiss();
                pzcVar.s0();
                return;
        }
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        byte b = this.a;
        return false;
    }

    public y88(Object obj, Object obj2, Object obj3, byte b) {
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
