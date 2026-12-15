package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yl6 implements Runnable {
    public final byte a = 1;
    public final cm6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public yl6(cm6 cm6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = cm6Var;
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
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    cm6Var.s = password;
                    TwoStepVerificationActivity.g0(password);
                    cm6Var.n(str2, str);
                    return;
                }
                return;
            default:
                ko6 ko6Var = cm6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ko6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(cm6Var, str2, str, (byte) 1), 8);
                    return;
                }
                ko6Var.z1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                    alertDialog$Builder.j(hi6.M0(2131751730, null), new u64(cm6Var, tLObject, (byte) 24));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    de deVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        deVar.U = hi6.M0(2131742256, null);
                    } else {
                        deVar.U = hi6.M0(2131742261, null);
                    }
                    deVar.S = hi6.M0(2131743489, null);
                    Dialog showDialog = ko6Var.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    cm6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = hi6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = hi6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        ko6Var.A1(hi6.M0(2131745710, null), hi6.a0("FloodWaitTime", null, 2131750640, G));
                        return;
                    }
                    ko6Var.A1(hi6.M0(2131745710, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public yl6(cm6 cm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = cm6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
