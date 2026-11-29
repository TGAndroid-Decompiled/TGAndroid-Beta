package defpackage;
public final class zh3 implements hh7 {
    public final byte a;
    public final bl3 b;

    public zh3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                bl3Var.W1 = z;
                ye7.g1().edit().putBoolean("askAboutContacts", bl3Var.W1).apply();
                bl3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                bl3Var.W1 = z;
                ye7.g1().edit().putBoolean("askAboutContacts", bl3Var.W1).commit();
                bl3Var.C2(false);
                return;
        }
    }
}
