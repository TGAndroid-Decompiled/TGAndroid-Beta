package defpackage;
public final class xi6 implements Runnable {
    public final byte a;
    public final ej6 b;
    public final String c;

    public xi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ej6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ej6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ej6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ej6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    ej6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ej6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ej6Var.y("emailRow");
                    return;
                }
                return;
            case 2:
                ej6Var.x(str);
                return;
            default:
                if (ej6Var.a()) {
                    ej6Var.x(str);
                    return;
                }
                return;
        }
    }
}
