package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class y75 implements Runnable {
    public final byte a;
    public final Object b;
    public final Serializable c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public y75(at1 at1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, ncc nccVar, n8 n8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = at1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = nccVar;
        this.s = n8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        boolean z2;
        String A0;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.n;
        Object obj5 = this.d;
        Object obj6 = this.e;
        Serializable serializable = this.c;
        Object obj7 = this.h;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                b95 b95Var = (b95) obj8;
                v65 v65Var = (v65) obj7;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) serializable;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                gg2 gg2Var = (gg2) obj;
                b95Var.getClass();
                try {
                    pl.e3(new nd7((Object) b95Var, str2, (Object) bArr, (Object) b95.s(v65Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, b95Var.f.getCurrentTime()), (Object) gg2Var, (Object) tonconnectsession, (byte) 14));
                    return;
                } catch (Exception e) {
                    gg2Var.a(null, b95.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final b95 b95Var2 = (b95) obj8;
                final String str3 = (String) serializable;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((y85) obj2).a;
                final gg2 gg2Var2 = (gg2) obj;
                final v65 v65Var2 = (v65) obj7;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = b95Var2.b;
                if (TextUtils.equals(str3, cVar.y()) && Arrays.equals(bArr2, cVar.E()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    b95Var2.f.sendRequestTyped(tonconnectregisterkey, new qc((byte) 0), new yjc() {
                        @Override
                        public final void a(Object obj9, Object obj10) {
                            b95 b95Var3 = b95.this;
                            gg2 gg2Var3 = gg2Var2;
                            v65 v65Var3 = v65Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj9;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj10;
                            b95Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new y75(b95Var3, v65Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, gg2Var3, (byte) 0));
                            } else {
                                gg2Var3.a(null, b95.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                gg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj8;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                notificationsCustomSettingsActivity.getMessagesController().k4((ArrayList) obj7, true);
                notificationsCustomSettingsActivity.getMessagesController().d4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().h4((ArrayList) serializable);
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
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                ly0 ly0Var = (ly0) obj8;
                ly0[] ly0VarArr = (ly0[]) obj7;
                Context context = (Context) obj6;
                int[] iArr = (int[]) serializable;
                hvb hvbVar = (hvb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                bf bfVar = (bf) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    bx7.a = ly0Var;
                    ly0Var.show();
                    return;
                }
                xp7 D = b95.D(context, iArr[0], null, tL_urlAuthResultRequest3, hvbVar, new p85(ly0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, ly0Var, bfVar, (byte) 5), new mj7(ly0VarArr, zArr, (byte) 25));
                ly0VarArr[0] = D;
                bx7.a = D;
                return;
            default:
                final at1 at1Var = (at1) obj8;
                boolean[] zArr2 = (boolean[]) obj7;
                String str5 = (String) serializable;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final ncc nccVar = (ncc) obj3;
                final n8 n8Var = (n8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (A0 = dbc.A0(dbc.F0(str5, null, null))) != null) {
                        b8 b8Var = new b8(2, at1Var.d, at1Var.getContext(), false, false);
                        b8Var.setChecked(true);
                        b8Var.setText(A0);
                        linearLayout.addView(b8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList6.get(i2);
                        i2++;
                        fcc fccVar = (fcc) obj9;
                        final String str7 = fccVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            b8 b8Var2 = new b8(2, at1Var.d, at1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            b8Var2.setChecked(z2);
                            b8Var2.setText(fccVar.b);
                            if (!z2) {
                                b8Var2.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        n8 n8Var2 = n8Var;
                                        String str8 = str7;
                                        ncc nccVar2 = nccVar;
                                        at1 at1Var2 = at1Var;
                                        switch (b2) {
                                            case 0:
                                                nccVar2.J(at1Var2.b, str8);
                                                n8Var2.d(true);
                                                at1Var2.b();
                                                return;
                                            default:
                                                nccVar2.J(at1Var2.b, str8);
                                                n8Var2.d(true);
                                                at1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(b8Var2);
                        }
                    }
                    linearLayout.addView(new k8(at1Var.getContext(), at1Var.d), j0f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList7.get(i3);
                        i3++;
                        fcc fccVar2 = (fcc) obj10;
                        final String str8 = fccVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            b8 b8Var3 = new b8(2, at1Var.d, at1Var.getContext(), false, false);
                            b8Var3.setChecked(z);
                            b8Var3.setText(fccVar2.b);
                            if (!z) {
                                b8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view) {
                                        byte b2 = r5;
                                        n8 n8Var2 = n8Var;
                                        String str82 = str8;
                                        ncc nccVar2 = nccVar;
                                        at1 at1Var2 = at1Var;
                                        switch (b2) {
                                            case 0:
                                                nccVar2.J(at1Var2.b, str82);
                                                n8Var2.d(true);
                                                at1Var2.b();
                                                return;
                                            default:
                                                nccVar2.J(at1Var2.b, str82);
                                                n8Var2.d(true);
                                                at1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(b8Var3);
                        }
                    }
                    zArr2[0] = true;
                    return;
                }
                return;
        }
    }

    public y75(b95 b95Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, y85 y85Var, gg2 gg2Var, v65 v65Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = b95Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = y85Var;
        this.f = gg2Var;
        this.h = v65Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public y75(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = serializable;
        this.d = obj4;
        this.n = obj5;
        this.r = obj6;
        this.s = obj7;
        this.f = obj8;
    }

    public y75(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, ly0 ly0Var, ly0[] ly0VarArr, Context context, int[] iArr, hvb hvbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, bf bfVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = ly0Var;
        this.h = ly0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = hvbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = bfVar;
    }
}
