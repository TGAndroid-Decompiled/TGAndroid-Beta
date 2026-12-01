package defpackage;
public final class z86 implements Runnable {
    public final byte a;
    public final i96 b;
    public final String c;

    public z86(i96 i96Var, String str, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    i96Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    i96Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    i96Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    i96Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                i96Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    i96Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    i96Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    i96Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (i96Var.a()) {
                    i96Var.w(str);
                    return;
                }
                return;
        }
    }
}
