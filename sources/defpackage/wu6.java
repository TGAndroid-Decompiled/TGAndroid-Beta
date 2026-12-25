package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
public final class wu6 implements f33, OnSuccessListener, OnFailureListener {
    public final av6 a;

    public wu6(av6 av6Var) {
        this.a = av6Var;
    }

    @Override
    public final void n0(c33 c33Var) {
        av6 av6Var = this.a;
        av6Var.O = true;
        String str = c33Var.c;
        av6Var.a.setText(str);
        av6Var.u(str, c33Var);
        av6Var.J = c33Var;
        av6Var.I = (byte) 0;
        av6Var.O = false;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putString("phone_code_last_matched_" + c33Var.c, c33Var.d).apply();
        cn.h3(new qu6(av6Var, (byte) 3), 300L);
        yu6 yu6Var = av6Var.b;
        yu6Var.requestFocus();
        yu6Var.setSelection(yu6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        av6 av6Var = this.a;
        bv6 bv6Var = av6Var.m0;
        if (!av6Var.f0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                        i = ((e) bv6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vu6(av6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = e41.a;
                    new b61(bv6Var.d0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                rk4.g(exc, true);
            }
            if (av6Var.o()) {
                av6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        av6 av6Var = this.a;
        bv6 bv6Var = av6Var.m0;
        if (av6Var.f0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
            bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
            TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
            if (tL_help_termsOfService != null) {
                bv6Var.y0 = tL_help_termsOfService;
            }
            bv6Var.a2(5, true, yw2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            bv6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            av6Var.t(false);
        }
    }
}
