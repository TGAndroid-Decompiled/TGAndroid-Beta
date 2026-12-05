package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class xl6 implements g03, OnSuccessListener, OnFailureListener {
    public final cm6 a;

    public xl6(cm6 cm6Var) {
        this.a = cm6Var;
    }

    @Override
    public final void F(d03 d03Var) {
        cm6 cm6Var = this.a;
        cm6Var.L = true;
        String str = d03Var.c;
        cm6Var.a.setText(str);
        cm6Var.u(str, d03Var);
        cm6Var.G = d03Var;
        cm6Var.F = (byte) 0;
        cm6Var.L = false;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putString("phone_code_last_matched_" + d03Var.c, d03Var.d).apply();
        pl.f3(new sl6(cm6Var, (byte) 4), 300L);
        zl6 zl6Var = cm6Var.b;
        zl6Var.requestFocus();
        zl6Var.setSelection(zl6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        cm6 cm6Var = this.a;
        dm6 dm6Var = cm6Var.h0;
        if (!cm6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) dm6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new wl6(cm6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = e21.a;
                    new c41(dm6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                ef4.g(exc, true);
            }
            if (cm6Var.o()) {
                cm6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        cm6 cm6Var = this.a;
        dm6 dm6Var = cm6Var.h0;
        if (cm6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                dm6Var.s0 = tL_help_termsOfService;
            }
            dm6Var.J1(5, true, zt2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            dm6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            cm6Var.t(false);
        }
    }
}
