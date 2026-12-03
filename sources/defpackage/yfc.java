package defpackage;
public final class yfc extends f38 {
    public final is5 c;

    public yfc(String str, se9 se9Var) {
        super(str, null, false, 1);
        this.c = is5.q(se9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        is5 is5Var = this.c;
        if (is5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + is5Var;
    }
}
