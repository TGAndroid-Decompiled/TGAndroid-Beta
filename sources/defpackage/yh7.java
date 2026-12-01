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
public final class yh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public yh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        jh8 jh8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        zsc zscVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((qn1) this.c).a(this.b);
                return;
            case 1:
                int i5 = this.b;
                dq7 dq7Var = (dq7) ((mn0) this.c).c;
                dq7Var.I0(i5, true);
                if (i5 == 0) {
                    dq7Var.H0();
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
                ((vu7) this.c).a(Integer.valueOf(this.b));
                return;
            case 4:
                ((sx7) this.c).A0(this.b);
                return;
            case 5:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yfc.h(i7).n);
                ((wn5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (jh8Var = photoViewer.f0) != null) {
                    jh8Var.invalidate();
                    gl.e3(new yh7(photoViewer, i9, (byte) 6), 100L);
                    return;
                }
                return;
            case 7:
                yh8 yh8Var = (yh8) this.c;
                int i10 = this.b;
                wg8 wg8Var = yh8Var.a;
                TextView textView = wg8Var.e;
                sb sbVar = wg8Var.h;
                RadialProgressView radialProgressView = wg8Var.n;
                TextView textView2 = wg8Var.d;
                textView.setVisibility(8);
                wg8Var.f.setVisibility(8);
                LinearLayout linearLayout = wg8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new xh8(yh8Var, (byte) 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new xh8(yh8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ue6.M0(2131742381, null));
                                return;
                            }
                        }
                        textView2.setText(ue6.M0(2131742382, null));
                        textView.setText(ue6.M0(2131742380, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new uu7(yh8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(ue6.M0(2131742384, null));
                    return;
                }
                textView2.setText(ue6.M0(2131742383, null));
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131746366, null);
                alertDialog$Builder.a.U = ue6.M0(2131746367, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new vg(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 9:
                kw8 kw8Var = (kw8) this.c;
                int i12 = this.b;
                kw8Var.h.e.getNotificationCenter().n(kw8Var.h.e, 108);
                ProfileActivity profileActivity2 = kw8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    y01.u(kw8Var.getContext(), kw8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    fg7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.v4(0L, str);
                }
                kw8Var.h.e.getNotificationCenter().b(kw8Var.h.e, 108);
                kw8Var.h.e.Y3(false, false);
                return;
            case 10:
                e29 e29Var = (e29) this.c;
                int i13 = this.b;
                gl.u1(e29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = e29Var.a;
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
                n69 n69Var = (n69) this.c;
                int i14 = this.b;
                n69Var.W0 = false;
                if (n69Var.X0) {
                    n69Var.x(true);
                    return;
                }
                n69Var.b1 = i14;
                n69Var.D();
                n69Var.s();
                return;
            case 13:
                int i15 = this.b;
                t96 t96Var = ((w99) this.c).e;
                try {
                    if (t96Var.getLayout().getLineForOffset(i15) == 0) {
                        t96Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 14:
                tj9 tj9Var = (tj9) this.c;
                int i16 = this.b;
                wj9 wj9Var = tj9Var.f;
                if (tj9Var.c && wj9Var.F != null && wj9Var.a != null) {
                    tj9Var.d = true;
                    tj9Var.a.n(false);
                    try {
                        tj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    uj9 uj9Var = wj9Var.F;
                    xk0 xk0Var = wj9Var.a;
                    en9 en9Var = ((wm9) uj9Var).a;
                    en9Var.q3(false);
                    en9Var.p3.F(new bn9(en9Var, xk0Var, i16), tj9Var);
                    return;
                }
                return;
            case 15:
                int i17 = this.b;
                zs9 zs9Var = ((ps9) this.c).N;
                if (zs9Var != null && zs9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    zs9Var.s = i;
                    zs9Var.v();
                    return;
                }
                return;
            case 16:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        kr7.e().k(296, 1, ue6.M0(2131743480, null));
                    } else if (i18 == 2) {
                        kr7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.q0();
                rfa rfaVar = sessionsActivity.a;
                if (rfaVar != null) {
                    rfaVar.f();
                    return;
                }
                return;
            case 18:
                ConnectionsManager.getInstance(((f2b) this.c).a).cancelRequest(this.b, true);
                return;
            case 19:
                kr7.f(this.b).k(217, Boolean.FALSE);
                ((i8b) this.c).i();
                return;
            case 20:
                abb abbVar = (abb) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = abbVar.g;
                abbVar.u(arrayList3);
                vz0 vz0Var = abbVar.J;
                Collections.sort(arrayList3, vz0Var);
                ArrayList arrayList4 = abbVar.h;
                abbVar.u(arrayList4);
                Collections.sort(arrayList4, vz0Var);
                kr7.f(i19).k(328, new Object[0]);
                return;
            case 21:
                rgb rgbVar = (rgb) this.c;
                int i20 = this.b;
                int i21 = rgbVar.c;
                rgbVar.k();
                rgbVar.Y1 = false;
                zcb zcbVar = rgbVar.L1;
                File file = zcbVar.O0;
                if (file != null) {
                    file.delete();
                    zcbVar = rgbVar.L1;
                    zcbVar.O0 = null;
                }
                rgbVar.W(zcbVar, true);
                CharSequence[] charSequenceArr = {rgbVar.d1.getText()};
                if (fg7.s1(i21).l5()) {
                    arrayList = nv6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {rgbVar.L1.C0};
                if (fg7.s1(i21).l5()) {
                    arrayList2 = nv6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                zcb zcbVar2 = rgbVar.L1;
                if (TextUtils.equals(zcbVar2.C0, charSequenceArr[0]) && nv6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                zcbVar2.k = z;
                rgbVar.L1.C0 = new SpannableString(rgbVar.d1.getText());
                rgbVar.y();
                rgbVar.x();
                zcb zcbVar3 = rgbVar.L1;
                if (zcbVar3 != null && zcbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                rgbVar.P1 = i2;
                rgbVar.L1 = (zcb) rgbVar.I1.get(i20);
                rgbVar.N(0, 1);
                rgbVar.M(0, 1);
                rgbVar.e1.b.g3.O(false);
                rgbVar.d1.setText(rgbVar.L1.C0);
                return;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 23:
                b9c b9cVar = (b9c) this.c;
                int i22 = this.b;
                b9cVar.U0();
                b9cVar.X1 = i22;
                r8c.J0(b9cVar.W1);
                b9cVar.V0();
                return;
            case 24:
                Utilities.u(this.b + 1, (phc[]) this.c);
                return;
            case 25:
                ((tnc) this.c).w.C0(this.b);
                return;
            case 26:
                ppc ppcVar = (ppc) this.c;
                int i23 = this.b;
                ppcVar.G.setSignalBarCount(i23);
                zrc zrcVar = ppcVar.w;
                if (i23 <= 1) {
                    if (zrcVar.W != 3) {
                        zrcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zrcVar.I, 255);
                        zrcVar.P = ofInt;
                        ofInt.addUpdateListener(new xrc(zrcVar, (byte) 2));
                        zrcVar.P.setDuration(500L);
                        zrcVar.P.start();
                    }
                    ppcVar.G.c(true);
                    return;
                }
                if (zrcVar.W != 2) {
                    zrcVar.W = 2;
                    zrcVar.c();
                    ValueAnimator valueAnimator = zrcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        zrcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(zrcVar.I, 0);
                    zrcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new xrc(zrcVar, (byte) 0));
                    zrcVar.P.setDuration(500L);
                    zrcVar.P.start();
                }
                ppcVar.G.c(false);
                return;
            case 27:
                zsc zscVar2 = (zsc) this.c;
                int i24 = this.b;
                wsc wscVar = zscVar2.a;
                if (zscVar2.q0) {
                    if (i24 == 0) {
                        String trim = wscVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = wscVar.b;
                            wscVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.X7;
                            chatActivityEnterView.M2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = wscVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = wscVar.b;
                            wscVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.M2(trim2, new bw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (wscVar.c == 3 && wscVar.h != null && wscVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            wscVar.n = wscVar.H;
                            wscVar.H = null;
                            wscVar.h.setStyleIcon(null);
                            wscVar.h.setStyleLabel(null);
                            wscVar.h.r(wscVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (wscVar.h != null && wscVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ue6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i27 = i3;
                            for (int i28 = 0; i28 < I.length; i28++) {
                                arrayList5.add(ho3.t(I[i28]));
                                if (!y && i27 < 0 && DictationAsr.A(I[i28])) {
                                    i27 = i28 + 1;
                                }
                            }
                            rsc rscVar = new rsc(wscVar, I, (byte) 1);
                            c cVar3 = wscVar.b;
                            zsc zscVar3 = wscVar.h;
                            ArrayList x = wsc.x(I, y, rscVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(zscVar3.R);
                                if (!rectF2.isEmpty()) {
                                    xsc xscVar = new xsc(zscVar3, zscVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + zscVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + zscVar3.getTop());
                                    xscVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(xscVar, layoutParams);
                                    xscVar.post(new qt(cVar3, xscVar, new l25(zscVar3), arrayList5, x, i27, rscVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = wscVar.b;
                        if (wscVar.c == 2) {
                            cVar4.e();
                            ov1 ov1Var = cVar4.a.E3;
                            if (ov1Var != null) {
                                ov1Var.presentFragment(new rta());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = zscVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = zscVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!wscVar.n.trim().isEmpty() && (zscVar = wscVar.h) != null) {
                            c cVar5 = wscVar.b;
                            qsc qscVar = new qsc(wscVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                zscVar.l(rectF4);
                                xsc xscVar2 = new xsc(zscVar, zscVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + zscVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + zscVar.getTop());
                                xscVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(xscVar2, layoutParams2);
                                xscVar2.post(new wd7(cVar5, xscVar2, new qr9(zscVar, (byte) 18), qscVar, zscVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                bwc bwcVar = (bwc) this.c;
                int i29 = this.b;
                gl.d3(new ruc(bwcVar, i29, bwc.k(bwcVar.R, i29), (byte) 2));
                return;
            default:
                fxc fxcVar = (fxc) this.c;
                int i30 = this.b;
                if (fxcVar.r && !fxcVar.y && i30 == fxcVar.l0) {
                    fxcVar.postDelayed(fxcVar.m0, 500L);
                    return;
                }
                return;
        }
    }

    public yh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
