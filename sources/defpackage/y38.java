package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;
public final class y38 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public y38(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        boolean z;
        boolean z2;
        TLRPC.Chat M0;
        int i5;
        int i6;
        String M02;
        String a0;
        e41 Q;
        String str;
        ua8 ua8Var;
        ua8 ua8Var2;
        long j;
        int i7;
        int i8;
        fkb fkbVar;
        ykb ykbVar;
        ys1 ys1Var;
        String str2 = "";
        int i9 = 0;
        switch (this.a) {
            case 0:
                y48 y48Var = (y48) this.b;
                View view = (View) this.c;
                if (view instanceof r64) {
                    r64 r64Var = (r64) view;
                    r64Var.m();
                    y48Var.x0(r64Var, true);
                    return;
                }
                return;
            case 1:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, kh6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                i58 i58Var = (i58) this.b;
                i58Var.v = true;
                RectF f = i58Var.f();
                Object obj = i58Var.a.b;
                i58Var.w = new oy((ByteBuffer) i58Var.h(i58Var.f(), true, false, false).c, 0, f);
                i58Var.a(false);
                ((ni9) this.c).run();
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                nm2[] nm2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = nm2VarArr.length;
                while (i9 < length) {
                    nm2VarArr[i9].E(0.0f);
                    i9++;
                }
                runnable.run();
                return;
            case 4:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((k68) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747319;
                } else {
                    i = 2131747320;
                }
                c8Var.setText(kh6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232286;
                } else {
                    i2 = 2131232304;
                }
                c8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    bm.W3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 5:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 6:
                ((zkc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 7:
                w88 w88Var = (w88) this.b;
                eo7 eo7Var = (eo7) this.c;
                int[] iArr = w88Var.y;
                byte b = eo7Var.a;
                if (b == 2) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size = w88Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) w88Var.H.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    w88Var.G = tL_secureRequiredType;
                                    w88Var.T1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size2 = w88Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    w88Var.G = tL_secureRequiredType2;
                                    w88Var.T1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(w88Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size3 = w88Var.H.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    w88Var.G = tL_secureRequiredType3;
                                    w88Var.T1();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(w88Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size4 = w88Var.H.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size4) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) w88Var.H.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                w88Var.G = tL_secureRequiredType4;
                                w88Var.T1();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.b)) {
                    w88Var.Z[0].setText(eo7Var.b);
                }
                if (!TextUtils.isEmpty(eo7Var.d)) {
                    w88Var.Z[1].setText(eo7Var.d);
                }
                if (!TextUtils.isEmpty(eo7Var.c)) {
                    w88Var.Z[2].setText(eo7Var.c);
                }
                if (!TextUtils.isEmpty(eo7Var.e)) {
                    w88Var.Z[7].setText(eo7Var.e);
                }
                int i14 = eo7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            w88Var.x = "female";
                            w88Var.Z[4].setText(kh6.M0(2131747235, null));
                        }
                    } else {
                        w88Var.x = "male";
                        w88Var.Z[4].setText(kh6.M0(2131747174, null));
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.m)) {
                    String str3 = eo7Var.m;
                    w88Var.s = str3;
                    String str4 = (String) w88Var.Z0.get(str3);
                    if (str4 != null) {
                        w88Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(eo7Var.l)) {
                    String str5 = eo7Var.l;
                    w88Var.w = str5;
                    String str6 = (String) w88Var.Z0.get(str5);
                    if (str6 != null) {
                        w88Var.Z[6].setText(str6);
                    }
                }
                int i15 = eo7Var.k;
                if (i15 > 0 && eo7Var.j > 0 && eo7Var.i > 0) {
                    w88Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(eo7Var.j), Integer.valueOf(eo7Var.i)));
                }
                int i16 = eo7Var.h;
                if (i16 > 0 && (i3 = eo7Var.g) > 0 && (i4 = eo7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    w88Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(eo7Var.g), Integer.valueOf(eo7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                w88Var.Z[8].setText(kh6.M0(2131747160, null));
                return;
            case 8:
                w88 w88Var2 = (w88) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    w88Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        dk.u0(w88Var2.getParentActivity(), kh6.M0(2131743408, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(w88Var2.K);
                    w88Var2.V1();
                    if (w88Var2.a0[0].getVisibility() == 0) {
                        w88Var2.Z[0].requestFocus();
                        bm.H3(w88Var2.Z[0]);
                    }
                    if (w88Var2.O0 == 1) {
                        w88Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                w88 w88Var3 = (w88) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    w88Var3.g1 = true;
                    w88Var3.N0(true);
                    w88Var3.finishFragment();
                    return;
                }
                w88Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dk.u0(w88Var3.getParentActivity(), kh6.M0(2131743408, null), true);
                    return;
                } else {
                    w88Var3.P1(kh6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 10:
                ((r88) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 11:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
            case 12:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        s98 s98Var = pVar.e0;
                        if (s98Var != null) {
                            bm.r(s98Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    zw3 zw3Var = pVar.T;
                    try {
                        zw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    bm.D3(2.5f, zw3Var, null);
                    zw3 zw3Var2 = pVar.T;
                    zw3Var2.a.setText("");
                    zw3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = kh6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.L0(kh6.M0(2131689472, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                    return;
                } else {
                    pVar.L0(kh6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 13:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 14:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity != null) {
                    pVar2.b1 = true;
                    pVar2.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar2.c1;
                    boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z3 && (ua8Var2 = pVar2.a1) != null) {
                        ua8Var2.d(1);
                    }
                    pVar2.i0();
                    if (z3 && (ua8Var = pVar2.a1) != null) {
                        ua8Var.d(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    int i17 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = bkc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (i17 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str2 = M0.title;
                    }
                    long e0 = pVar2.e0();
                    if (z3) {
                        if (!z && !z2) {
                            i5 = 2131624224;
                        } else {
                            i5 = 2131624223;
                        }
                    } else {
                        i5 = 2131624118;
                    }
                    int i18 = i5;
                    if (!z3) {
                        M02 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744682;
                        } else if (z) {
                            i6 = 2131744690;
                        } else {
                            i6 = 2131744749;
                        }
                        M02 = kh6.M0(i6, null);
                    }
                    if (z3) {
                        if (z2) {
                            a0 = kh6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = kh6.K(str, (int) e0, ',', str2);
                        }
                    } else {
                        a0 = kh6.a0(null, null, 2131747067, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder V2 = bm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m41 b0 = m41.b0(S);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, V2, kh6.M0(2131743137, null), new l57((byte) 2, f0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, V2);
                            } else {
                                Q = b0.Q(i18, 36, V2);
                            }
                        }
                        Q.s = false;
                        Q.j = 5000;
                        if (messageArr[0] != null) {
                            n93 n93Var = new n93(pVar2, Q, z, messageArr, (byte) 4);
                            i31 i31Var = Q.e;
                            if (i31Var != null) {
                                i31Var.setOnClickListener(n93Var);
                            }
                        }
                        Q.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                glc glcVar = pVar3.e1;
                if (glcVar != null) {
                    glcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                dz2 dz2Var = pVar3.r;
                if (dz2Var != null) {
                    dz2Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new lw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str8 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str8;
                    webView2.loadUrl(str8);
                }
                pVar3.b1 = true;
                pVar3.g1 = 3;
                ua8 ua8Var3 = pVar3.a1;
                if (ua8Var3 != null) {
                    ua8Var3.d(3);
                    return;
                }
                return;
            case 16:
                bc8 bc8Var = (bc8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size5 = arrayList.size();
                while (i9 < size5) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    xi7 messagesController = bc8Var.getMessagesController();
                    messagesController.z4++;
                    messagesController.A4++;
                    bc8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new id7(messagesController, (byte) 26));
                }
                return;
            case 17:
                ie8 ie8Var = (ie8) this.b;
                yl5 yl5Var = (yl5) this.c;
                ie8Var.removeView(yl5Var);
                if (ie8Var.D1 == yl5Var) {
                    ie8Var.D1 = null;
                    return;
                }
                return;
            case 18:
                ie8 ie8Var2 = (ie8) this.b;
                gkb D = gkb.D((Activity) this.c, ie8Var2.c2);
                k40 k40Var = ie8Var2.m2;
                if (k40Var != null && (ykbVar = (ykb) k40Var.c) != null) {
                    j = ykbVar.currentPosition;
                } else {
                    j = 0;
                }
                File f2 = ie8Var2.o1.f();
                TL_stories.StoryItem storyItem = ie8Var2.o1.a;
                pgb pgbVar = new pgb();
                pgbVar.n = true;
                pgbVar.t = storyItem.media;
                int i19 = pgbVar.a;
                pgbVar.q = xi7.s1(i19).y1(storyItem.dialogId);
                pgbVar.r = storyItem.id;
                pgbVar.s = storyItem.caption;
                pgbVar.L = f2;
                pgbVar.M = false;
                pgbVar.k0 = 720;
                pgbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                    pgbVar.K = false;
                    if (f2 != null) {
                        pgbVar.h(f2.getAbsolutePath());
                    }
                } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                    pgbVar.K = true;
                    TLRPC.Document document = messageMedia2.document;
                    if (document != null && document.attributes != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i20);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    pgbVar.k0 = documentAttribute.w;
                                    pgbVar.l0 = documentAttribute.h;
                                    pgbVar.i = documentAttribute.duration;
                                } else {
                                    i20++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str9 = storyItem.firstFramePath;
                        if (str9 != null) {
                            pgbVar.N = str9;
                        } else if (document2.thumbs != null) {
                            for (int i21 = 0; i21 < storyItem.media.document.thumbs.size(); i21++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i21);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    pgbVar.O = vs5.B(null, photoSize.bytes);
                                } else {
                                    hf4.H(i19);
                                    File L = hf4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        pgbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                pgbVar.z();
                pgbVar.e(storyItem);
                zjb d = bkb.d(ie8Var2.j0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i22 = D.c;
                if (!D.d) {
                    if (xi7.s1(i22).x2()) {
                        i5.b(i22);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (fkbVar = D.n) != null && fkbVar.getParent() == null) {
                            bm.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = pgbVar;
                        mib.a(i22, pgbVar);
                        pgb pgbVar2 = D.L1;
                        if (pgbVar2 != null && pgbVar2.K) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        D.P1 = i7;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            Point point = bm.q;
                            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                        }
                        D.r.c();
                        tjb tjbVar = D.i0;
                        boolean z4 = D.K;
                        if (!z4 && z4) {
                            i8 = -14737633;
                        } else {
                            i8 = 0;
                        }
                        tjbVar.setBackgroundColor(i8);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        bm.h2(D.b);
                        pgb pgbVar3 = D.L1;
                        if (pgbVar3 != null) {
                            D.d1.setText(pgbVar3.C0);
                        }
                        D.K(new pib(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new pc8(ie8Var2, (byte) 12);
                D.S = new q75(ie8Var2, D, (byte) 1);
                return;
            case 19:
                ((qkb) ((de8) this.b).x.q1).h(new ys8(((zkb) this.c).f, 14, false));
                return;
            case 20:
                ((qh8) this.b).s((Bitmap) this.c);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                kj5.U0(photoViewer.F, photoViewer.l4, (g83) this.c, null);
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                pj8 pj8Var = (pj8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (pj8Var.getWindow() != null) {
                    pj8Var.r0(true);
                    kw1 kw1Var = photoViewer2.k4;
                    if (kw1Var != null && (ys1Var = kw1Var.a0) != null) {
                        ys1Var.M0(false);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                ((ddc) this.b).a((Bitmap) this.c);
                return;
            case 24:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                dk8 dk8Var = (dk8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                dk8Var.e.h();
                dk8Var.c.postRunnable(new lm6((byte) 2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 25:
                fn fnVar = (fn) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                ArrayList arrayList2 = fnVar.h;
                cn cnVar = fnVar.n;
                if (cnVar != null) {
                    arrayList2.add(cnVar);
                }
                cn cnVar2 = fnVar.r;
                if (cnVar2 != null) {
                    arrayList2.add(cnVar2);
                }
                cn cnVar3 = fnVar.s;
                if (cnVar3 != null) {
                    arrayList2.add(cnVar3);
                }
                fnVar.n = new cn(bitmap);
                fnVar.r = null;
                fnVar.s = null;
                fnVar.t();
                return;
            case 26:
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ((sj8) this.b).c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                yk8 yk8Var = photoViewer4.F2;
                if (yk8Var != null) {
                    yk8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 27:
                zj8 zj8Var = (zj8) this.b;
                doc docVar = (doc) this.c;
                if (docVar.U() > 0 && docVar.S() >= docVar.U() - 590) {
                    zj8Var.a.f0.invalidate();
                    return;
                }
                return;
            case 28:
                s sVar = (s) this.b;
                dk8 dk8Var2 = (dk8) this.c;
                dk8Var2.e.h();
                dk8Var2.c.postRunnable(new lm6((byte) 2));
                try {
                    sVar.b.f0.removeView(dk8Var2);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                ((v) this.b).r.r7.d();
                ((AnimatorSet) this.c).start();
                return;
        }
    }
}
