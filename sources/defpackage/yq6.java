package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yq6 implements Runnable {
    public final byte a = 0;
    public final fr6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public yq6(fr6 fr6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = fr6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLRPC.TL_error tL_error = this.c;
        switch (b) {
            case 0:
                final fr6 fr6Var = this.b;
                dr6 dr6Var = fr6Var.a;
                ut6 ut6Var = fr6Var.d0;
                ut6Var.G1(false, true);
                if (tL_error == null) {
                    fr6Var.I = false;
                    ut6Var.T1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", fr6Var.M);
                    bundle.putString("ephone", fr6Var.N);
                    bundle.putString("phoneFormated", fr6Var.P);
                    bundle.putString("phoneHash", fr6Var.Q);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ut6Var.x0 = tL_help_termsOfService;
                        }
                        fr6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                fr6 fr6Var2 = fr6Var;
                                switch (b2) {
                                    case 0:
                                        fr6Var2.d0.S1(5, true, bundle2, false);
                                        return;
                                    default:
                                        fr6Var2.d0.S1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        fr6Var.n(new t46(fr6Var, tLObject, bundle, false, (byte) 26));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ut6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new wq6(fr6Var, str, (byte) 1), 10);
                } else {
                    fr6Var.I = false;
                    ut6Var.T1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751163, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751159, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751156, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            ut6Var.S1(0, true, null, true);
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        } else {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751064, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        zq6 zq6Var = fr6Var.W;
                        er6 er6Var = fr6Var.U;
                        try {
                            dr6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            co2[] co2VarArr = dr6Var.f;
                            if (i2 < co2VarArr.length) {
                                co2VarArr[i2].setText("");
                                dr6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (er6Var.getCurrentView() == fr6Var.e) {
                                    er6Var.showNext();
                                    cm.W3(fr6Var.h, false, 1.0f, true, true);
                                }
                                dr6Var.f[0].requestFocus();
                                cm.D3(10.0f, dr6Var, new zq6(fr6Var, (byte) 3));
                                fr6Var.removeCallbacks(zq6Var);
                                fr6Var.postDelayed(zq6Var, 5000L);
                                fr6Var.V = true;
                            }
                        }
                    }
                    if (dr6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            co2[] co2VarArr2 = dr6Var.f;
                            if (i3 < co2VarArr2.length) {
                                co2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                co2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    dr6Var.e = false;
                }
                fr6Var.J = null;
                return;
            default:
                final fr6 fr6Var2 = this.b;
                fr6Var2.I = false;
                ut6 ut6Var2 = fr6Var2.d0;
                ut6Var2.T1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.i0(password, true)) {
                        ek.u0(ut6Var2.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", fr6Var2.P);
                    bundle2.putString("phoneHash", fr6Var2.Q);
                    bundle2.putString("code", str);
                    fr6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            fr6 fr6Var22 = fr6Var2;
                            switch (b2) {
                                case 0:
                                    fr6Var22.d0.S1(5, true, bundle22, false);
                                    return;
                                default:
                                    fr6Var22.d0.S1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ut6Var2.H1(on6.M0(2131745674, null), tL_error.text);
                return;
        }
    }

    public yq6(fr6 fr6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = fr6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
