package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class z78 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public z78(ss7 ss7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        z77 z77Var = null;
        r1 = null;
        r1 = null;
        ll1 ll1Var = null;
        z77Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                mVar.getClass();
                pm.h3(new li7(mVar, jxbVar, tLObject, (String) this.c, (twd) this.d, (byte) 5));
                return;
            case 1:
                pm.h3(new h17((sb8) this.b, tLObject, (e0d) this.c, (yjf) this.d, (byte) 20));
                return;
            case 2:
                pm.h3(new h17((mg8) this.b, tLObject, (zhf) this.c, (TLRPC.Photo) this.d, (byte) 24));
                return;
            case 3:
                pm.h3(new li7((ts8) this.b, tLObject, (t8d) this.c, (elb) this.d, jxbVar, (byte) 11));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                pm.h3(new h17(privacySettingsActivity, (bf) this.c, tLObject, (hyd) this.d, (byte) 28));
                return;
            case 5:
                v vVar = (v) this.d;
                RectF rectF = ProfileActivity.o7;
                pm.h3(new li7((ProfileActivity) this.b, tLObject, (sad) this.c, vVar, jxbVar, (byte) 14));
                return;
            case 6:
                s8d s8dVar = (s8d) this.d;
                RectF rectF2 = ProfileActivity.o7;
                pm.h3(new li7((ProfileActivity) this.b, tLObject, (String) this.c, s8dVar, jxbVar, (byte) 13));
                return;
            case 7:
                elb elbVar = (elb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                pm.h3(new li7((ProfileActivity) this.b, tLObject, (t8d) this.c, elbVar, jxbVar, (byte) 15));
                return;
            case 8:
                pm.h3(new pu8((fw8) this.b, tLObject, (zhf) this.c, (TLRPC.Photo) this.d, (byte) 4));
                return;
            case 9:
                pm.h3(new li7((c69) this.b, tLObject, (ArrayList) this.c, (yee) this.d, jxbVar, (byte) 18));
                return;
            case 10:
                pm.h3(new li7((y5a) this.b, jxbVar, tLObject, (TwoStepVerificationActivity) this.c, (s8d) this.d, (byte) 21));
                return;
            case 11:
                pm.h3(new li7((t8a) this.b, tLObject, (j7c) this.c, jxbVar, (pge) this.d, (byte) 23));
                return;
            case 12:
                pm.h3(new pu8((hba) this.b, tLObject, (waa) this.d, (String) this.c, (byte) 17));
                return;
            case 13:
                hba hbaVar = (hba) this.b;
                e eVar = (e) this.c;
                y8e y8eVar = (y8e) this.d;
                if (jxbVar == null) {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    return;
                } else {
                    pm.h3(new w8a(hbaVar, jxbVar, eVar, y8eVar, (byte) 0));
                    return;
                }
            case 14:
                pm.h3(new m9a((hba) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                pm.h3(new pu8(sessionsActivity, (bf) this.c, jxbVar, (ykb) this.d, (byte) 21));
                return;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                pm.h3(new pu8(sessionsActivity2, (bf) this.c, jxbVar, (ncd) this.d, (byte) 20));
                return;
            case 17:
                pm.h3(new pu8(tLObject, (boolean[]) this.b, (ev0) this.c, (t8d) this.d));
                return;
            case 18:
                Utilities.d.b(new li7((joa) this.b, tLObject, jxbVar, (HashSet) this.c, (lea) this.d, (byte) 27));
                return;
            case 19:
                zxa zxaVar = (zxa) this.b;
                t11 t11Var = (t11) this.c;
                nxc nxcVar = (nxc) this.d;
                if (tLObject instanceof g8d) {
                    gg7.w1(zxaVar.a).d4((g8d) tLObject, false);
                    pm.h3(new lea(zxaVar, t11Var, nxcVar, (byte) 14));
                    return;
                } else if (jxbVar != null) {
                    if (jxbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        pm.h3(new nx9(zxaVar, t11Var, Long.parseLong(jxbVar.text.substring(26)), (byte) 2));
                        return;
                    } else {
                        pm.h3(new lea(zxaVar, t11Var, jxbVar));
                        return;
                    }
                } else {
                    return;
                }
            case 20:
                zxa zxaVar2 = (zxa) this.b;
                hdc hdcVar = (hdc) this.c;
                bf bfVar = (bf) this.d;
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    gg7.w1(zxaVar2.a).o4(pndVar.users, false);
                    gg7.w1(zxaVar2.a).h4(pndVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < pndVar.messages.size()) {
                            fac facVar = pndVar.messages.get(i);
                            if (facVar != null && !(facVar instanceof uhc) && facVar.id == hdcVar.upgrade_msg_id) {
                                z77Var = new z77(zxaVar2.a, facVar, false, false);
                                z77Var.b6();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (z77Var != null) {
                    pm.h3(new lea(zxaVar2, bfVar, z77Var, (byte) 12));
                    return;
                } else {
                    pm.h3(new ee(bfVar, (byte) 7));
                    return;
                }
            case 21:
                pm.h3(new cva((Object) ((zxa) this.b), (Object) tLObject, (Object) ((wud) this.d), (Object) ((String) this.c), (byte) 0));
                return;
            case 22:
                pm.h3(new li7((l0b) this.b, jxbVar, (ye2) this.c, tLObject, (u2c) this.d, (byte) 29));
                return;
            case 23:
                pm.h3(new iza((l0b) this.b, jxbVar, (rjf) this.c, tLObject, (u2c) this.d));
                return;
            case 24:
                pm.h3(new li7((l0b) this.b, jxbVar, (ly4) this.c, tLObject, (u2c) this.d, (byte) 28));
                return;
            case 25:
                x3b x3bVar = (x3b) this.b;
                String str = (String) this.c;
                qy qyVar = (qy) this.d;
                if (tLObject instanceof hzc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((hzc) tLObject).json.data);
                        g4b g4bVar = x3bVar.r;
                        byte b = g4bVar.i;
                        if (g4bVar != x3bVar.x.x) {
                            z = false;
                        }
                        ll1Var = t4b.m0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof jzc) {
                    Toast.makeText(x3bVar.getContext(), ((jzc) tLObject).error, 1).show();
                }
                pm.h3(new cva((Object) x3bVar, (Object) ll1Var, str, (Object) qyVar, (byte) 5));
                return;
            case 26:
                pm.h3(new iza((l7b) this.b, (String) this.c, jxbVar, tLObject, (TextView) this.d));
                return;
            case 27:
                pm.h3(new iza((ncb) this.b, (bf) this.c, tLObject, (bke) this.d, jxbVar, (byte) 7));
                return;
            case 28:
                pm.h3(new iza((ae) this.b, tLObject, (t8d) this.c, (elb) this.d, jxbVar, (byte) 8));
                return;
            default:
                pm.h3(new cva(tLObject, (Object) ((yue) this.b), (Object) ((zue) this.c), (Object) ((c1d) this.d), (byte) 15));
                return;
        }
    }

    public z78(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
