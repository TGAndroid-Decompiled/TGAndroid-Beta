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
public final class zi6 implements Runnable {
    public final byte a = 0;
    public final gj6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public zi6(gj6 gj6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = gj6Var;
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
                final gj6 gj6Var = this.b;
                ej6 ej6Var = gj6Var.a;
                tl6 tl6Var = gj6Var.a0;
                tl6Var.y1(false, true);
                if (tL_error == null) {
                    gj6Var.F = false;
                    tl6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", gj6Var.J);
                    bundle.putString("ephone", gj6Var.K);
                    bundle.putString("phoneFormated", gj6Var.M);
                    bundle.putString("phoneHash", gj6Var.N);
                    bundle.putString("code", str);
                    TLObject tLObject = this.d;
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            tl6Var.s0 = tL_help_termsOfService;
                        }
                        gj6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                gj6 gj6Var2 = gj6Var;
                                switch (b2) {
                                    case 0:
                                        gj6Var2.a0.J1(5, true, bundle2, false);
                                        return;
                                    default:
                                        gj6Var2.a0.J1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        gj6Var.n(new qw5(gj6Var, tLObject, bundle, false, (byte) 23));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new xi6(gj6Var, str, (byte) 1), 10);
                } else {
                    gj6Var.F = false;
                    tl6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751161, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751157, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751154, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            tl6Var.J1(0, true, null, true);
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                        } else {
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        aj6 aj6Var = gj6Var.T;
                        fj6 fj6Var = gj6Var.R;
                        try {
                            ej6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            fm2[] fm2VarArr = ej6Var.f;
                            if (i2 < fm2VarArr.length) {
                                fm2VarArr[i2].setText("");
                                ej6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (fj6Var.getCurrentView() == gj6Var.e) {
                                    fj6Var.showNext();
                                    pl.V3(gj6Var.h, false, 1.0f, true, true);
                                }
                                ej6Var.f[0].requestFocus();
                                pl.C3(10.0f, ej6Var, new aj6(gj6Var, (byte) 3));
                                gj6Var.removeCallbacks(aj6Var);
                                gj6Var.postDelayed(aj6Var, 5000L);
                                gj6Var.S = true;
                            }
                        }
                    }
                    if (ej6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            fm2[] fm2VarArr2 = ej6Var.f;
                            if (i3 < fm2VarArr2.length) {
                                fm2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                fm2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    ej6Var.e = false;
                }
                gj6Var.G = null;
                return;
            default:
                final gj6 gj6Var2 = this.b;
                gj6Var2.F = false;
                tl6 tl6Var2 = gj6Var2.a0;
                tl6Var2.K1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) this.d;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", gj6Var2.M);
                    bundle2.putString("phoneHash", gj6Var2.N);
                    bundle2.putString("code", str);
                    gj6Var2.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            gj6 gj6Var22 = gj6Var2;
                            switch (b2) {
                                case 0:
                                    gj6Var22.a0.J1(5, true, bundle22, false);
                                    return;
                                default:
                                    gj6Var22.a0.J1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                tl6Var2.z1(qf6.M0(2131745783, null), tL_error.text);
                return;
        }
    }

    public zi6(gj6 gj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = gj6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
