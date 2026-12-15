package defpackage;
public final class yjc extends s68 {
    public final wu5 c;

    public yjc(String str, fi9 fi9Var) {
        super(str, null, false, 1);
        this.c = wu5.q(fi9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        wu5 wu5Var = this.c;
        if (wu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + wu5Var;
    }
}
