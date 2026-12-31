package defpackage;
public final class zgf extends k48 {
    public final vr5 c;

    public zgf(String str, wd9 wd9Var) {
        super(str, null, false, 1);
        this.c = vr5.q(wd9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        vr5 vr5Var = this.c;
        if (vr5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + vr5Var;
    }
}
