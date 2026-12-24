package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wm6 implements RequestDelegate {
    public final byte a;
    public final cn6 b;
    public final TLMethod_auth_signIn c;

    public wm6(cn6 cn6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = cn6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cn6 cn6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn2 = tLMethod_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cn6 cn6Var2 = cn6Var;
                        switch (b) {
                            case 0:
                                byte b2 = cn6Var2.a;
                                n7 n7Var = cn6Var2.c;
                                cp6 cp6Var = cn6Var2.b0;
                                cp6Var.H1(false, true);
                                if (tL_error2 == null) {
                                    cn6Var2.S = false;
                                    cp6Var.U1(false, true);
                                    cn6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            cp6Var.v0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", cn6Var2.H);
                                        bundle.putString("phoneHash", cn6Var2.I);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        cp6Var.T1(5, true, bundle, false);
                                    } else {
                                        cp6Var.L1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) cp6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wm6(cn6Var2, tLMethod_auth_signIn2, (byte) 1), 10);
                                    cn6Var2.q();
                                } else {
                                    cn6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                cn6Var2.c(true);
                                                cp6Var.T1(0, true, null, true);
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                                            } else {
                                                String M0 = wi6.M0(2131745660, null);
                                                cp6Var.I1(M0, wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            cn6Var2.r(false);
                                            n7Var.post(new zm6(cn6Var2, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.B3(false);
                                    return;
                                }
                                return;
                            default:
                                cn6Var2.S = false;
                                cp6 cp6Var2 = cn6Var2.b0;
                                cp6Var2.U1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(cp6Var2.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", cn6Var2.H);
                                    bundle2.putString("phoneHash", cn6Var2.I);
                                    bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                    cp6Var2.T1(6, true, bundle2, false);
                                    return;
                                }
                                cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final cn6 cn6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn22 = tLMethod_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cn6 cn6Var22 = cn6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = cn6Var22.a;
                                n7 n7Var = cn6Var22.c;
                                cp6 cp6Var = cn6Var22.b0;
                                cp6Var.H1(false, true);
                                if (tL_error2 == null) {
                                    cn6Var22.S = false;
                                    cp6Var.U1(false, true);
                                    cn6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            cp6Var.v0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", cn6Var22.H);
                                        bundle.putString("phoneHash", cn6Var22.I);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        cp6Var.T1(5, true, bundle, false);
                                    } else {
                                        cp6Var.L1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) cp6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new wm6(cn6Var22, tLMethod_auth_signIn22, (byte) 1), 10);
                                    cn6Var22.q();
                                } else {
                                    cn6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                cn6Var22.c(true);
                                                cp6Var.T1(0, true, null, true);
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                                            } else {
                                                String M0 = wi6.M0(2131745660, null);
                                                cp6Var.I1(M0, wi6.M0(2131751061, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            cn6Var22.r(false);
                                            n7Var.post(new zm6(cn6Var22, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    bm.U();
                                    bm.B3(false);
                                    return;
                                }
                                return;
                            default:
                                cn6Var22.S = false;
                                cp6 cp6Var2 = cn6Var22.b0;
                                cp6Var2.U1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        dk.u0(cp6Var2.getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", cn6Var22.H);
                                    bundle2.putString("phoneHash", cn6Var22.I);
                                    bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                    cp6Var2.T1(6, true, bundle2, false);
                                    return;
                                }
                                cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
