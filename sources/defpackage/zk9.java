package defpackage;
public final class zk9 implements Runnable {
    public final byte a;
    public final em9 b;
    public final cb9 c;

    public zk9(em9 em9Var, cb9 cb9Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = cb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cb9 cb9Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.setItemAnimator(cb9Var);
                return;
            case 1:
                em9Var.setItemAnimator(cb9Var);
                return;
            default:
                em9Var.setItemAnimator(cb9Var);
                return;
        }
    }
}
