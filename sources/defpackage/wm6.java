package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wm6 implements Runnable {
    public final byte a = 1;
    public final an6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public wm6(an6 an6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = an6Var;
        this.c = tL_error;
        this.d = str;
        this.e = str2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        String G;
        int i;
        byte b = this.a;
        TLObject tLObject = this.f;
        String str = this.e;
        String str2 = this.d;
        TLRPC.TL_error tL_error = this.c;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject;
                    an6Var.s = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    an6Var.n(str2, str);
                    return;
                }
                return;
            default:
                kp6 kp6Var = an6Var.K;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) kp6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zm6(an6Var, str2, str, (byte) 1), 8);
                    return;
                }
                kp6Var.O1(false, true);
                if (tLObject instanceof c8d) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                    alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(an6Var, tLObject, (byte) 28));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    ze zeVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        zeVar.X = fj6.M0(2131742110, null);
                    } else {
                        zeVar.X = fj6.M0(2131742115, null);
                    }
                    zeVar.V = fj6.M0(2131743346, null);
                    Dialog showDialog = kp6Var.showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    an6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = fj6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                        return;
                    }
                    kp6Var.P1(fj6.M0(2131745599, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public wm6(an6 an6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = an6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
