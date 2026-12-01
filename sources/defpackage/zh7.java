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
public final class zh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public zh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        mh8 mh8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        ctc ctcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((qn1) this.c).a(this.b);
                return;
            case 1:
                int i5 = this.b;
                gq7 gq7Var = (gq7) ((mn0) this.c).c;
                gq7Var.K0(i5, true);
                if (i5 == 0) {
                    gq7Var.J0();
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
                ((yu7) this.c).a(Integer.valueOf(this.b));
                return;
            case 4:
                ((vx7) this.c).A0(this.b);
                return;
            case 5:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(i7).n);
                ((xn5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (mh8Var = photoViewer.f0) != null) {
                    mh8Var.invalidate();
                    gl.e3(new zh7(photoViewer, i9, (byte) 6), 100L);
                    return;
                }
                return;
            case 7:
                bi8 bi8Var = (bi8) this.c;
                int i10 = this.b;
                zg8 zg8Var = bi8Var.a;
                TextView textView = zg8Var.e;
                sb sbVar = zg8Var.h;
                RadialProgressView radialProgressView = zg8Var.n;
                TextView textView2 = zg8Var.d;
                textView.setVisibility(8);
                zg8Var.f.setVisibility(8);
                LinearLayout linearLayout = zg8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ai8(bi8Var, (byte) 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ai8(bi8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ve6.M0(2131742381, null));
                                return;
                            }
                        }
                        textView2.setText(ve6.M0(2131742382, null));
                        textView.setText(ve6.M0(2131742380, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new xu7(bi8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(ve6.M0(2131742384, null));
                    return;
                }
                textView2.setText(ve6.M0(2131742383, null));
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131746366, null);
                alertDialog$Builder.a.U = ve6.M0(2131746367, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new vg(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 9:
                nw8 nw8Var = (nw8) this.c;
                int i12 = this.b;
                nw8Var.h.e.getNotificationCenter().n(nw8Var.h.e, 108);
                ProfileActivity profileActivity2 = nw8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    y01.u(nw8Var.getContext(), nw8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    fg7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.v4(0L, str);
                }
                nw8Var.h.e.getNotificationCenter().b(nw8Var.h.e, 108);
                nw8Var.h.e.Y3(false, false);
                return;
            case 10:
                h29 h29Var = (h29) this.c;
                int i13 = this.b;
                gl.u1(h29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = h29Var.a;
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
                q69 q69Var = (q69) this.c;
                int i14 = this.b;
                q69Var.W0 = false;
                if (q69Var.X0) {
                    q69Var.x(true);
                    return;
                }
                q69Var.b1 = i14;
                q69Var.D();
                q69Var.s();
                return;
            case 13:
                int i15 = this.b;
                t96 t96Var = ((y99) this.c).e;
                try {
                    if (t96Var.getLayout().getLineForOffset(i15) == 0) {
                        t96Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 14:
                wj9 wj9Var = (wj9) this.c;
                int i16 = this.b;
                zj9 zj9Var = wj9Var.f;
                if (wj9Var.c && zj9Var.F != null && zj9Var.a != null) {
                    wj9Var.d = true;
                    wj9Var.a.n(false);
                    try {
                        wj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    xj9 xj9Var = zj9Var.F;
                    xk0 xk0Var = zj9Var.a;
                    hn9 hn9Var = ((zm9) xj9Var).a;
                    hn9Var.q3(false);
                    hn9Var.p3.F(new en9(hn9Var, xk0Var, i16), wj9Var);
                    return;
                }
                return;
            case 15:
                int i17 = this.b;
                ct9 ct9Var = ((ss9) this.c).N;
                if (ct9Var != null && ct9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    ct9Var.s = i;
                    ct9Var.v();
                    return;
                }
                return;
            case 16:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        nr7.e().k(296, 1, ve6.M0(2131743480, null));
                    } else if (i18 == 2) {
                        nr7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.q0();
                ufa ufaVar = sessionsActivity.a;
                if (ufaVar != null) {
                    ufaVar.f();
                    return;
                }
                return;
            case 18:
                ConnectionsManager.getInstance(((i2b) this.c).a).cancelRequest(this.b, true);
                return;
            case 19:
                nr7.f(this.b).k(217, Boolean.FALSE);
                ((l8b) this.c).i();
                return;
            case 20:
                dbb dbbVar = (dbb) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = dbbVar.g;
                dbbVar.u(arrayList3);
                vz0 vz0Var = dbbVar.J;
                Collections.sort(arrayList3, vz0Var);
                ArrayList arrayList4 = dbbVar.h;
                dbbVar.u(arrayList4);
                Collections.sort(arrayList4, vz0Var);
                nr7.f(i19).k(328, new Object[0]);
                return;
            case 21:
                ugb ugbVar = (ugb) this.c;
                int i20 = this.b;
                int i21 = ugbVar.c;
                ugbVar.k();
                ugbVar.Y1 = false;
                cdb cdbVar = ugbVar.L1;
                File file = cdbVar.O0;
                if (file != null) {
                    file.delete();
                    cdbVar = ugbVar.L1;
                    cdbVar.O0 = null;
                }
                ugbVar.W(cdbVar, true);
                CharSequence[] charSequenceArr = {ugbVar.d1.getText()};
                if (fg7.s1(i21).l5()) {
                    arrayList = ov6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {ugbVar.L1.C0};
                if (fg7.s1(i21).l5()) {
                    arrayList2 = ov6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                cdb cdbVar2 = ugbVar.L1;
                if (TextUtils.equals(cdbVar2.C0, charSequenceArr[0]) && ov6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                cdbVar2.k = z;
                ugbVar.L1.C0 = new SpannableString(ugbVar.d1.getText());
                ugbVar.y();
                ugbVar.x();
                cdb cdbVar3 = ugbVar.L1;
                if (cdbVar3 != null && cdbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ugbVar.P1 = i2;
                ugbVar.L1 = (cdb) ugbVar.I1.get(i20);
                ugbVar.N(0, 1);
                ugbVar.M(0, 1);
                ugbVar.e1.b.g3.O(false);
                ugbVar.d1.setText(ugbVar.L1.C0);
                return;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 23:
                e9c e9cVar = (e9c) this.c;
                int i22 = this.b;
                e9cVar.U0();
                e9cVar.X1 = i22;
                u8c.J0(e9cVar.W1);
                e9cVar.V0();
                return;
            case 24:
                Utilities.u(this.b + 1, (shc[]) this.c);
                return;
            case 25:
                ((wnc) this.c).w.C0(this.b);
                return;
            case 26:
                spc spcVar = (spc) this.c;
                int i23 = this.b;
                spcVar.G.setSignalBarCount(i23);
                csc cscVar = spcVar.w;
                if (i23 <= 1) {
                    if (cscVar.W != 3) {
                        cscVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(cscVar.I, 255);
                        cscVar.P = ofInt;
                        ofInt.addUpdateListener(new asc(cscVar, (byte) 2));
                        cscVar.P.setDuration(500L);
                        cscVar.P.start();
                    }
                    spcVar.G.c(true);
                    return;
                }
                if (cscVar.W != 2) {
                    cscVar.W = 2;
                    cscVar.c();
                    ValueAnimator valueAnimator = cscVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        cscVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(cscVar.I, 0);
                    cscVar.P = ofInt2;
                    ofInt2.addUpdateListener(new asc(cscVar, (byte) 0));
                    cscVar.P.setDuration(500L);
                    cscVar.P.start();
                }
                spcVar.G.c(false);
                return;
            case 27:
                ctc ctcVar2 = (ctc) this.c;
                int i24 = this.b;
                zsc zscVar = ctcVar2.a;
                if (ctcVar2.q0) {
                    if (i24 == 0) {
                        String trim = zscVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = zscVar.b;
                            zscVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.X7;
                            chatActivityEnterView.M2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = zscVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = zscVar.b;
                            zscVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.M2(trim2, new bw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (zscVar.c == 3 && zscVar.h != null && zscVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            zscVar.n = zscVar.H;
                            zscVar.H = null;
                            zscVar.h.setStyleIcon(null);
                            zscVar.h.setStyleLabel(null);
                            zscVar.h.r(zscVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (zscVar.h != null && zscVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ve6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i27 = i3;
                            for (int i28 = 0; i28 < I.length; i28++) {
                                arrayList5.add(io3.t(I[i28]));
                                if (!y && i27 < 0 && DictationAsr.A(I[i28])) {
                                    i27 = i28 + 1;
                                }
                            }
                            usc uscVar = new usc(zscVar, I, (byte) 1);
                            c cVar3 = zscVar.b;
                            ctc ctcVar3 = zscVar.h;
                            ArrayList x = zsc.x(I, y, uscVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(ctcVar3.R);
                                if (!rectF2.isEmpty()) {
                                    atc atcVar = new atc(ctcVar3, ctcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + ctcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + ctcVar3.getTop());
                                    atcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(atcVar, layoutParams);
                                    atcVar.post(new qt(cVar3, atcVar, new m25(ctcVar3), arrayList5, x, i27, uscVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = zscVar.b;
                        if (zscVar.c == 2) {
                            cVar4.e();
                            ov1 ov1Var = cVar4.a.E3;
                            if (ov1Var != null) {
                                ov1Var.presentFragment(new uta());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = ctcVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = ctcVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!zscVar.n.trim().isEmpty() && (ctcVar = zscVar.h) != null) {
                            c cVar5 = zscVar.b;
                            tsc tscVar = new tsc(zscVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                ctcVar.l(rectF4);
                                atc atcVar2 = new atc(ctcVar, ctcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + ctcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + ctcVar.getTop());
                                atcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(atcVar2, layoutParams2);
                                atcVar2.post(new wd7(cVar5, atcVar2, new tr9(ctcVar, (byte) 18), tscVar, ctcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                ewc ewcVar = (ewc) this.c;
                int i29 = this.b;
                gl.d3(new uuc(ewcVar, i29, ewc.k(ewcVar.R, i29), (byte) 2));
                return;
            default:
                ixc ixcVar = (ixc) this.c;
                int i30 = this.b;
                if (ixcVar.r && !ixcVar.y && i30 == ixcVar.l0) {
                    ixcVar.postDelayed(ixcVar.m0, 500L);
                    return;
                }
                return;
        }
    }

    public zh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
