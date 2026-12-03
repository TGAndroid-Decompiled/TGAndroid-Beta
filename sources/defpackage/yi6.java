package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class yi6 implements RequestDelegate {
    public final byte a;
    public final gj6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public yi6(gj6 gj6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = gj6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final gj6 gj6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                pl.e3(new Runnable() {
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
                        gj6 gj6Var2 = gj6Var;
                        switch (b) {
                            case 0:
                                tl6 tl6Var = gj6Var2.a0;
                                if (tl6Var.getParentActivity() != null) {
                                    gj6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        tl6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gj6Var2.getContext());
                                            String M0 = qf6.M0(2131748472, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            fc8 g = fc8.g();
                                            qdVar.U = pl.U2(qf6.a0(null, null, 2131748473, qf6.a(g.f("+" + gj6Var2.M))));
                                            a10.u(null, 2131747545, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) tl6Var).currentAccount;
                                            rj.c0(i, tL_error2, tl6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            tl6Var.J1(0, true, null, true);
                                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                tl6 tl6Var2 = gj6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = gj6Var2.E.getString("emailPattern");
                                        gj6Var2.y = true;
                                    }
                                    tl6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) tl6Var2).currentAccount;
                                        rj.c0(i2, tL_error2, tl6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    tl6Var2.J1(0, true, null, true);
                                    tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final gj6 gj6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                pl.e3(new Runnable() {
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
                        gj6 gj6Var22 = gj6Var2;
                        switch (b) {
                            case 0:
                                tl6 tl6Var = gj6Var22.a0;
                                if (tl6Var.getParentActivity() != null) {
                                    gj6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        tl6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gj6Var22.getContext());
                                            String M0 = qf6.M0(2131748472, null);
                                            qd qdVar = alertDialog$Builder.a;
                                            qdVar.S = M0;
                                            fc8 g = fc8.g();
                                            qdVar.U = pl.U2(qf6.a0(null, null, 2131748473, qf6.a(g.f("+" + gj6Var22.M))));
                                            a10.u(null, 2131747545, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) tl6Var).currentAccount;
                                            rj.c0(i, tL_error2, tl6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            tl6Var.J1(0, true, null, true);
                                            tl6Var.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                tl6 tl6Var2 = gj6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = gj6Var22.E.getString("emailPattern");
                                        gj6Var22.y = true;
                                    }
                                    tl6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) tl6Var2).currentAccount;
                                        rj.c0(i2, tL_error2, tl6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    tl6Var2.J1(0, true, null, true);
                                    tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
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
