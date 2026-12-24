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
public final class zs6 implements RequestDelegate {
    public final byte a;
    public final ft6 b;
    public final TLMethod_auth_signIn c;

    public zs6(ft6 ft6Var, TLMethod_auth_signIn tLMethod_auth_signIn, byte b) {
        this.a = b;
        this.b = ft6Var;
        this.c = tLMethod_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ft6 ft6Var = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn2 = tLMethod_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ft6 ft6Var2 = ft6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ft6Var2.a;
                                n7 n7Var = ft6Var2.c;
                                ev6 ev6Var = ft6Var2.e0;
                                ev6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ft6Var2.V = false;
                                    ev6Var.b2(false, true);
                                    ft6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ev6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ft6Var2.K);
                                        bundle.putString("phoneHash", ft6Var2.L);
                                        bundle.putString("code", tLMethod_auth_signIn2.phone_code);
                                        ev6Var.a2(5, true, bundle, false);
                                    } else {
                                        ev6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) ev6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new zs6(ft6Var2, tLMethod_auth_signIn2, (byte) 1), 10);
                                    ft6Var2.q();
                                } else {
                                    ft6Var2.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ft6Var2.c(true);
                                                ev6Var.a2(0, true, null, true);
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = xo6.M0(2131745629, null);
                                                ev6Var.P1(M0, xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ft6Var2.r(false);
                                            n7Var.post(new ct6(ft6Var2, (byte) 0));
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
                                ft6Var2.V = false;
                                ev6 ev6Var2 = ft6Var2.e0;
                                ev6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(ev6Var2.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ft6Var2.K);
                                    bundle2.putString("phoneHash", ft6Var2.L);
                                    bundle2.putString("code", tLMethod_auth_signIn2.phone_code);
                                    ev6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ft6 ft6Var2 = this.b;
                final TLMethod_auth_signIn tLMethod_auth_signIn2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLMethod_auth_signIn tLMethod_auth_signIn22 = tLMethod_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ft6 ft6Var22 = ft6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ft6Var22.a;
                                n7 n7Var = ft6Var22.c;
                                ev6 ev6Var = ft6Var22.e0;
                                ev6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    ft6Var22.V = false;
                                    ev6Var.b2(false, true);
                                    ft6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) tLObject2;
                                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ev6Var.y0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ft6Var22.K);
                                        bundle.putString("phoneHash", ft6Var22.L);
                                        bundle.putString("code", tLMethod_auth_signIn22.phone_code);
                                        ev6Var.a2(5, true, bundle, false);
                                    } else {
                                        ev6Var.S1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) ev6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new zs6(ft6Var22, tLMethod_auth_signIn22, (byte) 1), 10);
                                    ft6Var22.q();
                                } else {
                                    ft6Var22.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ft6Var22.c(true);
                                                ev6Var.a2(0, true, null, true);
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = xo6.M0(2131745629, null);
                                                ev6Var.P1(M0, xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ft6Var22.r(false);
                                            n7Var.post(new ct6(ft6Var22, (byte) 0));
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
                                ft6Var22.V = false;
                                ev6 ev6Var2 = ft6Var22.e0;
                                ev6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(password, true)) {
                                        el.u0(ev6Var2.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ft6Var22.K);
                                    bundle2.putString("phoneHash", ft6Var22.L);
                                    bundle2.putString("code", tLMethod_auth_signIn22.phone_code);
                                    ev6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
