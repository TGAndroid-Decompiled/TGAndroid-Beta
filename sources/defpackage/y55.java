package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public abstract class y55 {
    public static final boolean[] a = new boolean[4];
    public static final x55[] b = new x55[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, uq2 uq2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            uq2Var.a(Boolean.TRUE);
        } else if (System.currentTimeMillis() > j2) {
            uq2Var.a(Boolean.FALSE);
        } else {
            if (i2 % 5 == 0) {
                D.M();
            }
            ul.f3(new w55(i, j, j2, i2, uq2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, ut0 ut0Var, a00 a00Var) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        if (tL_inputCheckPasswordSRP != null) {
            tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
        } else {
            tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        gettmppassword.password = tL_inputCheckPasswordEmpty;
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new p55(connectionsManager, twoStepVerificationActivity, eVar, j, ut0Var, a00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return qh7.s1(i).n4.x0.f;
    }

    public static void d(x55 x55Var) {
        int i = x55Var.a;
        x55[] x55VarArr = b;
        if (x55VarArr[i] == x55Var && !x55Var.h) {
            if (System.currentTimeMillis() - x55Var.e > 600000) {
                x55VarArr[i] = null;
                yt7.f(i).k(yt7.C3, new Object[0]);
                return;
            }
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            tL_payments_getStarsTransactions.offset = "";
            tL_payments_getStarsTransactions.limit = 10;
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new v55(x55Var, (byte) 0));
        }
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(qh7.s1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf >= 0) {
                ro2 ro2Var = new ro2(i, 0);
                ro2Var.c(ul.M(16.0f));
                if (i2 >= 0) {
                    ro2Var.a(i2);
                }
                spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
                spannableStringBuilder.setSpan(ro2Var, indexOf, indexOf + 1, 33);
            } else {
                return;
            }
        }
    }

    public static void g(e eVar, long j, ut0 ut0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = fg6.a0(null, null, 2131749261, c.w(j, false));
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131749262, null));
        f(spannableStringBuilder, "⚙", 2131232368, -1);
        f(spannableStringBuilder, "💎", 2131231962, svb.v6);
        wdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131749269, null), new tt0(eVar, j, ut0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || (!str.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131742364, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) ul.U2(fg6.M0(2131751258, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) ul.U2(fg6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) fg6.M0(2131751256, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = fg6.M0(2131751255, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        twoStepVerificationActivity.showDialog(wdVar);
        return true;
    }
}
