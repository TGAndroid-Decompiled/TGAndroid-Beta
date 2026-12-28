package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class yg implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public yg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        e lastFragment;
        HashMap hashMap;
        HashMap hashMap2;
        nrf nrfVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.x1((EditText) obj2);
                nm.x1((EditText) obj);
                return;
            case 1:
                ov2 ov2Var = (ov2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    ov2Var.accept(Boolean.FALSE);
                    return;
                }
                return;
            case 2:
                e eVar = (e) obj2;
                DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                }
                eVar.onDialogDismiss((Dialog) dialogInterface);
                if (dialogInterface == eVar.visibleDialog) {
                    eVar.visibleDialog = null;
                    return;
                }
                return;
            case 3:
                e eVar2 = (e) obj2;
                ai0 ai0Var = (ai0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (ai0Var != null && (runnable = ai0Var.b) != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                vx9 vx9Var = (vx9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    vx9Var.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                bw0 bw0Var = (bw0) obj;
                if (!zArr[0]) {
                    bw0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                yv0 yv0Var = (yv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    yv0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((hx0) obj2).g0 = null;
                return;
            case 8:
                boolean[] zArr3 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    jsPromptResult.cancel();
                    return;
                }
                return;
            case 9:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj2;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((TLRPC.TL_error) obj).text));
                externalActionActivity.finish();
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                ze zeVar = (ze) obj;
                String str = LaunchActivity.I1;
                if (zeVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = ki6.D0().B.c;
                        if (lastFragment != null) {
                            u41 b0 = u41.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.M0;
                            } else {
                                hashMap2 = launchActivity.L0;
                            }
                            n41 Q = b0.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            u41 u41Var = new u41(h31.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.M0;
                            } else {
                                hashMap = launchActivity.L0;
                            }
                            n41 Q2 = u41Var.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (zeVar == launchActivity.H0) {
                    gj7.g1();
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    yv7.e().k(287, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(zeVar);
                return;
            case 11:
                x77 x77Var = (x77) obj2;
                if (!((boolean[]) obj)[0]) {
                    x77Var.Q();
                    return;
                }
                return;
            case 12:
                gn1 gn1Var = (gn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    gn1Var.run();
                    return;
                }
                return;
            case 13:
                qb8 qb8Var = (qb8) obj;
                if (!((boolean[]) obj2)[0]) {
                    qb8Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                l8a l8aVar = (l8a) obj2;
                if (!((boolean[]) obj)[0]) {
                    l8aVar.a(true);
                }
                l8aVar.x = null;
                return;
            case 15:
                ((boolean[]) obj2)[0] = true;
                Runnable runnable2 = ((Runnable[]) obj)[0];
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                sca scaVar = (sca) obj2;
                if (!((boolean[]) obj)[0]) {
                    scaVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                lhf lhfVar = (lhf) obj2;
                if (!((boolean[]) obj)[0]) {
                    lhfVar.x0.b();
                    return;
                }
                return;
            default:
                qzc qzcVar = (qzc) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (qzcVar != null) {
                        nrfVar = new nrf(qzcVar);
                    } else {
                        nrfVar = new nrf(wallettransactionpeeruser.address);
                        nrfVar.I0(wallettransactionpeeruser.domain);
                    }
                    T.presentFragment(nrfVar);
                    return;
                }
                return;
        }
    }
}
