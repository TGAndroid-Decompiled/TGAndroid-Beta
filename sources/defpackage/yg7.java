package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class yg7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public yg7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ig8 ig8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        zrc zrcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((en1) this.c).a(this.b);
                return;
            case 1:
                int i5 = this.b;
                ep7 ep7Var = (ep7) ((bn0) this.c).c;
                ep7Var.I0(i5, true);
                if (i5 == 0) {
                    ep7Var.H0();
                    return;
                }
                return;
            case 2:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 3:
                ((ut7) this.c).a(Integer.valueOf(this.b));
                return;
            case 4:
                ((rw7) this.c).G0(this.b);
                return;
            case 5:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wec.h(i7).n);
                ((zm5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (ig8Var = photoViewer.f0) != null) {
                    ig8Var.invalidate();
                    hl.e3(new yg7(photoViewer, i9, (byte) 6), 100L);
                    return;
                }
                return;
            case 7:
                xg8 xg8Var = (xg8) this.c;
                int i10 = this.b;
                vf8 vf8Var = xg8Var.a;
                TextView textView = vf8Var.e;
                tb tbVar = vf8Var.h;
                RadialProgressView radialProgressView = vf8Var.n;
                TextView textView2 = vf8Var.d;
                textView.setVisibility(8);
                vf8Var.f.setVisibility(8);
                LinearLayout linearLayout = vf8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new wg8(xg8Var, (byte) 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new wg8(xg8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(xd6.M0(2131742381, null));
                                return;
                            }
                        }
                        textView2.setText(xd6.M0(2131742382, null));
                        textView.setText(xd6.M0(2131742380, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new tt7(xg8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(xd6.M0(2131742384, null));
                    return;
                }
                textView2.setText(xd6.M0(2131742383, null));
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131746366, null);
                alertDialog$Builder.a.U = xd6.M0(2131746367, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new wg(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 9:
                kv8 kv8Var = (kv8) this.c;
                int i12 = this.b;
                kv8Var.h.e.getNotificationCenter().n(kv8Var.h.e, 108);
                ProfileActivity profileActivity2 = kv8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    n01.u(kv8Var.getContext(), kv8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    ef7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.v4(0L, str);
                }
                kv8Var.h.e.getNotificationCenter().b(kv8Var.h.e, 108);
                kv8Var.h.e.Y3(false, false);
                return;
            case 10:
                e19 e19Var = (e19) this.c;
                int i13 = this.b;
                hl.u1(e19Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = e19Var.a;
                    if (i4 < editTextBoldCursorArr.length) {
                        if (i4 != 0 && ((i13 != 3 || i4 != 4) && ((i13 != 2 || (i4 != 4 && i4 != 1)) && (i13 != 1 || (i4 != 1 && i4 != 2 && i4 != 3))))) {
                            editTextBoldCursorArr[i4].setText((CharSequence) null);
                        }
                        i4++;
                    } else {
                        return;
                    }
                }
                break;
            case 11:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 12:
                o59 o59Var = (o59) this.c;
                int i14 = this.b;
                o59Var.W0 = false;
                if (o59Var.X0) {
                    o59Var.x(true);
                    return;
                }
                o59Var.b1 = i14;
                o59Var.D();
                o59Var.s();
                return;
            case 13:
                int i15 = this.b;
                v86 v86Var = ((w89) this.c).e;
                try {
                    if (v86Var.getLayout().getLineForOffset(i15) == 0) {
                        v86Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 14:
                ti9 ti9Var = (ti9) this.c;
                int i16 = this.b;
                wi9 wi9Var = ti9Var.f;
                if (ti9Var.c && wi9Var.F != null && wi9Var.a != null) {
                    ti9Var.d = true;
                    ti9Var.a.m(false);
                    try {
                        ti9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ui9 ui9Var = wi9Var.F;
                    mk0 mk0Var = wi9Var.a;
                    em9 em9Var = ((wl9) ui9Var).a;
                    em9Var.n3(false);
                    em9Var.p3.P(new bm9(em9Var, mk0Var, i16), ti9Var);
                    return;
                }
                return;
            case 15:
                int i17 = this.b;
                zr9 zr9Var = ((pr9) this.c).N;
                if (zr9Var != null && zr9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    zr9Var.s = i;
                    zr9Var.v();
                    return;
                }
                return;
            case 16:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        lq7.e().k(296, 1, xd6.M0(2131743480, null));
                    } else if (i18 == 2) {
                        lq7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.q0();
                qea qeaVar = sessionsActivity.a;
                if (qeaVar != null) {
                    qeaVar.f();
                    return;
                }
                return;
            case 18:
                ConnectionsManager.getInstance(((e1b) this.c).a).cancelRequest(this.b, true);
                return;
            case 19:
                lq7.f(this.b).k(217, Boolean.FALSE);
                ((g7b) this.c).i();
                return;
            case 20:
                z9b z9bVar = (z9b) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = z9bVar.g;
                z9bVar.u(arrayList3);
                kz0 kz0Var = z9bVar.J;
                Collections.sort(arrayList3, kz0Var);
                ArrayList arrayList4 = z9bVar.h;
                z9bVar.u(arrayList4);
                Collections.sort(arrayList4, kz0Var);
                lq7.f(i19).k(328, new Object[0]);
                return;
            case 21:
                qfb qfbVar = (qfb) this.c;
                int i20 = this.b;
                int i21 = qfbVar.c;
                qfbVar.k();
                qfbVar.Y1 = false;
                zbb zbbVar = qfbVar.L1;
                File file = zbbVar.O0;
                if (file != null) {
                    file.delete();
                    zbbVar = qfbVar.L1;
                    zbbVar.O0 = null;
                }
                qfbVar.W(zbbVar, true);
                CharSequence[] charSequenceArr = {qfbVar.d1.getText()};
                if (ef7.s1(i21).l5()) {
                    arrayList = qu6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {qfbVar.L1.C0};
                if (ef7.s1(i21).l5()) {
                    arrayList2 = qu6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                zbb zbbVar2 = qfbVar.L1;
                if (TextUtils.equals(zbbVar2.C0, charSequenceArr[0]) && qu6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                zbbVar2.k = z;
                qfbVar.L1.C0 = new SpannableString(qfbVar.d1.getText());
                qfbVar.y();
                qfbVar.x();
                zbb zbbVar3 = qfbVar.L1;
                if (zbbVar3 != null && zbbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                qfbVar.P1 = i2;
                qfbVar.L1 = (zbb) qfbVar.I1.get(i20);
                qfbVar.N(0, 1);
                qfbVar.M(0, 1);
                qfbVar.e1.b.g3.O(false);
                qfbVar.d1.setText(qfbVar.L1.C0);
                return;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 23:
                z7c z7cVar = (z7c) this.c;
                int i22 = this.b;
                z7cVar.a1();
                z7cVar.b2 = i22;
                p7c.P0(z7cVar.a2);
                z7cVar.b1();
                return;
            case 24:
                Utilities.u(this.b + 1, (ngc[]) this.c);
                return;
            case 25:
                ((tmc) this.c).w.B0(this.b);
                return;
            case 26:
                noc nocVar = (noc) this.c;
                int i23 = this.b;
                nocVar.G.setSignalBarCount(i23);
                zqc zqcVar = nocVar.w;
                if (i23 <= 1) {
                    if (zqcVar.W != 3) {
                        zqcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zqcVar.I, 255);
                        zqcVar.P = ofInt;
                        ofInt.addUpdateListener(new xqc(zqcVar, (byte) 2));
                        zqcVar.P.setDuration(500L);
                        zqcVar.P.start();
                    }
                    nocVar.G.c(true);
                    return;
                }
                if (zqcVar.W != 2) {
                    zqcVar.W = 2;
                    zqcVar.c();
                    ValueAnimator valueAnimator = zqcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        zqcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(zqcVar.I, 0);
                    zqcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new xqc(zqcVar, (byte) 0));
                    zqcVar.P.setDuration(500L);
                    zqcVar.P.start();
                }
                nocVar.G.c(false);
                return;
            case 27:
                zrc zrcVar2 = (zrc) this.c;
                int i24 = this.b;
                wrc wrcVar = zrcVar2.a;
                if (zrcVar2.q0) {
                    if (i24 == 0) {
                        String trim = wrcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = wrcVar.b;
                            wrcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = wrcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = wrcVar.b;
                            wrcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new pv1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (wrcVar.c == 3 && wrcVar.h != null && wrcVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            wrcVar.n = wrcVar.H;
                            wrcVar.H = null;
                            wrcVar.h.setStyleIcon(null);
                            wrcVar.h.setStyleLabel(null);
                            wrcVar.h.r(wrcVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (wrcVar.h != null && wrcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(xd6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i27 = i3;
                            for (int i28 = 0; i28 < I.length; i28++) {
                                arrayList5.add(on3.t(I[i28]));
                                if (!y && i27 < 0 && DictationAsr.A(I[i28])) {
                                    i27 = i28 + 1;
                                }
                            }
                            rrc rrcVar = new rrc(wrcVar, I, (byte) 1);
                            c cVar3 = wrcVar.b;
                            zrc zrcVar3 = wrcVar.h;
                            ArrayList x = wrc.x(I, y, rrcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(zrcVar3.R);
                                if (!rectF2.isEmpty()) {
                                    xrc xrcVar = new xrc(zrcVar3, zrcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + zrcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + zrcVar3.getTop());
                                    xrcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(xrcVar, layoutParams);
                                    xrcVar.post(new rt(cVar3, xrcVar, new o15(zrcVar3), arrayList5, x, i27, rrcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = wrcVar.b;
                        if (wrcVar.c == 2) {
                            cVar4.e();
                            cv1 cv1Var = cVar4.a.E3;
                            if (cv1Var != null) {
                                cv1Var.presentFragment(new qsa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = zrcVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = zrcVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!wrcVar.n.trim().isEmpty() && (zrcVar = wrcVar.h) != null) {
                            c cVar5 = wrcVar.b;
                            qrc qrcVar = new qrc(wrcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                zrcVar.l(rectF4);
                                xrc xrcVar2 = new xrc(zrcVar, zrcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + zrcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + zrcVar.getTop());
                                xrcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(xrcVar2, layoutParams2);
                                xrcVar2.post(new vc7(cVar5, xrcVar2, new rq9(zrcVar, (byte) 19), qrcVar, zrcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                bvc bvcVar = (bvc) this.c;
                int i29 = this.b;
                hl.d3(new rtc(bvcVar, i29, bvc.k(bvcVar.R, i29), (byte) 2));
                return;
            default:
                ewc ewcVar = (ewc) this.c;
                int i30 = this.b;
                if (ewcVar.r && !ewcVar.y && i30 == ewcVar.l0) {
                    ewcVar.postDelayed(ewcVar.m0, 500L);
                    return;
                }
                return;
        }
    }

    public yg7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
