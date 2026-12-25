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
public final class ws6 implements RequestDelegate {
    public final byte a;
    public final ct6 b;
    public final TLMethod_auth_signIn c;

    public ws6(ct6 ct6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = ct6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ct6 ct6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn2 = tLMethod_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ct6 ct6Var2 = ct6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ct6Var2.a;
                                n7 n7Var = ct6Var2.c;
                                bv6 bv6Var = ct6Var2.e0;
                                bv6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ct6Var2.V = false;
                                    bv6Var.b2(false, true);
                                    ct6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            bv6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ct6Var2.K);
                                        bundle.putString("phoneHash", ct6Var2.L);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        bv6Var.a2(5, true, bundle, false);
                                    } else {
                                        bv6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) bv6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ws6(ct6Var2, tLMethod_auth_signIn2, (byte) 1), 10);
                                    ct6Var2.q();
                                } else {
                                    ct6Var2.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ct6Var2.c(true);
                                                bv6Var.a2(0, true, null, true);
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = uo6.M0(2131745632, null);
                                                bv6Var.P1(M0, uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ct6Var2.r(false);
                                            n7Var.post(new zs6(ct6Var2, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    return;
                                }
                                return;
                            default:
                                ct6Var2.V = false;
                                bv6 bv6Var2 = ct6Var2.e0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ct6Var2.K);
                                    bundle2.putString("phoneHash", ct6Var2.L);
                                    bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                    bv6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ct6 ct6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn22 = tLMethod_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ct6 ct6Var22 = ct6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ct6Var22.a;
                                n7 n7Var = ct6Var22.c;
                                bv6 bv6Var = ct6Var22.e0;
                                bv6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ct6Var22.V = false;
                                    bv6Var.b2(false, true);
                                    ct6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            bv6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ct6Var22.K);
                                        bundle.putString("phoneHash", ct6Var22.L);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        bv6Var.a2(5, true, bundle, false);
                                    } else {
                                        bv6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) bv6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ws6(ct6Var22, tLMethod_auth_signIn22, (byte) 1), 10);
                                    ct6Var22.q();
                                } else {
                                    ct6Var22.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ct6Var22.c(true);
                                                bv6Var.a2(0, true, null, true);
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = uo6.M0(2131745632, null);
                                                bv6Var.P1(M0, uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ct6Var22.r(false);
                                            n7Var.post(new zs6(ct6Var22, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    cn.U();
                                    cn.B3(false);
                                    return;
                                }
                                return;
                            default:
                                ct6Var22.V = false;
                                bv6 bv6Var2 = ct6Var22.e0;
                                bv6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(bv6Var2.getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ct6Var22.K);
                                    bundle2.putString("phoneHash", ct6Var22.L);
                                    bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                    bv6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
