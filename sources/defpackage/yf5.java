package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class yf5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public yf5(vu1 vu1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, yoc yocVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = vu1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = yocVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        y57 y57Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String B0;
        v57 v57Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                bh5 bh5Var = (bh5) this.b;
                ue5 ue5Var = (ue5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.s;
                cj2 cj2Var = (cj2) this.f;
                bh5Var.getClass();
                try {
                    cn.g3(new ol7((Object) bh5Var, str2, (Object) bArr, (Object) bh5.s(ue5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, bh5Var.f.getCurrentTime()), (Object) cj2Var, (Object) tonconnectsession, (byte) 15));
                    return;
                } catch (Exception e) {
                    cj2Var.a(null, bh5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final bh5 bh5Var2 = (bh5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = ((yg5) this.s).a;
                final cj2 cj2Var2 = (cj2) this.f;
                final ue5 ue5Var2 = (ue5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = bh5Var2.b;
                if (TextUtils.equals(str3, cVar.A()) && Arrays.equals(bArr2, cVar.G()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    bh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new vwc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            bh5 bh5Var3 = bh5.this;
                            cj2 cj2Var3 = cj2Var2;
                            ue5 ue5Var3 = ue5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            bh5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new yf5(bh5Var3, ue5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, cj2Var3, (byte) 0));
                            } else {
                                cj2Var3.a(null, bh5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                cj2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.n;
                ArrayList arrayList3 = (ArrayList) this.r;
                ArrayList arrayList4 = (ArrayList) this.s;
                ArrayList arrayList5 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().p4((ArrayList) this.h, true);
                notificationsCustomSettingsActivity.getMessagesController().i4((ArrayList) this.e, true);
                notificationsCustomSettingsActivity.getMessagesController().m4((ArrayList) this.c);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList2;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList3;
                    notificationsCustomSettingsActivity.w = arrayList4;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList5;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) this.r;
                h01 h01Var = (h01) this.b;
                h01[] h01VarArr = (h01[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                z6c z6cVar = (z6c) this.d;
                boolean[] zArr = (boolean[]) this.n;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.s;
                pg pgVar = (pg) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    f68.a = h01Var;
                    h01Var.show();
                    return;
                }
                az7 D = bh5.D(context, iArr[0], null, tL_urlAuthResultRequest3, z6cVar, new pg5(h01VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, h01Var, pgVar, (byte) 5), new t18(h01VarArr, zArr, (byte) 9));
                h01VarArr[0] = D;
                f68.a = D;
                return;
            case 4:
                File file = (File) this.b;
                n6a n6aVar = (n6a) this.h;
                qmc[] qmcVarArr = (qmc[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                l4a l4aVar = (l4a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    d67 d67Var = d67.g;
                    r57 r57Var = new r57();
                    u57 u57Var = new u57();
                    List list = Collections.EMPTY_LIST;
                    zv4 zv4Var = x06.b;
                    zp9 zp9Var = zp9.e;
                    w57 w57Var = new w57();
                    z57 z57Var = z57.d;
                    if (u57Var.b != null && u57Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    tjf.q(z);
                    if (fromFile != null) {
                        if (u57Var.a != null) {
                            v57Var = new v57(u57Var);
                        }
                        y57Var = new y57(fromFile, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
                    } else {
                        y57Var = null;
                    }
                    d67 d67Var2 = new d67("", new s57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var);
                    ?? obj = new Object();
                    obj.a = d67Var2;
                    y57 y57Var2 = d67Var2.b;
                    if (y57Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = swc.X(y57Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = v14.c;
                    obj.g = xr5.c;
                    zv4 zv4Var2 = x06.b;
                    obj.h = zp9.e;
                    obj.f = new v14(Collections.EMPTY_LIST, Collections.singletonList(new k4a(n6aVar, 0L, true)));
                    o14 o14Var = new o14(obj);
                    omc omcVar = new omc(a.b);
                    Looper looper = handlerThread.getLooper();
                    omcVar.l = looper;
                    il6 il6Var = omcVar.g;
                    yzb yzbVar = il6Var.a;
                    gl6 gl6Var = il6Var.d;
                    if (yzbVar == null && gl6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tjf.q(z2);
                    omcVar.g = new il6(il6Var.e, looper, looper.getThread(), yzbVar, gl6Var, il6Var.j);
                    String n = lt7.n("video/avc");
                    tjf.h(lt7.m(n), "Not a video MIME type: %s", n);
                    omcVar.b = n;
                    omcVar.g.a(new m4a(zArr2, countDownLatch));
                    qmc a = omcVar.a();
                    qmcVarArr[0] = a;
                    a.e(o14Var, file2.getAbsolutePath());
                    handler.post(l4aVar);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final vu1 vu1Var = (vu1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final yoc yocVar = (yoc) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = onc.B0(onc.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, vu1Var.d, vu1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        qoc qocVar = (qoc) arrayList6.get(i2);
                        final String str7 = qocVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, vu1Var.d, vu1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            c8Var2.setChecked(z5);
                            c8Var2.setText(qocVar.b);
                            if (!z5) {
                                view = c8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        yoc yocVar2 = yocVar;
                                        vu1 vu1Var2 = vu1Var;
                                        switch (b) {
                                            case 0:
                                                yocVar2.J(vu1Var2.b, str8);
                                                o8Var2.d(true);
                                                vu1Var2.b();
                                                return;
                                            default:
                                                yocVar2.J(vu1Var2.b, str8);
                                                o8Var2.d(true);
                                                vu1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            } else {
                                view = c8Var2;
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z5 = z4;
                        }
                    }
                    int i4 = z5 ? 1 : 0;
                    linearLayout.addView(new l8(vu1Var.getContext(), vu1Var.d), eff.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        qoc qocVar2 = (qoc) obj2;
                        final String str8 = qocVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            c8 c8Var3 = new c8(2, vu1Var.d, vu1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(qocVar2.b);
                            if (z3 == 0) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        yoc yocVar2 = yocVar;
                                        vu1 vu1Var2 = vu1Var;
                                        switch (b) {
                                            case 0:
                                                yocVar2.J(vu1Var2.b, str82);
                                                o8Var2.d(true);
                                                vu1Var2.b();
                                                return;
                                            default:
                                                yocVar2.J(vu1Var2.b, str82);
                                                o8Var2.d(true);
                                                vu1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    return;
                }
                return;
        }
    }

    public yf5(bh5 bh5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, yg5 yg5Var, cj2 cj2Var, ue5 ue5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = bh5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = yg5Var;
        this.f = cj2Var;
        this.h = ue5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public yf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = obj4;
        this.d = obj5;
        this.n = obj6;
        this.r = obj7;
        this.s = obj8;
        this.f = obj9;
    }

    public yf5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, h01 h01Var, h01[] h01VarArr, Context context, int[] iArr, z6c z6cVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, pg pgVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = h01Var;
        this.h = h01VarArr;
        this.e = context;
        this.c = iArr;
        this.d = z6cVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = pgVar;
    }
}
