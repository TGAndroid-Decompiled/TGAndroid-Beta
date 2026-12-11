package defpackage;
public final class zi3 implements sk7 {
    public final byte a;
    public final am3 b;

    public zi3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                am3Var.W1 = z;
                li7.f1().edit().putBoolean("askAboutContacts", am3Var.W1).apply();
                am3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                am3Var.W1 = z;
                li7.f1().edit().putBoolean("askAboutContacts", am3Var.W1).commit();
                am3Var.C2(false);
                return;
        }
    }
}
