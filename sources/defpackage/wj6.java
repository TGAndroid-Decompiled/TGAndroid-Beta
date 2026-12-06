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
public final class wj6 implements Runnable {
    public final byte a = 1;
    public final ak6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public wj6(ak6 ak6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ak6Var;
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
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ak6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    ak6Var.n(str2, str);
                    return;
                }
                return;
            default:
                im6 im6Var = ak6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) im6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new zj6(ak6Var, str2, str, (byte) 1), 8);
                    return;
                }
                im6Var.y1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                    alertDialog$Builder.j(fg6.M0(2131751729, null), new c64(ak6Var, tLObject, (byte) 23));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    wd wdVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        wdVar.U = fg6.M0(2131742299, null);
                    } else {
                        wdVar.U = fg6.M0(2131742304, null);
                    }
                    wdVar.S = fg6.M0(2131743528, null);
                    Dialog showDialog = im6Var.showDialog(wdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    ak6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = fg6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        im6Var.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                        return;
                    }
                    im6Var.z1(fg6.M0(2131745743, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public wj6(ak6 ak6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ak6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
