package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class w96 implements jic {
    public final byte a;
    public final da6 b;
    public final String c;

    public w96(da6 da6Var, String str, byte b) {
        this.a = b;
        this.b = da6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                da6Var.c();
                if (passkeys != null) {
                    da6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        da6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                o85 o85Var = (o85) obj;
                String str2 = (String) obj2;
                da6Var.c();
                if (o85Var == null) {
                    if (str2 == null) {
                        str2 = qf6.M0(2131742547, null);
                    }
                    c41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    t85.D(S.getContext(), da6Var.b, o85Var, null, S.getResourceProvider(), null, new v96(da6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
