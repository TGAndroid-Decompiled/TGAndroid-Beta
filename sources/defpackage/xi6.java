package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi6 implements Runnable {
    public final byte a = 0;
    public final aj6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public xi6(aj6 aj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = aj6Var;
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
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                yk6 yk6Var = aj6Var.b0;
                aj6Var.N = false;
                aj6Var.w.invalidate();
                if (tLObject != null) {
                    aj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    aj6Var.U = tL_auth_sentCode;
                    yk6Var.p1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            aj6Var.c(true);
                            yk6Var.I1(0, true, null, true);
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = ve6.M0(2131745790, null);
                            yk6Var.y1(M0, ve6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                yk6 yk6Var2 = aj6Var.b0;
                aj6Var.S = false;
                if (tL_error == null) {
                    yk6Var2.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                aj6Var.c(true);
                                yk6Var2.I1(0, true, null, true);
                                yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = ve6.M0(2131745790, null);
                                yk6Var2.y1(M02, ve6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131748929, null));
                        }
                    }
                }
                yk6Var2.x1(false, true);
                return;
        }
    }

    public xi6(aj6 aj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = aj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
