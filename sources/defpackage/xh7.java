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
public final class xh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public xh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        nh8 nh8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        etc etcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((qn1) this.c).a(this.b);
                return;
            case 1:
                int i5 = this.b;
                hq7 hq7Var = (hq7) ((mn0) this.c).c;
                hq7Var.Q0(i5, true);
                if (i5 == 0) {
                    hq7Var.P0();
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
                ((zu7) this.c).a(Integer.valueOf(this.b));
                return;
            case 4:
                ((wx7) this.c).A0(this.b);
                return;
            case 5:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dgc.h(i7).n);
                ((wn5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (nh8Var = photoViewer.f0) != null) {
                    nh8Var.invalidate();
                    gl.e3(new xh7(photoViewer, i9, (byte) 6), 100L);
                    return;
                }
                return;
            case 7:
                ci8 ci8Var = (ci8) this.c;
                int i10 = this.b;
                ah8 ah8Var = ci8Var.a;
                TextView textView = ah8Var.e;
                sb sbVar = ah8Var.h;
                RadialProgressView radialProgressView = ah8Var.n;
                TextView textView2 = ah8Var.d;
                textView.setVisibility(8);
                ah8Var.f.setVisibility(8);
                LinearLayout linearLayout = ah8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new bi8(ci8Var, (byte) 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new bi8(ci8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ue6.M0(2131742379, null));
                                return;
                            }
                        }
                        textView2.setText(ue6.M0(2131742380, null));
                        textView.setText(ue6.M0(2131742378, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new yu7(ci8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(ue6.M0(2131742382, null));
                    return;
                }
                textView2.setText(ue6.M0(2131742381, null));
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131746364, null);
                alertDialog$Builder.a.U = ue6.M0(2131746365, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new vg(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 9:
                ow8 ow8Var = (ow8) this.c;
                int i12 = this.b;
                ow8Var.h.e.getNotificationCenter().n(ow8Var.h.e, 108);
                ProfileActivity profileActivity2 = ow8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    y01.u(ow8Var.getContext(), ow8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    fg7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.v4(0L, str);
                }
                ow8Var.h.e.getNotificationCenter().b(ow8Var.h.e, 108);
                ow8Var.h.e.Z3(false, false);
                return;
            case 10:
                i29 i29Var = (i29) this.c;
                int i13 = this.b;
                gl.u1(i29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = i29Var.a;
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
                s69 s69Var = (s69) this.c;
                int i14 = this.b;
                s69Var.W0 = false;
                if (s69Var.X0) {
                    s69Var.x(true);
                    return;
                }
                s69Var.b1 = i14;
                s69Var.D();
                s69Var.s();
                return;
            case 13:
                int i15 = this.b;
                t96 t96Var = ((aa9) this.c).e;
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
                xj9 xj9Var = (xj9) this.c;
                int i16 = this.b;
                ak9 ak9Var = xj9Var.f;
                if (xj9Var.c && ak9Var.F != null && ak9Var.a != null) {
                    xj9Var.d = true;
                    xj9Var.a.n(false);
                    try {
                        xj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yj9 yj9Var = ak9Var.F;
                    xk0 xk0Var = ak9Var.a;
                    in9 in9Var = ((an9) yj9Var).a;
                    in9Var.q3(false);
                    in9Var.p3.F(new fn9(in9Var, xk0Var, i16), xj9Var);
                    return;
                }
                return;
            case 15:
                int i17 = this.b;
                dt9 dt9Var = ((ts9) this.c).N;
                if (dt9Var != null && dt9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    dt9Var.s = i;
                    dt9Var.v();
                    return;
                }
                return;
            case 16:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        or7.e().k(296, 1, ue6.M0(2131743478, null));
                    } else if (i18 == 2) {
                        or7.f(k5Var.a).k(315, 6);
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
                sessionsActivity.r0();
                vfa vfaVar = sessionsActivity.a;
                if (vfaVar != null) {
                    vfaVar.f();
                    return;
                }
                return;
            case 18:
                ConnectionsManager.getInstance(((j2b) this.c).a).cancelRequest(this.b, true);
                return;
            case 19:
                or7.f(this.b).k(217, Boolean.FALSE);
                ((m8b) this.c).i();
                return;
            case 20:
                ebb ebbVar = (ebb) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = ebbVar.g;
                ebbVar.u(arrayList3);
                vz0 vz0Var = ebbVar.J;
                Collections.sort(arrayList3, vz0Var);
                ArrayList arrayList4 = ebbVar.h;
                ebbVar.u(arrayList4);
                Collections.sort(arrayList4, vz0Var);
                or7.f(i19).k(328, new Object[0]);
                return;
            case 21:
                vgb vgbVar = (vgb) this.c;
                int i20 = this.b;
                int i21 = vgbVar.c;
                vgbVar.k();
                vgbVar.Y1 = false;
                ddb ddbVar = vgbVar.L1;
                File file = ddbVar.O0;
                if (file != null) {
                    file.delete();
                    ddbVar = vgbVar.L1;
                    ddbVar.O0 = null;
                }
                vgbVar.W(ddbVar, true);
                CharSequence[] charSequenceArr = {vgbVar.d1.getText()};
                if (fg7.s1(i21).l5()) {
                    arrayList = nv6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {vgbVar.L1.C0};
                if (fg7.s1(i21).l5()) {
                    arrayList2 = nv6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                ddb ddbVar2 = vgbVar.L1;
                if (TextUtils.equals(ddbVar2.C0, charSequenceArr[0]) && nv6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                ddbVar2.k = z;
                vgbVar.L1.C0 = new SpannableString(vgbVar.d1.getText());
                vgbVar.y();
                vgbVar.x();
                ddb ddbVar3 = vgbVar.L1;
                if (ddbVar3 != null && ddbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                vgbVar.P1 = i2;
                vgbVar.L1 = (ddb) vgbVar.I1.get(i20);
                vgbVar.N(0, 1);
                vgbVar.M(0, 1);
                vgbVar.e1.b.g3.O(false);
                vgbVar.d1.setText(vgbVar.L1.C0);
                return;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 23:
                g9c g9cVar = (g9c) this.c;
                int i22 = this.b;
                g9cVar.U0();
                g9cVar.X1 = i22;
                w8c.J0(g9cVar.W1);
                g9cVar.V0();
                return;
            case 24:
                Utilities.u(this.b + 1, (vhc[]) this.c);
                return;
            case 25:
                ((aoc) this.c).w.C0(this.b);
                return;
            case 26:
                vpc vpcVar = (vpc) this.c;
                int i23 = this.b;
                vpcVar.G.setSignalBarCount(i23);
                esc escVar = vpcVar.w;
                if (i23 <= 1) {
                    if (escVar.W != 3) {
                        escVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(escVar.I, 255);
                        escVar.P = ofInt;
                        ofInt.addUpdateListener(new csc(escVar, (byte) 2));
                        escVar.P.setDuration(500L);
                        escVar.P.start();
                    }
                    vpcVar.G.c(true);
                    return;
                }
                if (escVar.W != 2) {
                    escVar.W = 2;
                    escVar.c();
                    ValueAnimator valueAnimator = escVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        escVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(escVar.I, 0);
                    escVar.P = ofInt2;
                    ofInt2.addUpdateListener(new csc(escVar, (byte) 0));
                    escVar.P.setDuration(500L);
                    escVar.P.start();
                }
                vpcVar.G.c(false);
                return;
            case 27:
                etc etcVar2 = (etc) this.c;
                int i24 = this.b;
                btc btcVar = etcVar2.a;
                if (etcVar2.q0) {
                    if (i24 == 0) {
                        String trim = btcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = btcVar.b;
                            btcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = btcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = btcVar.b;
                            btcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new bw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (btcVar.c == 3 && btcVar.h != null && btcVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            btcVar.n = btcVar.H;
                            btcVar.H = null;
                            btcVar.h.setStyleIcon(null);
                            btcVar.h.setStyleLabel(null);
                            btcVar.h.r(btcVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (btcVar.h != null && btcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ue6.M0(2131744980, null));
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
                            wsc wscVar = new wsc(btcVar, I, (byte) 1);
                            c cVar3 = btcVar.b;
                            etc etcVar3 = btcVar.h;
                            ArrayList x = btc.x(I, y, wscVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(etcVar3.R);
                                if (!rectF2.isEmpty()) {
                                    ctc ctcVar = new ctc(etcVar3, etcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + etcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + etcVar3.getTop());
                                    ctcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(ctcVar, layoutParams);
                                    ctcVar.post(new qt(cVar3, ctcVar, new l25(etcVar3), arrayList5, x, i27, wscVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = btcVar.b;
                        if (btcVar.c == 2) {
                            cVar4.e();
                            ov1 ov1Var = cVar4.a.E3;
                            if (ov1Var != null) {
                                ov1Var.presentFragment(new vta());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = etcVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = etcVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!btcVar.n.trim().isEmpty() && (etcVar = btcVar.h) != null) {
                            c cVar5 = btcVar.b;
                            vsc vscVar = new vsc(btcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                etcVar.l(rectF4);
                                ctc ctcVar2 = new ctc(etcVar, etcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + etcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + etcVar.getTop());
                                ctcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(ctcVar2, layoutParams2);
                                ctcVar2.post(new wd7(cVar5, ctcVar2, new vr9(etcVar, (byte) 18), vscVar, etcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                fwc fwcVar = (fwc) this.c;
                int i29 = this.b;
                gl.d3(new ogc(fwcVar, i29, fwc.k(fwcVar.R, i29), (byte) 3));
                return;
            default:
                jxc jxcVar = (jxc) this.c;
                int i30 = this.b;
                if (jxcVar.r && !jxcVar.y && i30 == jxcVar.l0) {
                    jxcVar.postDelayed(jxcVar.m0, 500L);
                    return;
                }
                return;
        }
    }

    public xh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
