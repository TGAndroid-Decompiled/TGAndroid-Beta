package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
public final class zu6 implements h33, OnSuccessListener, OnFailureListener {
    public final dv6 a;

    public zu6(dv6 dv6Var) {
        this.a = dv6Var;
    }

    @Override
    public final void n0(e33 e33Var) {
        dv6 dv6Var = this.a;
        dv6Var.O = true;
        String str = e33Var.c;
        dv6Var.a.setText(str);
        dv6Var.u(str, e33Var);
        dv6Var.J = e33Var;
        dv6Var.I = (byte) 0;
        dv6Var.O = false;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putString("phone_code_last_matched_" + e33Var.c, e33Var.d).apply();
        cn.h3(new tu6(dv6Var, (byte) 3), 300L);
        bv6 bv6Var = dv6Var.b;
        bv6Var.requestFocus();
        bv6Var.setSelection(bv6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        dv6 dv6Var = this.a;
        ev6 ev6Var = dv6Var.m0;
        if (!dv6Var.f0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                        i = ((e) ev6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new yu6(dv6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = g41.a;
                    new d61(ev6Var.d0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                tk4.g(exc, true);
            }
            if (dv6Var.o()) {
                dv6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        dv6 dv6Var = this.a;
        ev6 ev6Var = dv6Var.m0;
        if (dv6Var.f0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
            ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
            TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
            if (tL_help_termsOfService != null) {
                ev6Var.y0 = tL_help_termsOfService;
            }
            ev6Var.a2(5, true, ax2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            ev6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            dv6Var.t(false);
        }
    }
}
