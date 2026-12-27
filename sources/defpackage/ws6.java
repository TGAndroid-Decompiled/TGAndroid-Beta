package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ws6 implements Runnable {
    public final byte a = 0;
    public final ys6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public ws6(ys6 ys6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ys6Var;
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
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                xu6 xu6Var = ys6Var.e0;
                ys6Var.Q = false;
                ys6Var.w.invalidate();
                if (tLObject != null) {
                    ys6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ys6Var.a0 = tL_auth_sentCode;
                    xu6Var.F1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var.c(true);
                            xu6Var.a2(0, true, null, true);
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = qo6.M0(2131745632, null);
                            xu6Var.P1(M0, qo6.M0(2131751028, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                xu6 xu6Var2 = ys6Var.e0;
                ys6Var.V = false;
                if (tL_error == null) {
                    xu6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                ys6Var.c(true);
                                xu6Var2.a2(0, true, null, true);
                                xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = qo6.M0(2131745632, null);
                                xu6Var2.P1(M02, qo6.M0(2131751028, null) + "\n" + tL_error.text);
                            }
                        } else {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                        }
                    }
                }
                xu6Var2.O1(false, true);
                return;
        }
    }

    public ws6(ys6 ys6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ys6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
