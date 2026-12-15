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
public final class ww6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ww6(by2 by2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = by2Var;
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
        boolean z5;
        ?? r6;
        boolean z6;
        int i3;
        ArrayList arrayList;
        String lowerCase;
        String lowerCase2;
        String str2;
        ArrayList arrayList2;
        String str3;
        ArrayList arrayList3;
        switch (this.a) {
            case 0:
                sy6 sy6Var = (sy6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList4 = (ArrayList) this.f;
                ArrayList arrayList5 = (ArrayList) this.h;
                wo6 wo6Var = (wo6) this.n;
                wo6 wo6Var2 = (wo6) this.r;
                sy6Var.getMessagesController().k4((ArrayList) this.d, z7);
                sy6Var.getMessagesController().d4((ArrayList) this.e, z7);
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    TLRPC.Message message = (TLRPC.Message) arrayList4.get(i4);
                    if ((db7.o1(message) instanceof TLRPC.TL_messageMediaDocument) || (db7.o1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i5++;
                    }
                    int i6 = i5;
                    int i7 = sy6Var.currentAccount;
                    if (i6 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList5.add(new db7(i7, message, wo6Var, wo6Var2, false, z));
                    i4++;
                    i5 = i6;
                }
                bm.f3(new hx6(sy6Var, arrayList5, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                by2 by2Var = (by2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                by2Var.a0 = (HashMap) this.e;
                by2Var.Z = (HashMap) this.f;
                by2Var.e = false;
                by2Var.r = true;
                if (z8) {
                    by2Var.h = true;
                }
                if (!by2Var.x.isEmpty() && by2Var.h) {
                    by2Var.c(by2Var.x, null, null, null);
                    by2Var.x.clear();
                }
                bm.f3(new px2(by2Var, hashMap, arrayList6, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.c(new hx2(by2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                o61 o61Var = (o61) this.c;
                c cVar = (c) this.d;
                ib5 ib5Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                db5 db5Var = (db5) this.f;
                TextView textView = (TextView) this.h;
                mf0 mf0Var = (mf0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    if (cVar.P() && cVar.y() != null && cVar.E() != null && !o61Var.R) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    o61Var.setEnabled(z4);
                    return;
                }
                ArrayList arrayList7 = ib5Var.d;
                int size2 = arrayList7.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj = arrayList7.get(i8);
                        i8++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            db5Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = db5Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !db5Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o61Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(ki6.V(null, null, 2131742713, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        mf0Var.q(vt5.p(p8d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(ki6.a0(str, str, 2131742473, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748497;
                    } else {
                        i2 = 2131742463;
                    }
                    textView2.setText(ki6.M0(i2, str));
                    return;
                } else {
                    ib5Var.getClass();
                    if (ib5.w(db5Var)) {
                        i = 2131742714;
                    } else {
                        i = 2131742716;
                    }
                    textView2.setText(ki6.M0(i, str));
                    return;
                }
            case 4:
                z77 z77Var = (z77) this.c;
                String str4 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str5 = (String) this.h;
                cm7 cm7Var = (cm7) this.n;
                String str6 = (String) this.r;
                e87 e87Var = z77Var.W;
                if (str4.equals(z77Var.s0)) {
                    z77Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        z77Var.T(false, user, str4, str5);
                    } else if (e87Var != null) {
                        e87Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            cm7Var.z1(str6, tL_messages_botResults);
                        }
                        z77Var.t0 = tL_messages_botResults.next_offset;
                        if (z77Var.U == null) {
                            z77Var.U = tL_messages_botResults.switch_pm;
                        }
                        z77Var.V = tL_messages_botResults.switch_webview;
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
                        if (z77Var.S != null && str5.length() != 0) {
                            z77Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                z77Var.t0 = "";
                            }
                            z5 = true;
                        } else {
                            z77Var.S = tL_messages_botResults.results;
                            z77Var.y0 = tL_messages_botResults.gallery;
                            z5 = false;
                        }
                        wn6 wn6Var = z77Var.q0;
                        if (wn6Var != null) {
                            bm.r(wn6Var);
                            r6 = 0;
                            z77Var.q0 = null;
                        } else {
                            r6 = 0;
                        }
                        z77Var.J = r6;
                        z77Var.B0 = r6;
                        z77Var.y = r6;
                        z77Var.E = r6;
                        z77Var.K = r6;
                        z77Var.R = r6;
                        z77Var.N = r6;
                        z77Var.O = r6;
                        z77Var.L = r6;
                        z77Var.Q = r6;
                        z77Var.p0 = false;
                        if (z77Var.S.isEmpty() && z77Var.U == null && z77Var.V == null) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        e87Var.a(z6);
                        if (z5) {
                            if (z77Var.U == null && z77Var.V == null) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            z77Var.g(((z77Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            z77Var.p((z77Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        z77Var.f();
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
                v06 v06Var = (v06) this.h;
                cyb cybVar = (cyb) this.n;
                ku7 ku7Var = (ku7) this.r;
                linearLayout.removeAllViews();
                String lowerCase3 = ((EditTextBoldCursor) this.d).getText().toString().trim().toLowerCase();
                HashSet hashSet2 = new HashSet();
                ArrayList n = lfc.n();
                if (lowerCase3.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(str7);
                    if (z11) {
                        int size3 = n.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj2 = n.get(i10);
                            i10++;
                            dfc dfcVar = (dfc) obj2;
                            if (hashSet.contains(dfcVar.a) && !arrayList8.contains(dfcVar.a)) {
                                arrayList8.add(dfcVar.a);
                            }
                        }
                    }
                    boolean[] zArr2 = null;
                    ArrayList o = lfc.o(null);
                    int size4 = o.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj3 = o.get(i11);
                        i11++;
                        dfc dfcVar2 = (dfc) obj3;
                        ArrayList arrayList9 = o;
                        String str8 = dfcVar2.a;
                        if (str8 != null && !arrayList8.contains(str8)) {
                            arrayList8.add(dfcVar2.a);
                        }
                        o = arrayList9;
                    }
                    int size5 = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size5) {
                        Object obj4 = arrayList8.get(i12);
                        i12++;
                        String str9 = (String) obj4;
                        int i13 = size5;
                        boolean[] zArr3 = zArr2;
                        String A0 = bec.A0(bec.F0(str9, zArr3, zArr3, true));
                        if (A0 == null) {
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList8;
                            str2 = str3;
                        } else {
                            ArrayList arrayList10 = arrayList8;
                            str2 = A0;
                            arrayList2 = n;
                            str3 = str9;
                            arrayList3 = arrayList10;
                        }
                        y5f.a(v06Var, linearLayout, cybVar, str3, str2, z11, hashSet, str7, ku7Var);
                        hashSet2.add(str3);
                        n = arrayList2;
                        arrayList8 = arrayList3;
                        zArr2 = null;
                        size5 = i13;
                    }
                    arrayList = n;
                    if (!arrayList8.isEmpty()) {
                        linearLayout.addView(new l8(linearLayout.getContext(), cybVar), l3f.o(-1, 8));
                    }
                } else {
                    arrayList = n;
                }
                int size6 = arrayList.size();
                int i14 = 0;
                while (i14 < size6) {
                    Object obj5 = arrayList.get(i14);
                    i14++;
                    dfc dfcVar3 = (dfc) obj5;
                    if (!lowerCase3.isEmpty() || !hashSet2.contains(dfcVar3.a)) {
                        if (!lowerCase3.isEmpty()) {
                            String str10 = dfcVar3.b;
                            if (str10 == null) {
                                lowerCase = "";
                            } else {
                                lowerCase = str10.toLowerCase();
                            }
                            String str11 = dfcVar3.c;
                            if (str11 == null) {
                                lowerCase2 = "";
                            } else {
                                lowerCase2 = str11.toLowerCase();
                            }
                            if (!lowerCase.contains(lowerCase3)) {
                                if (!lowerCase2.contains(lowerCase3)) {
                                    String str12 = dfcVar3.a;
                                    if (str12 != null && str12.equalsIgnoreCase(lowerCase3)) {
                                    }
                                }
                            }
                        }
                        y5f.a(v06Var, linearLayout, cybVar, dfcVar3.a, dfcVar3.b, z11, hashSet, str7, ku7Var);
                    }
                }
                return;
            default:
                tga tgaVar = (tga) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z12 = this.b;
                db7 db7Var = (db7) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                gw1 gw1Var = (gw1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    tgaVar.m0(z12, db7Var, keyboardButtonProto, twoStepVerificationActivity.f0(), twoStepVerificationActivity, gw1Var);
                    return;
                }
                return;
        }
    }

    public ww6(tga tgaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, db7 db7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var) {
        this.a = (byte) 6;
        this.c = tgaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = db7Var;
        this.n = keyboardButtonProto;
        this.r = gw1Var;
    }

    public ww6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public ww6(Object obj, Object obj2, Object obj3, boolean z, Serializable serializable, Object obj4, Object obj5, Object obj6, byte b) {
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

    public ww6(boolean z, o61 o61Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, db5 db5Var, TextView textView, mf0 mf0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = o61Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = db5Var;
        this.h = textView;
        this.n = mf0Var;
        this.r = textView2;
    }
}
