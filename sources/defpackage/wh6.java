package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wh6 implements RequestDelegate {
    public final byte a;
    public final ci6 b;
    public final TLRPC.TL_auth_signIn c;

    public wh6(ci6 ci6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = ci6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ci6 ci6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ci6 ci6Var2 = ci6Var;
                        switch (b) {
                            case 0:
                                byte b2 = ci6Var2.a;
                                l7 l7Var = ci6Var2.c;
                                ak6 ak6Var = ci6Var2.b0;
                                ak6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    ci6Var2.S = false;
                                    ak6Var.J1(false, true);
                                    ci6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ak6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ci6Var2.H);
                                        bundle.putString("phoneHash", ci6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        ak6Var.I1(5, true, bundle, false);
                                    } else {
                                        ak6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wh6(ci6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    ci6Var2.q();
                                } else {
                                    ci6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ci6Var2.c(true);
                                                ak6Var.I1(0, true, null, true);
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = xd6.M0(2131745790, null);
                                                ak6Var.y1(M0, xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ci6Var2.r(false);
                                            l7Var.post(new ai6(ci6Var2, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    hl.U();
                                    hl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                ci6Var2.S = false;
                                ak6 ak6Var2 = ci6Var2.b0;
                                ak6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        jj.u0(ak6Var2.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ci6Var2.H);
                                    bundle2.putString("phoneHash", ci6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    ak6Var2.I1(6, true, bundle2, false);
                                    return;
                                }
                                ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final ci6 ci6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ci6 ci6Var22 = ci6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = ci6Var22.a;
                                l7 l7Var = ci6Var22.c;
                                ak6 ak6Var = ci6Var22.b0;
                                ak6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    ci6Var22.S = false;
                                    ak6Var.J1(false, true);
                                    ci6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ak6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ci6Var22.H);
                                        bundle.putString("phoneHash", ci6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        ak6Var.I1(5, true, bundle, false);
                                    } else {
                                        ak6Var.B1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wh6(ci6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    ci6Var22.q();
                                } else {
                                    ci6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ci6Var22.c(true);
                                                ak6Var.I1(0, true, null, true);
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = xd6.M0(2131745790, null);
                                                ak6Var.y1(M0, xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            ci6Var22.r(false);
                                            l7Var.post(new ai6(ci6Var22, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    hl.U();
                                    hl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                ci6Var22.S = false;
                                ak6 ak6Var2 = ci6Var22.b0;
                                ak6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        jj.u0(ak6Var2.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", ci6Var22.H);
                                    bundle2.putString("phoneHash", ci6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    ak6Var2.I1(6, true, bundle2, false);
                                    return;
                                }
                                ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
