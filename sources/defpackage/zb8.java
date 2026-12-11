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
public final class zb8 implements NativeLifecycleLock.NativeCallable, xk7, ul3, yh9, g62, ud, pz9, jfc, pkb, at5, lvc, qk7, o11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zb8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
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
        ud8 ud8Var = (ud8) this.b;
        zd8 zd8Var = ud8Var.x;
        zd8Var.getStoriesController().q(zd8Var.b1, str, new xs7(ud8Var, (TL_stories.StoryItem) this.c, (e83) this.d, (byte) 4));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        jzb jzbVar = (jzb) this.b;
        lg2 lg2Var = (lg2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        ys5 p = imageReceiver.p();
        if (z && p != null && (bitmap = p.c) != null) {
            Drawable drawable = lg2Var.b;
            if (drawable instanceof xm7) {
                xm7 xm7Var = (xm7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                xm7Var.u(i, jzb.f(bitmap));
                xm7Var.v(jzbVar.M);
                jzbVar.invalidate();
            }
        }
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ko9 ko9Var = (ko9) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            oo9 oo9Var = ko9Var.Q.S3;
            if (oo9Var != null) {
                oo9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            oo9 oo9Var2 = ko9Var.Q.S3;
            if (oo9Var2 != null) {
                oo9Var2.h();
            }
            b32Var.W(true);
            ko9Var.Q.post(new qn9(ko9Var, wl0Var, (byte) 0));
        }
    }

    @Override
    public final void c(mvc mvcVar) {
        String M0;
        vsc vscVar = (vsc) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        nvc nvcVar = (nvc) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            am.r(vscVar.S0);
            vscVar.R0 = false;
            if (vscVar.w0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = jh6.M0(2131754726, null);
                } else {
                    M0 = jh6.M0(2131754725, null);
                }
                mvcVar.announceForAccessibility(M0);
            }
            nvcVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo24call() {
        q41 q41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    q41Var = null;
                } else {
                    try {
                        q41Var = new q41(obj2);
                    } catch (d51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(q41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new q41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (d51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void f(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        gtc.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((s9a) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void l(Canvas canvas, RectF rectF, float f) {
        hra hraVar = (hra) this.b;
        fe9 fe9Var = (fe9) this.c;
        int[] iArr = (int[]) this.d;
        hraVar.c(canvas, rectF, f);
        hraVar.f(canvas, rectF, f);
        if (hraVar.h) {
            hraVar.b(canvas, rectF, f);
        } else {
            hraVar.e(canvas, rectF, f);
        }
        if (fe9Var != null && fe9Var.b0 && fe9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            fe9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((te2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        ewb ewbVar;
        float f;
        ao2 ao2Var = (ao2) this.b;
        Integer num = (Integer) obj;
        lf4.b("wear-auth: /answer delivered to " + ((String) ao2Var.e));
        ((l61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) ao2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    ewbVar = S.getResourceProvider();
                } else {
                    ewbVar = null;
                }
                vy0 vy0Var = i5d.c;
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    i5d.c = null;
                }
                vy0 h = gp9.h(1, ewbVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.N = frameLayout;
                LinearLayout j = gp9.j(context, 1);
                frameLayout.addView(j, b1f.e(-1, -1, 119));
                TextView b = e9f.b(context, 20.0f, jwb.j5, true, ewbVar);
                gp9.q(b, 17, null, 2131742424);
                j.addView(b, b1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wx3 f2 = ay3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    ru7.i(imageView);
                    int M = am.M(80.0f);
                    int i3 = jwb.Di;
                    ShapeDrawable K = jwb.K(M, jwb.r1(0.15f, jwb.w0(i3, ewbVar)));
                    dxb K2 = hxb.K(0.15f, i3);
                    imageView.setBackground(K);
                    hxb.j(imageView, K, K2, null, ewbVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, b1f.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, b1f.t(-2, -2, 49, 32, 12, 32, 12));
                l61 i4 = gwb.i(24, ewbVar, context, true);
                i4.setText(jh6.M0(2131742423, null));
                j.addView(i4, b1f.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = jwb.a7;
                h.p0(i5);
                h.H(i5);
                i5d.c = h;
                h.show();
                i4.setOnClickListener(new te(i4, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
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
                kq9 kq9Var = (kq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (kq9Var.a) {
                        case 0:
                            zp9 zp9Var = kq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            zp9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            zp9 zp9Var2 = kq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            zp9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                nia niaVar = (nia) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) niaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new dr7(niaVar, tL_authorization, (byte) 22));
                ((wga) obj3).d.dismiss();
                return;
            case 13:
                era eraVar = (era) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zdb) obj2).F(arrayList);
                m41.b0(eraVar.y1).Q(2131624053, 36, jh6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                eraVar.F(false);
                return;
            case 16:
                ((eib) obj3).B0((cib) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (jwb.j0(((g0) obj2).d, (hwb) obj, true)) {
                    jwb.t1(false, false);
                    iwb iwbVar = jwb.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    jwb.K1(iwbVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                t1d t1dVar = (t1d) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (t1dVar.getParentLayout() != null && t1dVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) t1dVar.getParentLayout().getFragmentStack().get(t1dVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                t88.a(cVar.a, new ub((byte) 7), null, null, null, new zp0(cVar, new yn9(t1dVar, eVar, (byte) 24), (byte) 4), false, true, new m54((wk4) null, (j75) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                u11 h = ceVar.h(i, true, true);
                h.d();
                q1d q1dVar = new q1d((t1d) obj3, h, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new p(cVar2, q1dVar, (d85) obj, (byte) 18));
                return;
            default:
                p2d p2dVar = (p2d) obj3;
                s52 s52Var = (s52) obj2;
                ri2 ri2Var = (ri2) obj;
                p2dVar.getClass();
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -p2dVar.p0;
                    p2dVar.p0 = i3;
                    am.D3(i3, s52Var, null);
                    return;
                }
                String trim3 = s52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                p2dVar.h0 = str;
                p2dVar.i0 = !ri2Var.b();
                boolean isEmpty = TextUtils.isEmpty(p2dVar.h0);
                TextView textView = p2dVar.Q;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(p2dVar.h0);
                    p2dVar.Q.setVisibility(0);
                }
                p2dVar.F0();
                ceVar.dismiss();
                p2dVar.t0();
                return;
        }
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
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
                hw1 hw1Var = (hw1) obj;
                PhotoViewer photoViewer = ((si8) obj3).b;
                if (arrayList.size() <= 1 && ((yk7) arrayList.get(0)).a != djc.h(photoViewer.U).e() && charSequence == null) {
                    yk7 yk7Var = (yk7) arrayList.get(0);
                    long j3 = yk7Var.a;
                    Bundle k = ku2.k("scrollToTopOnResume", true);
                    if (fi3.B(j3)) {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fi3.D(j3)) {
                        k.putLong("user_id", j3);
                    } else {
                        k.putLong("chat_id", -j3);
                    }
                    hw1 hw1Var2 = new hw1(k);
                    if (yk7Var.b != 0) {
                        zr4.a(hw1Var2, yk7Var);
                    }
                    if (((LaunchActivity) photoViewer.E).u0(hw1Var2, true, false)) {
                        hw1Var2.ec(arrayList2);
                    } else {
                        am3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((yk7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            ifa.B(photoViewer.U).q0(gfa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        ifa.B(photoViewer.U).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    am3Var.finishFragment();
                    if (hw1Var != null) {
                        hw1Var.j6();
                        UndoView undoView = hw1Var.N3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((yk7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                zy8 zy8Var = (zy8) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                am3 am3Var2 = (am3) obj;
                long j5 = ((yk7) arrayList.get(0)).a;
                ProfileActivity profileActivity = zy8Var.b;
                TLRPC.Chat M0 = li7.s1(ProfileActivity.y0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new yt0(zy8Var, j5, am3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    String M02 = jh6.M0(2131754456, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    ceVar.U = am.V2(jh6.a0("AddMembersAlertNamesText", null, 2131754392, rjc.r(user), str));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder.j(jh6.M0(2131754456, null), new hp1(zy8Var, j5, am3Var, user, (byte) 8));
                    profileActivity.showDialog(ceVar);
                }
                return true;
            default:
                d3b d3bVar = (d3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                am3 am3Var3 = (am3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((yk7) arrayList.get(0)).a;
                Long l = (Long) yg2.e(d3bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ck.k0(d3bVar.getContext(), d3bVar.H0, d3bVar.a, tL_starGiftUnique, j2, new x89(d3bVar, j6, tL_starGiftUnique, am3Var3, (byte) 5));
                    return true;
                }
                yg2.e(d3bVar.a).q(j6, new mxb(null, tL_starGiftUnique.slug), null, true);
                am3Var3.presentFragment(hw1.ha(j6), true);
                return true;
        }
    }

    @Override
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    public zb8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
