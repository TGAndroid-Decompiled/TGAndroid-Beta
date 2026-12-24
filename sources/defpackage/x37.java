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
public final class x37 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public x37(j03 j03Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = j03Var;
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
                x57 x57Var = (x57) this.c;
                boolean z7 = this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                ArrayList arrayList3 = (ArrayList) this.h;
                mv6 mv6Var = (mv6) this.n;
                mv6 mv6Var2 = (mv6) this.r;
                x57Var.getMessagesController().o4((ArrayList) this.d, z7);
                x57Var.getMessagesController().h4((ArrayList) this.e, z7);
                int size = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i4);
                    if ((fi7.r1(message) instanceof TLRPC.TL_messageMediaDocument) || (fi7.r1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = x57Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList3.add(new fi7(i7, message, mv6Var, mv6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                cn.g3(new i47(x57Var, arrayList3, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                j03 j03Var = (j03) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList4 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                j03Var.d0 = (HashMap) this.e;
                j03Var.c0 = (HashMap) this.f;
                j03Var.e = false;
                j03Var.r = true;
                if (z8) {
                    j03Var.h = true;
                }
                if (!j03Var.x.isEmpty() && j03Var.h) {
                    j03Var.c(j03Var.x, null, null, null);
                    j03Var.x.clear();
                }
                cn.g3(new wz2(j03Var, hashMap, arrayList4, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new oz2(j03Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                f81 f81Var = (f81) this.c;
                c cVar = (c) this.d;
                fh5 fh5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                ah5 ah5Var = (ah5) this.f;
                TextView textView = (TextView) this.h;
                yg0 yg0Var = (yg0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    f81Var.setEnabled((!cVar.R() || cVar.A() == null || cVar.G() == null || f81Var.U) ? false : false);
                    return;
                }
                ArrayList arrayList5 = fh5Var.d;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList5.get(i8);
                        i8++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            ah5Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = ah5Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !ah5Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f81Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(xo6.V(null, null, 2131742600, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        yg0Var.q(xz5.p(kld.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(xo6.a0(str, str, 2131742359, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748415;
                    } else {
                        i2 = 2131742349;
                    }
                    textView2.setText(xo6.M0(i2, str));
                    return;
                } else {
                    fh5Var.getClass();
                    if (fh5.w(ah5Var)) {
                        i = 2131742601;
                    } else {
                        i = 2131742603;
                    }
                    textView2.setText(xo6.M0(i, str));
                    return;
                }
            case 4:
                cf7 cf7Var = (cf7) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                et7 et7Var = (et7) this.n;
                String str6 = (String) this.r;
                hf7 hf7Var = cf7Var.Z;
                if (str4.equals(cf7Var.v0)) {
                    cf7Var.y0 = 0;
                    if (z10 && tLObject == null) {
                        cf7Var.T(false, user, str4, str5);
                    } else if (hf7Var != null) {
                        hf7Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            et7Var.z1(str6, tL_messages_botResults);
                        }
                        cf7Var.w0 = tL_messages_botResults.next_offset;
                        if (cf7Var.X == null) {
                            cf7Var.X = tL_messages_botResults.switch_pm;
                        }
                        cf7Var.Y = tL_messages_botResults.switch_webview;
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
                        if (cf7Var.V != null && str5.length() != 0) {
                            cf7Var.V.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                cf7Var.w0 = "";
                            }
                            z4 = true;
                        } else {
                            cf7Var.V = tL_messages_botResults.results;
                            cf7Var.B0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        yt6 yt6Var = cf7Var.t0;
                        if (yt6Var != null) {
                            cn.r(yt6Var);
                            r2 = 0;
                            cf7Var.t0 = null;
                        } else {
                            r2 = 0;
                        }
                        cf7Var.M = r2;
                        cf7Var.E0 = r2;
                        cf7Var.y = r2;
                        cf7Var.H = r2;
                        cf7Var.N = r2;
                        cf7Var.U = r2;
                        cf7Var.Q = r2;
                        cf7Var.R = r2;
                        cf7Var.O = r2;
                        cf7Var.T = r2;
                        cf7Var.s0 = false;
                        if (cf7Var.V.isEmpty() && cf7Var.X == null && cf7Var.Y == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        hf7Var.a(z5);
                        if (z4) {
                            if (cf7Var.X == null && cf7Var.Y == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            cf7Var.g(((cf7Var.V.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            cf7Var.p((cf7Var.V.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        cf7Var.f();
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
                g76 g76Var = (g76) this.h;
                h8c h8cVar = (h8c) this.n;
                x18 x18Var = (x18) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = hqc.n();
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
                            zpc zpcVar = (zpc) obj2;
                            if (hashSet.contains(zpcVar.a) && !arrayList6.contains(zpcVar.a)) {
                                arrayList6.add(zpcVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = hqc.o(str2);
                    int size4 = o.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = o.get(i11);
                        i11++;
                        zpc zpcVar2 = (zpc) obj3;
                        ArrayList arrayList7 = o;
                        String str8 = zpcVar2.a;
                        if (str8 != null && !arrayList6.contains(str8)) {
                            arrayList6.add(zpcVar2.a);
                        }
                        o = arrayList7;
                    }
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList6.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        String H0 = voc.H0(str9);
                        if (H0 == null) {
                            H0 = str9;
                            arrayList = arrayList6;
                            str3 = H0;
                        } else {
                            ArrayList arrayList8 = arrayList6;
                            str3 = str9;
                            arrayList = arrayList8;
                        }
                        ejf.a(g76Var, linearLayout, h8cVar, str3, H0, z11, hashSet, str7, x18Var);
                        hashSet2.add(str3);
                        arrayList6 = arrayList;
                    }
                    if (!arrayList6.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), h8cVar), mgf.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj5 = n.get(i13);
                    i13++;
                    zpc zpcVar3 = (zpc) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(zpcVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = zpcVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = zpcVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = zpcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        ejf.a(g76Var, linearLayout, h8cVar, zpcVar3.a, zpcVar3.b, z11, hashSet, str7, x18Var);
                    }
                }
                return;
            default:
                eqa eqaVar = (eqa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                fi7 fi7Var = (fi7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                yx1 yx1Var = (yx1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    eqaVar.m0(z12, fi7Var, keyboardButtonProto, twoStepVerificationActivity.l0(), twoStepVerificationActivity, yx1Var);
                    return;
                }
                return;
        }
    }

    public x37(eqa eqaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yx1 yx1Var) {
        this.a = (byte) 6;
        this.c = eqaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = fi7Var;
        this.n = keyboardButtonProto;
        this.r = yx1Var;
    }

    public x37(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public x37(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public x37(boolean z, f81 f81Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, ah5 ah5Var, TextView textView, yg0 yg0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = f81Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = ah5Var;
        this.h = textView;
        this.n = yg0Var;
        this.r = textView2;
    }
}
