package defpackage;
public final class w8f extends u88 {
    public final fv5 c;

    public w8f(String str, gj9 gj9Var) {
        super(str, null, false, 1);
        this.c = fv5.q(gj9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        fv5 fv5Var = this.c;
        if (fv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + fv5Var;
    }
}
