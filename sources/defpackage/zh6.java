package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zh6 implements Runnable {
    public final byte a = 0;
    public final ci6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public zh6(ci6 ci6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ci6Var;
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
        ci6 ci6Var = this.b;
        switch (b) {
            case 0:
                ak6 ak6Var = ci6Var.b0;
                ci6Var.N = false;
                ci6Var.w.invalidate();
                if (tLObject != null) {
                    ci6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ci6Var.U = tL_auth_sentCode;
                    ak6Var.p1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ci6Var.c(true);
                            ak6Var.I1(0, true, null, true);
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = xd6.M0(2131745790, null);
                            ak6Var.y1(M0, xd6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                ak6 ak6Var2 = ci6Var.b0;
                ci6Var.S = false;
                if (tL_error == null) {
                    ak6Var2.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                ci6Var.c(true);
                                ak6Var2.I1(0, true, null, true);
                                ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = xd6.M0(2131745790, null);
                                ak6Var2.y1(M02, xd6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, null));
                        }
                    }
                }
                ak6Var2.x1(false, true);
                return;
        }
    }

    public zh6(ci6 ci6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ci6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
