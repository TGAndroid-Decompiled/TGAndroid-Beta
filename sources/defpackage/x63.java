package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Wallet.c;
public final class x63 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public x63(k61 k61Var, fyc fycVar, int i, sy0[] sy0VarArr, wue wueVar, boolean[] zArr, Activity activity) {
        this.c = k61Var;
        this.d = fycVar;
        this.b = i;
        this.e = sy0VarArr;
        this.f = wueVar;
        this.h = zArr;
        this.n = activity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        JSONObject jSONObject = null;
        int i = this.b;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ((DataAutoDownloadActivity) obj6).v0((sre) obj5, (sre[]) obj4, this.b, (dq6[]) obj3, (vre[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                fee feeVar = (fee) obj5;
                boolean[] zArr = (boolean[]) obj4;
                sy0 sy0Var = (sy0) obj3;
                k61 k61Var = (k61) obj2;
                ww0 ww0Var = (ww0) obj;
                if (!((k61) obj6).U) {
                    if (feeVar != null && !TextUtils.isEmpty(feeVar.url)) {
                        if (!k61Var.U) {
                            k61Var.setLoading(true);
                            if (ww0Var != null) {
                                boolean z = ww0.U0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                ww0Var.v("oauth_result_failed", jSONObject);
                            }
                            ?? tLMethod = new TLMethod();
                            tLMethod.url = feeVar.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new cd7(zArr, sy0Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    sy0Var.dismiss();
                    return;
                }
                return;
            case 2:
                k61 k61Var2 = (k61) obj6;
                fyc fycVar = (fyc) obj5;
                sy0[] sy0VarArr = (sy0[]) obj4;
                wue wueVar = (wue) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!k61Var2.U) {
                    k61Var2.setLoading(true);
                    if (fycVar.chat_invite_hash != null) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.hash = fycVar.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new kv0(k61Var2, sy0VarArr, wueVar, i2, (m7e) tLMethod2));
                        return;
                    } else if (fycVar.invoice_slug != null) {
                        zArr2[0] = true;
                        j4h.t(activity, Uri.parse("https://t.me/$" + fycVar.invoice_slug), true, false, false, new q1b(k61Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                ep7[] ep7VarArr = (ep7[]) obj5;
                wue wueVar2 = (wue) obj4;
                ysa ysaVar = (ysa) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    tv0 tv0Var = new tv0(zArr3, ep7VarArr, wueVar2, ysaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        tv0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c F = c.F(i);
                    String str2 = wallettransaction.comment;
                    c.V("decrypting transaction comment");
                    F.H(true, false, false, new p(F, tv0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public x63(k61 k61Var, fee feeVar, boolean[] zArr, sy0 sy0Var, k61 k61Var2, ww0 ww0Var, int i) {
        this.c = k61Var;
        this.d = feeVar;
        this.e = zArr;
        this.f = sy0Var;
        this.h = k61Var2;
        this.n = ww0Var;
        this.b = i;
    }

    public x63(DataAutoDownloadActivity dataAutoDownloadActivity, sre sreVar, sre[] sreVarArr, int i, dq6[] dq6VarArr, vre[] vreVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = sreVar;
        this.e = sreVarArr;
        this.b = i;
        this.f = dq6VarArr;
        this.h = vreVarArr;
        this.n = animatorSetArr;
    }

    public x63(boolean[] zArr, ep7[] ep7VarArr, wue wueVar, ysa ysaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = ep7VarArr;
        this.e = wueVar;
        this.f = ysaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
