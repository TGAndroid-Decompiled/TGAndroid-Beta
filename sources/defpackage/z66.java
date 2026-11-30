package defpackage;
public final class z66 implements Runnable {
    public final byte a;
    public final h76 b;
    public final String c;

    public z66(h76 h76Var, String str, byte b) {
        this.a = b;
        this.b = h76Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    h76Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    h76Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    h76Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    h76Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                h76Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    h76Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    h76Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    h76Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (h76Var.a()) {
                    h76Var.w(str);
                    return;
                }
                return;
        }
    }
}
