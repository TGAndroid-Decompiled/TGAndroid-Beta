package defpackage;
public final class zg3 implements lg7 {
    public final byte a;
    public final dk3 b;

    public zg3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                dk3Var.W1 = z;
                ce7.f1().edit().putBoolean("askAboutContacts", dk3Var.W1).apply();
                dk3Var.B2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                dk3Var.W1 = z;
                ce7.f1().edit().putBoolean("askAboutContacts", dk3Var.W1).commit();
                dk3Var.B2(false);
                return;
        }
    }
}
