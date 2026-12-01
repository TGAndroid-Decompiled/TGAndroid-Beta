package defpackage;
public final class zec extends m28 {
    public final or5 c;

    public zec(String str, zd9 zd9Var) {
        super(str, null, false, 1);
        this.c = or5.q(zd9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        or5 or5Var = this.c;
        if (or5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + or5Var;
    }
}
