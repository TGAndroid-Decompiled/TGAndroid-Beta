package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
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

    public x63(d51 d51Var, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, boolean[] zArr, nx0 nx0Var, d51 d51Var2, rv0 rv0Var, int i) {
        this.c = d51Var;
        this.d = tL_messages_requestUrlAuth;
        this.e = zArr;
        this.f = nx0Var;
        this.h = d51Var2;
        this.n = rv0Var;
        this.b = i;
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
                ((DataAutoDownloadActivity) obj6).n0((qob) obj5, (qob[]) obj4, this.b, (eo6[]) obj3, (tob[]) obj2, (AnimatorSet[]) obj, view);
                return;
            case 1:
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) obj5;
                boolean[] zArr = (boolean[]) obj4;
                nx0 nx0Var = (nx0) obj3;
                d51 d51Var = (d51) obj2;
                rv0 rv0Var = (rv0) obj;
                if (!((d51) obj6).R) {
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        if (!d51Var.R) {
                            d51Var.setLoading(true);
                            if (rv0Var != null) {
                                boolean z = rv0.R0;
                                try {
                                    jSONObject = new JSONObject();
                                } catch (Exception unused) {
                                }
                                rv0Var.v("oauth_result_failed", jSONObject);
                            }
                            TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                            tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_declineUrlAuth, new ic((byte) 0), new sc7(zArr, nx0Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    zArr[0] = true;
                    nx0Var.dismiss();
                    return;
                }
                return;
            case 2:
                d51 d51Var2 = (d51) obj6;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj5;
                nx0[] nx0VarArr = (nx0[]) obj4;
                trb trbVar = (trb) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                Activity activity = (Activity) obj;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    if (starsSubscription.chat_invite_hash != null) {
                        TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite = new TLRPC.TL_messages_checkChatInvite();
                        tL_messages_checkChatInvite.hash = starsSubscription.chat_invite_hash;
                        int i2 = this.b;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_checkChatInvite, new eu0(d51Var2, nx0VarArr, trbVar, i2, tL_messages_checkChatInvite));
                        return;
                    } else if (starsSubscription.invoice_slug != null) {
                        zArr2[0] = true;
                        n01.t(activity, Uri.parse("https://t.me/$" + starsSubscription.invoice_slug), true, false, false, new l2b(d51Var2), null, false, true, false, false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj6;
                wn7[] wn7VarArr = (wn7[]) obj5;
                trb trbVar2 = (trb) obj4;
                nta ntaVar = (nta) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                String str = (String) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    nu0 nu0Var = new nu0(zArr3, wn7VarArr, trbVar2, ntaVar, (byte) 17);
                    if (wallettransaction.comment_encrypted_preparing) {
                        nu0Var.a(wallettransaction.comment, null);
                        return;
                    }
                    c D = c.D(i);
                    String str2 = wallettransaction.comment;
                    c.S("decrypting transaction comment");
                    D.F(true, false, false, new p(D, nu0Var, str, str2));
                    return;
                }
                return;
        }
    }

    public x63(d51 d51Var, TL_stars.StarsSubscription starsSubscription, int i, nx0[] nx0VarArr, trb trbVar, boolean[] zArr, Activity activity) {
        this.c = d51Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = nx0VarArr;
        this.f = trbVar;
        this.h = zArr;
        this.n = activity;
    }

    public x63(DataAutoDownloadActivity dataAutoDownloadActivity, qob qobVar, qob[] qobVarArr, int i, eo6[] eo6VarArr, tob[] tobVarArr, AnimatorSet[] animatorSetArr) {
        this.c = dataAutoDownloadActivity;
        this.d = qobVar;
        this.e = qobVarArr;
        this.b = i;
        this.f = eo6VarArr;
        this.h = tobVarArr;
        this.n = animatorSetArr;
    }

    public x63(boolean[] zArr, wn7[] wn7VarArr, trb trbVar, nta ntaVar, TL_wallet.walletTransaction wallettransaction, int i, String str) {
        this.c = zArr;
        this.d = wn7VarArr;
        this.e = trbVar;
        this.f = ntaVar;
        this.h = wallettransaction;
        this.b = i;
        this.n = str;
    }
}
