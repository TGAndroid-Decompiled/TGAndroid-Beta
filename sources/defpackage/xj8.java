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
public final class xj8 implements NativeLifecycleLock.NativeCallable, qr7, vo3, cq9, i72, wd, n8a, cqc, fub, uy5, a8d, jr7, e21, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xj8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        sl8 sl8Var = (sl8) this.b;
        xl8 xl8Var = sl8Var.x;
        xl8Var.getStoriesController().q(xl8Var.f1, str, new a08(sl8Var, (TL_stories.StoryItem) this.c, (y93) this.d, (byte) 4));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tw9 tw9Var = (tw9) this.b;
        mm0 mm0Var = (mm0) this.c;
        d42 d42Var = (d42) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            xw9 xw9Var = tw9Var.T.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mm0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            xw9 xw9Var2 = tw9Var.T.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            d42Var.V(true);
            tw9Var.T.post(new zv9(tw9Var, mm0Var, (byte) 0));
        }
    }

    @Override
    public final void c(b8d b8dVar) {
        String M0;
        i5d i5dVar = (i5d) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        c8d c8dVar = (c8d) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            cm.r(i5dVar.V0);
            i5dVar.U0 = false;
            if (i5dVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = on6.M0(2131754726, null);
                } else {
                    M0 = on6.M0(2131754725, null);
                }
                b8dVar.announceForAccessibility(M0);
            }
            c8dVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo24call() {
        h51 h51Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h51Var = null;
                } else {
                    try {
                        h51Var = new h51(obj2);
                    } catch (u51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h51Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h51(new FailureResponse((Exception) obj2)));
                    return;
                } catch (u51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((wia) this.b).T0((TLRPC.User) this.c, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void m(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        u5d.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final void o(Canvas canvas, RectF rectF, float f) {
        p0b p0bVar = (p0b) this.b;
        im9 im9Var = (im9) this.c;
        int[] iArr = (int[]) this.d;
        p0bVar.d(canvas, rectF, f);
        p0bVar.g(canvas, rectF, f);
        if (p0bVar.h) {
            p0bVar.c(canvas, rectF, f);
        } else {
            p0bVar.f(canvas, rectF, f);
        }
        if (im9Var != null && im9Var.e0 && im9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            im9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((bg2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        f6c f6cVar;
        float f;
        pp2 pp2Var = (pp2) this.b;
        Integer num = (Integer) obj;
        pj4.b("wear-auth: /answer delivered to " + ((String) pp2Var.e));
        ((f71) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) pp2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e S = LaunchActivity.S();
                if (S != null) {
                    f6cVar = S.getResourceProvider();
                } else {
                    f6cVar = null;
                }
                jz0 jz0Var = xhd.c;
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    xhd.c = null;
                }
                jz0 i2 = le9.i(1, f6cVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                i2.Q = frameLayout;
                LinearLayout k = le9.k(context, 1);
                frameLayout.addView(k, zdf.e(-1, -1, 119));
                TextView b = ymf.b(context, 20.0f, j6c.d5, true, f6cVar);
                le9.q(b, 17, null, 2131742366);
                k.addView(b, zdf.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i14 f2 = m14.f((String) arrayList.get(i3));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    v18.i(imageView);
                    int M = cm.M(80.0f);
                    int i4 = j6c.xi;
                    ShapeDrawable H = j6c.H(M, j6c.p1(0.15f, j6c.u0(i4, f6cVar)));
                    i7c K = m7c.K(0.15f, i4);
                    imageView.setBackground(H);
                    m7c.j(imageView, H, K, null, f6cVar);
                    if (i3 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, zdf.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                k.addView(linearLayout, zdf.t(-2, -2, 49, 32, 12, 32, 12));
                f71 f3 = cyb.f(24, f6cVar, context, true);
                f3.setText(on6.M0(2131742365, null));
                k.addView(f3, zdf.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = j6c.U6;
                i2.o0(i5);
                i2.G(i5);
                xhd.c = i2;
                i2.show();
                f3.setOnClickListener(new ve(f3, i, i2, (byte) 23));
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                sy9 sy9Var = (sy9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (sy9Var.a) {
                        case 0:
                            hy9 hy9Var = sy9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            hy9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            hy9 hy9Var2 = sy9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            hy9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                zra zraVar = (zra) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) zraVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(resetauthorization, new ym7(zraVar, tL_authorization, (byte) 23));
                ((jqa) obj3).d.dismiss();
                return;
            case 13:
                m0b m0bVar = (m0b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((inb) obj2).F(arrayList);
                d51.b0(m0bVar.i1).Q(2131624067, 36, on6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                m0bVar.E(false);
                return;
            case 16:
                ((urb) obj3).B0((srb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (j6c.h0(((g0) obj2).d, (h6c) obj, true)) {
                    j6c.r1(false, false);
                    i6c i6cVar = j6c.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    j6c.J1(i6cVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                jed jedVar = (jed) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (jedVar.getParentLayout() != null && jedVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) jedVar.getParentLayout().getFragmentStack().get(jedVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                sg8.a(cVar.a, new vb((byte) 7), null, null, null, new pq0(cVar, new tv9(jedVar, eVar, (byte) 26), (byte) 4), false, true, new w84((cp4) null, (sc5) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                k21 h = eeVar.h(i, true, true);
                h.d();
                ged gedVar = new ged((jed) obj3, h, (byte) 0);
                c.S("disable backup: getting phrase...");
                cVar2.F(false, true, false, new o(cVar2, gedVar, (md5) obj, (byte) 18));
                return;
            default:
                ffd ffdVar = (ffd) obj3;
                u62 u62Var = (u62) obj2;
                gk2 gk2Var = (gk2) obj;
                ffdVar.getClass();
                if (u62Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -ffdVar.s0;
                    ffdVar.s0 = i3;
                    cm.D3(i3, u62Var, null);
                    return;
                }
                String trim3 = u62Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                ffdVar.k0 = str;
                ffdVar.l0 = !gk2Var.b();
                boolean isEmpty = TextUtils.isEmpty(ffdVar.k0);
                TextView textView = ffdVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(ffdVar.k0);
                    ffdVar.T.setVisibility(0);
                }
                ffdVar.M0();
                eeVar.dismiss();
                ffdVar.A0();
                return;
        }
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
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
                zw1 zw1Var = (zw1) obj;
                PhotoViewer photoViewer = ((pq8) obj3).b;
                if (arrayList.size() <= 1 && ((rr7) arrayList.get(0)).a != ztc.h(photoViewer.X).e() && charSequence == null) {
                    rr7 rr7Var = (rr7) arrayList.get(0);
                    long j3 = rr7Var.a;
                    Bundle m = xv2.m("scrollToTopOnResume", true);
                    if (gl3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gl3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    zw1 zw1Var2 = new zw1(m);
                    if (rr7Var.b != 0) {
                        lw4.a(zw1Var2, rr7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).u0(zw1Var2, true, false)) {
                        zw1Var2.ic(arrayList2);
                    } else {
                        bp3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((rr7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            noa.B(photoViewer.X).q0(loa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        noa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bp3Var.finishFragment();
                    if (zw1Var != null) {
                        zw1Var.o6();
                        UndoView undoView = zw1Var.Q3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((rr7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                z69 z69Var = (z69) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                bp3 bp3Var2 = (bp3) obj;
                long j5 = ((rr7) arrayList.get(0)).a;
                ProfileActivity profileActivity = z69Var.b;
                TLRPC.Chat M0 = ep7.s1(ProfileActivity.F0(profileActivity)).M0(Long.valueOf(-j5));
                if (M0 != null && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(M0, user, new mu0(z69Var, j5, bp3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M02 = on6.M0(2131754456, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M02;
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                    eeVar.X = cm.V2(on6.a0("AddMembersAlertNamesText", null, 2131754392, muc.r(user), str));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131754456, null), new yp1(z69Var, j5, bp3Var, user, (byte) 8));
                    profileActivity.showDialog(eeVar);
                }
                return true;
            default:
                pcb pcbVar = (pcb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                bp3 bp3Var3 = (bp3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((rr7) arrayList.get(0)).a;
                Long l = (Long) ki2.e(pcbVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    ek.k0(pcbVar.getContext(), pcbVar.K0, pcbVar.a, tL_starGiftUnique, j2, new zg9(pcbVar, j6, tL_starGiftUnique, bp3Var3, (byte) 4));
                    return true;
                }
                ki2.e(pcbVar.a).q(j6, new r7c(null, tL_starGiftUnique.slug), null, true);
                bp3Var3.presentFragment(zw1.ka(j6), true);
                return true;
        }
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        q9c q9cVar = (q9c) this.b;
        xh2 xh2Var = (xh2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        sy5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = xh2Var.b;
            if (drawable instanceof rt7) {
                rt7 rt7Var = (rt7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                rt7Var.v(i, q9c.f(bitmap));
                rt7Var.w(q9cVar.P);
                q9cVar.invalidate();
            }
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public xj8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
