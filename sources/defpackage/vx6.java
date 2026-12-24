package defpackage;

import android.hardware.Camera;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public final class vx6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public vx6(yx2 yx2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = yx2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        int i2;
        boolean z4;
        ?? r2;
        boolean z5;
        int i3;
        String lowerCase;
        String lowerCase2;
        String str2;
        String str3;
        ArrayList arrayList;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                uz6 uz6Var = (uz6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                ArrayList arrayList3 = (ArrayList) this.h;
                kp6 kp6Var = (kp6) this.n;
                kp6 kp6Var2 = (kp6) this.r;
                uz6Var.getMessagesController().m4((ArrayList) this.d, z7);
                uz6Var.getMessagesController().f4((ArrayList) this.e, z7);
                int size = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i4);
                    if ((fc7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = uz6Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList3.add(new fc7(i7, message, kp6Var, kp6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                bm.g3(new gy6(uz6Var, arrayList3, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                yx2 yx2Var = (yx2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList4 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                yx2Var.a0 = (HashMap) this.e;
                yx2Var.Z = (HashMap) this.f;
                yx2Var.e = false;
                yx2Var.r = true;
                if (z8) {
                    yx2Var.h = true;
                }
                if (!yx2Var.x.isEmpty() && yx2Var.h) {
                    yx2Var.c(yx2Var.x, null, null, null);
                    yx2Var.x.clear();
                }
                bm.g3(new mx2(yx2Var, hashMap, arrayList4, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new ex2(yx2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                l61 l61Var = (l61) this.c;
                c cVar = (c) this.d;
                pb5 pb5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                kb5 kb5Var = (kb5) this.f;
                TextView textView = (TextView) this.h;
                mf0 mf0Var = (mf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    l61Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || l61Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList5 = pb5Var.d;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList5.get(i8);
                        i8++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            kb5Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = kb5Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !kb5Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                l61Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(wi6.V(null, null, 2131742631, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        mf0Var.q(gu5.p(vbd.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(wi6.a0(str, str, 2131742390, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748448;
                    } else {
                        i2 = 2131742380;
                    }
                    textView2.setText(wi6.M0(i2, str));
                    return;
                } else {
                    pb5Var.getClass();
                    if (pb5.w(kb5Var)) {
                        i = 2131742632;
                    } else {
                        i = 2131742634;
                    }
                    textView2.setText(wi6.M0(i, str));
                    return;
                }
            case 4:
                b97 b97Var = (b97) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                en7 en7Var = (en7) this.n;
                String str6 = (String) this.r;
                g97 g97Var = b97Var.W;
                if (str4.equals(b97Var.s0)) {
                    b97Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        b97Var.T(false, user, str4, str5);
                    } else if (g97Var != null) {
                        g97Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            en7Var.z1(str6, tL_messages_botResults);
                        }
                        b97Var.t0 = tL_messages_botResults.next_offset;
                        if (b97Var.U == null) {
                            b97Var.U = tL_messages_botResults.switch_pm;
                        }
                        b97Var.V = tL_messages_botResults.switch_webview;
                        int i9 = 0;
                        while (i9 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i9);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i9);
                                i9--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i9++;
                        }
                        if (b97Var.S != null && str5.length() != 0) {
                            b97Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                b97Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            b97Var.S = tL_messages_botResults.results;
                            b97Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        vn6 vn6Var = b97Var.q0;
                        if (vn6Var != null) {
                            bm.r(vn6Var);
                            r2 = 0;
                            b97Var.q0 = null;
                        } else {
                            r2 = 0;
                        }
                        b97Var.J = r2;
                        b97Var.B0 = r2;
                        b97Var.y = r2;
                        b97Var.E = r2;
                        b97Var.K = r2;
                        b97Var.R = r2;
                        b97Var.N = r2;
                        b97Var.O = r2;
                        b97Var.L = r2;
                        b97Var.Q = r2;
                        b97Var.p0 = false;
                        if (b97Var.S.isEmpty() && b97Var.U == null && b97Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        g97Var.a(z5);
                        if (z4) {
                            if (b97Var.U == null && b97Var.V == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            b97Var.g(((b97Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            b97Var.p((b97Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        b97Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                LinearLayout linearLayout = (LinearLayout) this.c;
                String str7 = (String) this.e;
                boolean z11 = this.b;
                HashSet hashSet = (HashSet) this.f;
                g16 g16Var = (g16) this.h;
                k0c k0cVar = (k0c) this.n;
                nv7 nv7Var = (nv7) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = bic.n();
                if (lowerCase3.isEmpty()) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(str7);
                    if (z11) {
                        int size3 = n.size();
                        int i10 = 0;
                        str2 = null;
                        while (i10 < size3) {
                            Object obj2 = n.get(i10);
                            i10++;
                            shc shcVar = (shc) obj2;
                            if (hashSet.contains(shcVar.a) && !arrayList6.contains(shcVar.a)) {
                                arrayList6.add(shcVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = bic.o(str2);
                    int size4 = o.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = o.get(i11);
                        i11++;
                        shc shcVar2 = (shc) obj3;
                        ArrayList arrayList7 = o;
                        String str8 = shcVar2.a;
                        if (str8 != null && !arrayList6.contains(str8)) {
                            arrayList6.add(shcVar2.a);
                        }
                        o = arrayList7;
                    }
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList6.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        String H0 = qgc.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList6;
                            str3 = H0;
                        } else {
                            ArrayList arrayList8 = arrayList6;
                            str3 = str9;
                            arrayList = arrayList8;
                        }
                        e9f.a(g16Var, linearLayout, k0cVar, str3, H0, z11, hashSet, str7, nv7Var);
                        hashSet2.add(str3);
                        arrayList6 = arrayList;
                    }
                    if (!arrayList6.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), k0cVar), o6f.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj5 = n.get(i13);
                    i13++;
                    shc shcVar3 = (shc) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(shcVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = shcVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = shcVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = shcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        e9f.a(g16Var, linearLayout, k0cVar, shcVar3.a, shcVar3.b, z11, hashSet, str7, nv7Var);
                    }
                }
                return;
            default:
                pia piaVar = (pia) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                fc7 fc7Var = (fc7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                zv1 zv1Var = (zv1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.f0(password);
                    piaVar.m0(z12, fc7Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, zv1Var);
                    return;
                }
                return;
        }
    }

    public vx6(pia piaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var) {
        this.a = (byte) 6;
        this.c = piaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = fc7Var;
        this.n = keyboardButtonProto;
        this.r = zv1Var;
    }

    public vx6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = serializable;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable2;
        this.n = obj4;
        this.r = obj5;
    }

    public vx6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = serializable;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }

    public vx6(boolean z, l61 l61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, kb5 kb5Var, TextView textView, mf0 mf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = l61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = kb5Var;
        this.h = textView;
        this.n = mf0Var;
        this.r = textView2;
    }
}
