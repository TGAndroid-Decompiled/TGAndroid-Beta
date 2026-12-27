package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class yi6 implements jhe {
    public final byte a;
    public final ej6 b;
    public final String c;

    public yi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ghc ghcVar = (ghc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ej6Var.c();
                if (ghcVar != null) {
                    ej6Var.v(new PasskeysActivity(ghcVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ej6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                sg5 sg5Var = (sg5) obj;
                String str2 = (String) obj2;
                ej6Var.c();
                if (sg5Var == null) {
                    if (str2 == null) {
                        str2 = qo6.M0(2131742351, null);
                    }
                    x51.c0(str2);
                    return;
                }
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    wg5.D(T.getContext(), ej6Var.b, sg5Var, null, T.getResourceProvider(), null, new xi6(ej6Var, str, (byte) 2));
                    return;
                }
                return;
        }
    }
}
