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
public final class wg6 implements Runnable {
    public final byte a = 0;
    public final dh6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public wg6(dh6 dh6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = dh6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        final dh6 dh6Var = this.b;
        switch (b) {
            case 0:
                bh6 bh6Var = dh6Var.a;
                rj6 rj6Var = dh6Var.a0;
                rj6Var.y1(false, true);
                if (tL_error == null) {
                    dh6Var.F = false;
                    rj6Var.K1(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", dh6Var.J);
                    bundle.putString("ephone", dh6Var.K);
                    bundle.putString("phoneFormated", dh6Var.M);
                    bundle.putString("phoneHash", dh6Var.N);
                    bundle.putString("code", str);
                    if (tLObject instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            rj6Var.s0 = tL_help_termsOfService;
                        }
                        dh6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                dh6 dh6Var2 = dh6Var;
                                switch (b2) {
                                    case 0:
                                        dh6Var2.a0.J1(5, true, bundle2, false);
                                        return;
                                    default:
                                        dh6Var2.a0.J1(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        dh6Var.n(new gu5(dh6Var, tLObject, bundle, (byte) 24));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) rj6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ug6(dh6Var, str, (byte) 1), 10);
                } else {
                    dh6Var.F = false;
                    rj6Var.K1(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751137, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751133, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751130, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            rj6Var.J1(0, true, null, true);
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                        } else {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        xg6 xg6Var = dh6Var.T;
                        ch6 ch6Var = dh6Var.R;
                        try {
                            bh6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            vl2[] vl2VarArr = bh6Var.f;
                            if (i2 < vl2VarArr.length) {
                                vl2VarArr[i2].setText("");
                                bh6Var.f[i2].A(1.0f);
                                i2++;
                            } else {
                                if (ch6Var.getCurrentView() == dh6Var.e) {
                                    ch6Var.showNext();
                                    hm.T3(dh6Var.h, false, 1.0f, true, true);
                                }
                                bh6Var.f[0].requestFocus();
                                hm.A3(10.0f, bh6Var, new xg6(dh6Var, (byte) 3));
                                dh6Var.removeCallbacks(xg6Var);
                                dh6Var.postDelayed(xg6Var, 5000L);
                                dh6Var.S = true;
                            }
                        }
                    }
                    if (bh6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            vl2[] vl2VarArr2 = bh6Var.f;
                            if (i3 < vl2VarArr2.length) {
                                vl2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                vl2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    bh6Var.e = false;
                }
                dh6Var.G = null;
                return;
            default:
                dh6Var.F = false;
                rj6 rj6Var2 = dh6Var.a0;
                rj6Var2.K1(false, true);
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    if (!TwoStepVerificationActivity.b0(password, true)) {
                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                    password.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", dh6Var.M);
                    bundle2.putString("phoneHash", dh6Var.N);
                    bundle2.putString("code", str);
                    dh6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            dh6 dh6Var2 = dh6Var;
                            switch (b2) {
                                case 0:
                                    dh6Var2.a0.J1(5, true, bundle22, false);
                                    return;
                                default:
                                    dh6Var2.a0.J1(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                rj6Var2.z1(nd6.M0(2131745766, null), tL_error.text);
                return;
        }
    }

    public wg6(dh6 dh6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = dh6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
