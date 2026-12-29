package defpackage;
public final class xc6 implements Runnable {
    public final byte a;
    public final dd6 b;
    public final String c;

    public xc6(dd6 dd6Var, String str, byte b) {
        this.a = b;
        this.b = dd6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    dd6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    dd6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    dd6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    dd6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    dd6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    dd6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    dd6Var.y("emailRow");
                    return;
                }
                return;
            case 2:
                dd6Var.x(str);
                return;
            default:
                if (dd6Var.a()) {
                    dd6Var.x(str);
                    return;
                }
                return;
        }
    }
}
