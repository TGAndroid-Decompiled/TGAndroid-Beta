package defpackage;
public final class zp0 extends i7e {
    public final byte a;
    public final Object b;

    public zp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                bq0 bq0Var = (bq0) obj;
                xg2 xg2Var = bq0Var.j;
                if (xg2Var != null) {
                    bq0Var.j = null;
                    xg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                zf4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((n98) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                zf4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                zf4.b("PasscodeView onAuthenticationFailed");
                ((n98) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(pk0 pk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zf4.b("BotBiometry onAuthenticationSucceeded");
                bq0 bq0Var = (bq0) obj;
                xg2 xg2Var = bq0Var.j;
                if (xg2Var != null) {
                    bq0Var.j = null;
                    xg2Var.a(Boolean.TRUE, pk0Var);
                    return;
                }
                return;
            default:
                zf4.b("PasscodeView onAuthenticationSucceeded");
                ((n98) obj).n(true);
                return;
        }
    }
}
