package defpackage;
public final class zfc extends g38 {
    public final ks5 c;

    public zfc(String str, te9 te9Var) {
        super(str, null, false, 1);
        this.c = ks5.q(te9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        ks5 ks5Var = this.c;
        if (ks5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + ks5Var;
    }
}
