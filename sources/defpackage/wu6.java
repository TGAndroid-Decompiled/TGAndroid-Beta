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
public final class wu6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public wu6(ix2 ix2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = ix2Var;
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
                sw6 sw6Var = (sw6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList2 = (ArrayList) this.f;
                ArrayList arrayList3 = (ArrayList) this.h;
                lm6 lm6Var = (lm6) this.n;
                lm6 lm6Var2 = (lm6) this.r;
                sw6Var.getMessagesController().k4((ArrayList) this.d, z7);
                sw6Var.getMessagesController().d4((ArrayList) this.e, z7);
                int size = arrayList2.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i4);
                    if ((e97.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (e97.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = sw6Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList3.add(new e97(i7, message, lm6Var, lm6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                pl.e3(new hv6(sw6Var, arrayList3, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                ix2 ix2Var = (ix2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList4 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                ix2Var.a0 = (HashMap) this.e;
                ix2Var.Z = (HashMap) this.f;
                ix2Var.e = false;
                ix2Var.r = true;
                if (z8) {
                    ix2Var.h = true;
                }
                if (!ix2Var.x.isEmpty() && ix2Var.h) {
                    ix2Var.c(ix2Var.x, null, null, null);
                    ix2Var.x.clear();
                }
                pl.e3(new uw2(ix2Var, hashMap, arrayList4, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new mw2(ix2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                b61 b61Var = (b61) this.c;
                c cVar = (c) this.d;
                b95 b95Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                w85 w85Var = (w85) this.f;
                TextView textView = (TextView) this.h;
                bf0 bf0Var = (bf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    b61Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || b61Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList5 = b95Var.d;
                int size2 = arrayList5.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList5.get(i8);
                        i8++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            w85Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = w85Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !w85Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                b61Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(ag6.V(null, null, 2131742752, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        bf0Var.q(lr5.p(q5d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(ag6.a0(str, str, 2131742515, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748522;
                    } else {
                        i2 = 2131742505;
                    }
                    textView2.setText(ag6.M0(i2, str));
                    return;
                } else {
                    b95Var.getClass();
                    if (b95.w(w85Var)) {
                        i = 2131742753;
                    } else {
                        i = 2131742755;
                    }
                    textView2.setText(ag6.M0(i, str));
                    return;
                }
            case 4:
                a67 a67Var = (a67) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                ak7 ak7Var = (ak7) this.n;
                String str6 = (String) this.r;
                f67 f67Var = a67Var.W;
                if (str4.equals(a67Var.s0)) {
                    a67Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        a67Var.T(false, user, str4, str5);
                    } else if (f67Var != null) {
                        f67Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            ak7Var.x1(str6, tL_messages_botResults);
                        }
                        a67Var.t0 = tL_messages_botResults.next_offset;
                        if (a67Var.U == null) {
                            a67Var.U = tL_messages_botResults.switch_pm;
                        }
                        a67Var.V = tL_messages_botResults.switch_webview;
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
                        if (a67Var.S != null && str5.length() != 0) {
                            a67Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                a67Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            a67Var.S = tL_messages_botResults.results;
                            a67Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        ll6 ll6Var = a67Var.q0;
                        if (ll6Var != null) {
                            pl.r(ll6Var);
                            r2 = 0;
                            a67Var.q0 = null;
                        } else {
                            r2 = 0;
                        }
                        a67Var.J = r2;
                        a67Var.B0 = r2;
                        a67Var.y = r2;
                        a67Var.E = r2;
                        a67Var.K = r2;
                        a67Var.R = r2;
                        a67Var.N = r2;
                        a67Var.O = r2;
                        a67Var.L = r2;
                        a67Var.Q = r2;
                        a67Var.p0 = false;
                        if (a67Var.S.isEmpty() && a67Var.U == null && a67Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        f67Var.a(z5);
                        if (z4) {
                            if (a67Var.U == null && a67Var.V == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            a67Var.g(((a67Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            a67Var.p((a67Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        a67Var.f();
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
                ny5 ny5Var = (ny5) this.h;
                hvb hvbVar = (hvb) this.n;
                hs7 hs7Var = (hs7) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = ncc.n();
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
                            fcc fccVar = (fcc) obj2;
                            if (hashSet.contains(fccVar.a) && !arrayList6.contains(fccVar.a)) {
                                arrayList6.add(fccVar.a);
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    ArrayList o = ncc.o(str2);
                    int size4 = o.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = o.get(i11);
                        i11++;
                        fcc fccVar2 = (fcc) obj3;
                        ArrayList arrayList7 = o;
                        String str8 = fccVar2.a;
                        if (str8 != null && !arrayList6.contains(str8)) {
                            arrayList6.add(fccVar2.a);
                        }
                        o = arrayList7;
                    }
                    int size5 = arrayList6.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList6.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        String G0 = dbc.G0(str9);
                        if (G0 == null) {
                            G0 = str9;
                            arrayList = arrayList6;
                            str3 = G0;
                        } else {
                            ArrayList arrayList8 = arrayList6;
                            str3 = str9;
                            arrayList = arrayList8;
                        }
                        z2f.a(ny5Var, linearLayout, hvbVar, str3, G0, z11, hashSet, str7, hs7Var);
                        hashSet2.add(str3);
                        arrayList6 = arrayList;
                    }
                    if (!arrayList6.isEmpty()) {
                        linearLayout.addView(new k8(linearLayout.getContext(), hvbVar), j0f.o(-1, 8));
                    }
                }
                int size6 = n.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj5 = n.get(i13);
                    i13++;
                    fcc fccVar3 = (fcc) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(fccVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = fccVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = fccVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = fccVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        z2f.a(ny5Var, linearLayout, hvbVar, fccVar3.a, fccVar3.b, z11, hashSet, str7, hs7Var);
                    }
                }
                return;
            default:
                kea keaVar = (kea) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                e97 e97Var = (e97) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                bw1 bw1Var = (bw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    keaVar.m0(z12, e97Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, bw1Var);
                    return;
                }
                return;
        }
    }

    public wu6(kea keaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, e97 e97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var) {
        this.a = (byte) 6;
        this.c = keaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = e97Var;
        this.n = keyboardButtonProto;
        this.r = bw1Var;
    }

    public wu6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public wu6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public wu6(boolean z, b61 b61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, w85 w85Var, TextView textView, bf0 bf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = b61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = w85Var;
        this.h = textView;
        this.n = bf0Var;
        this.r = textView2;
    }
}
