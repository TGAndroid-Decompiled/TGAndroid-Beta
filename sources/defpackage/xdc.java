package defpackage;
public final class xdc extends l18 {
    public final sq5 c;

    public xdc(String str, yc9 yc9Var) {
        super(str, null, false, 1);
        this.c = sq5.q(yc9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        sq5 sq5Var = this.c;
        if (sq5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + sq5Var;
    }
}
