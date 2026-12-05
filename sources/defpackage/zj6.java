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
public final class zj6 implements RequestDelegate {
    public final byte a;
    public final fk6 b;
    public final TLRPC.TL_auth_signIn c;

    public zj6(fk6 fk6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = fk6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fk6 fk6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fk6 fk6Var2 = fk6Var;
                        switch (b) {
                            case 0:
                                byte b2 = fk6Var2.a;
                                m7 m7Var = fk6Var2.c;
                                dm6 dm6Var = fk6Var2.b0;
                                dm6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    fk6Var2.S = false;
                                    dm6Var.K1(false, true);
                                    fk6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            dm6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fk6Var2.H);
                                        bundle.putString("phoneHash", fk6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        dm6Var.J1(5, true, bundle, false);
                                    } else {
                                        dm6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) dm6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new zj6(fk6Var2, tL_auth_signIn2, (byte) 1), 10);
                                    fk6Var2.q();
                                } else {
                                    fk6Var2.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                fk6Var2.c(true);
                                                dm6Var.J1(0, true, null, true);
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = ag6.M0(2131745742, null);
                                                dm6Var.z1(M0, ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            fk6Var2.r(false);
                                            m7Var.post(new dk6(fk6Var2, (byte) 0));
                                            return;
                                        }
                                        m7Var.setText("");
                                        m7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                fk6Var2.S = false;
                                dm6 dm6Var2 = fk6Var2.b0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fk6Var2.H);
                                    bundle2.putString("phoneHash", fk6Var2.I);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    dm6Var2.J1(6, true, bundle2, false);
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final fk6 fk6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fk6 fk6Var22 = fk6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = fk6Var22.a;
                                m7 m7Var = fk6Var22.c;
                                dm6 dm6Var = fk6Var22.b0;
                                dm6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    fk6Var22.S = false;
                                    dm6Var.K1(false, true);
                                    fk6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            dm6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", fk6Var22.H);
                                        bundle.putString("phoneHash", fk6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        dm6Var.J1(5, true, bundle, false);
                                    } else {
                                        dm6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) dm6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new zj6(fk6Var22, tL_auth_signIn22, (byte) 1), 10);
                                    fk6Var22.q();
                                } else {
                                    fk6Var22.S = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                fk6Var22.c(true);
                                                dm6Var.J1(0, true, null, true);
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                                            } else {
                                                String M0 = ag6.M0(2131745742, null);
                                                dm6Var.z1(M0, ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            fk6Var22.r(false);
                                            m7Var.post(new dk6(fk6Var22, (byte) 0));
                                            return;
                                        }
                                        m7Var.setText("");
                                        m7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pl.U();
                                    pl.z3(false);
                                    return;
                                }
                                return;
                            default:
                                fk6Var22.S = false;
                                dm6 dm6Var2 = fk6Var22.b0;
                                dm6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        rj.u0(dm6Var2.getParentActivity(), ag6.M0(2131743416, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", fk6Var22.H);
                                    bundle2.putString("phoneHash", fk6Var22.I);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    dm6Var2.J1(6, true, bundle2, false);
                                    return;
                                }
                                dm6Var2.z1(ag6.M0(2131745742, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
