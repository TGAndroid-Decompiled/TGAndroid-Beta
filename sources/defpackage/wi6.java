package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wi6 implements Runnable {
    public final byte a = 0;
    public final zi6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public wi6(zi6 zi6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = zi6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        TLRPC.TL_error tL_error = this.c;
        zi6 zi6Var = this.b;
        switch (b) {
            case 0:
                xk6 xk6Var = zi6Var.b0;
                zi6Var.N = false;
                zi6Var.w.invalidate();
                if (tLObject != null) {
                    zi6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    zi6Var.U = tL_auth_sentCode;
                    xk6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            zi6Var.c(true);
                            xk6Var.J1(0, true, null, true);
                            xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = ue6.M0(2131745785, null);
                            xk6Var.z1(M0, ue6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                xk6 xk6Var2 = zi6Var.b0;
                zi6Var.S = false;
                if (tL_error == null) {
                    xk6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                zi6Var.c(true);
                                xk6Var2.J1(0, true, null, true);
                                xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = ue6.M0(2131745785, null);
                                xk6Var2.z1(M02, ue6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131748929, null));
                        }
                    }
                }
                xk6Var2.y1(false, true);
                return;
        }
    }

    public wi6(zi6 zi6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = zi6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
