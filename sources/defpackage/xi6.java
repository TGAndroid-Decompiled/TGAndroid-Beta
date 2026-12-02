package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xi6 implements RequestDelegate {
    public final byte a;
    public final fj6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public xi6(fj6 fj6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fj6 fj6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = tL_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        fj6 fj6Var2 = fj6Var;
                        switch (b) {
                            case 0:
                                sl6 sl6Var = fj6Var2.a0;
                                if (sl6Var.getParentActivity() != null) {
                                    fj6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        sl6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fj6Var2.getContext());
                                            String M0 = pf6.M0(2131748472, null);
                                            pd pdVar = alertDialog$Builder.a;
                                            pdVar.S = M0;
                                            fc8 f = fc8.f();
                                            pdVar.U = ol.T2(pf6.a0(null, null, 2131748473, pf6.a(f.e("+" + fj6Var2.M))));
                                            z00.u(null, 2131747545, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) sl6Var).currentAccount;
                                            qj.c0(i, tL_error2, sl6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            sl6Var.J1(0, true, null, true);
                                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                sl6 sl6Var2 = fj6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = fj6Var2.E.getString("emailPattern");
                                        fj6Var2.y = true;
                                    }
                                    sl6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) sl6Var2).currentAccount;
                                        qj.c0(i2, tL_error2, sl6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    sl6Var2.J1(0, true, null, true);
                                    sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final fj6 fj6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail22 = tL_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        fj6 fj6Var22 = fj6Var2;
                        switch (b) {
                            case 0:
                                sl6 sl6Var = fj6Var22.a0;
                                if (sl6Var.getParentActivity() != null) {
                                    fj6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        sl6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fj6Var22.getContext());
                                            String M0 = pf6.M0(2131748472, null);
                                            pd pdVar = alertDialog$Builder.a;
                                            pdVar.S = M0;
                                            fc8 f = fc8.f();
                                            pdVar.U = ol.T2(pf6.a0(null, null, 2131748473, pf6.a(f.e("+" + fj6Var22.M))));
                                            z00.u(null, 2131747545, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) sl6Var).currentAccount;
                                            qj.c0(i, tL_error2, sl6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            sl6Var.J1(0, true, null, true);
                                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                sl6 sl6Var2 = fj6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = fj6Var22.E.getString("emailPattern");
                                        fj6Var22.y = true;
                                    }
                                    sl6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) sl6Var2).currentAccount;
                                        qj.c0(i2, tL_error2, sl6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    sl6Var2.J1(0, true, null, true);
                                    sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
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
