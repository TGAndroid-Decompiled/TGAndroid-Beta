package defpackage;
public final class ym3 implements ts7 {
    public final byte a;
    public final zp3 b;

    public ym3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                zp3Var.Z1 = z;
                kq7.h1().edit().putBoolean("askAboutContacts", zp3Var.Z1).apply();
                zp3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                zp3Var.Z1 = z;
                kq7.h1().edit().putBoolean("askAboutContacts", zp3Var.Z1).commit();
                zp3Var.J2(false);
                return;
        }
    }
}
