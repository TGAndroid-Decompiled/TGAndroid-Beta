package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class zr6 implements RequestDelegate {
    public final byte a;
    public final js6 b;
    public final Bundle c;
    public final vwc d;

    public zr6(js6 js6Var, Bundle bundle, vwc vwcVar, byte b) {
        this.a = b;
        this.b = js6Var;
        this.c = bundle;
        this.d = vwcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final js6 js6Var = this.b;
                final Bundle bundle = this.c;
                final vwc vwcVar = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        vwc vwcVar2 = vwcVar;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        js6 js6Var2 = js6Var;
                        switch (b) {
                            case 0:
                                xu6 xu6Var = js6Var2.d0;
                                if (xu6Var.getParentActivity() != null) {
                                    js6Var2.c0 = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        xu6Var.F1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(js6Var2.getContext());
                                            String M0 = qo6.M0(2131748368, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            wn8 g = wn8.g();
                                            dfVar.X = an.X2(qo6.a0(null, null, 2131748369, qo6.a(g.f("+" + js6Var2.P))));
                                            w50.v(null, 2131747396, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) xu6Var).currentAccount;
                                            dl.c0(i, tL_error2, xu6Var, vwcVar2, new Object[0]);
                                            return;
                                        } else {
                                            xu6Var.a2(0, true, null, true);
                                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                xu6 xu6Var2 = js6Var2.d0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = js6Var2.H.getString("emailPattern");
                                        js6Var2.y = true;
                                    }
                                    xu6Var2.F1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) xu6Var2).currentAccount;
                                        dl.c0(i2, tL_error2, xu6Var2, vwcVar2, new Object[0]);
                                        return;
                                    }
                                    xu6Var2.a2(0, true, null, true);
                                    xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final js6 js6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final vwc vwcVar2 = this.d;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        vwc vwcVar22 = vwcVar2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        js6 js6Var22 = js6Var2;
                        switch (b) {
                            case 0:
                                xu6 xu6Var = js6Var22.d0;
                                if (xu6Var.getParentActivity() != null) {
                                    js6Var22.c0 = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        xu6Var.F1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(js6Var22.getContext());
                                            String M0 = qo6.M0(2131748368, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            wn8 g = wn8.g();
                                            dfVar.X = an.X2(qo6.a0(null, null, 2131748369, qo6.a(g.f("+" + js6Var22.P))));
                                            w50.v(null, 2131747396, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) xu6Var).currentAccount;
                                            dl.c0(i, tL_error2, xu6Var, vwcVar22, new Object[0]);
                                            return;
                                        } else {
                                            xu6Var.a2(0, true, null, true);
                                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                xu6 xu6Var2 = js6Var22.d0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = js6Var22.H.getString("emailPattern");
                                        js6Var22.y = true;
                                    }
                                    xu6Var2.F1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) xu6Var2).currentAccount;
                                        dl.c0(i2, tL_error2, xu6Var2, vwcVar22, new Object[0]);
                                        return;
                                    }
                                    xu6Var2.a2(0, true, null, true);
                                    xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
