package defpackage;
public final class zfc extends g38 {
    public final js5 c;

    public zfc(String str, te9 te9Var) {
        super(str, null, false, 1);
        this.c = js5.q(te9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        js5 js5Var = this.c;
        if (js5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + js5Var;
    }
}
