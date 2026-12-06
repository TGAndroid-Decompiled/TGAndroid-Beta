package defpackage;
public final class wj0 implements Runnable {
    public final byte a;
    public final fk0 b;

    public wj0(fk0 fk0Var, byte b) {
        this.a = b;
        this.b = fk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk0 fk0Var = this.b;
        switch (b) {
            case 0:
                qk0 qk0Var = fk0Var.m0;
                q1e q1eVar = qk0Var.c;
                q1e q1eVar2 = q1eVar;
                if (q1eVar == null) {
                    ?? obj = new Object();
                    qk0Var.c = obj;
                    q1eVar2 = obj;
                }
                q1eVar2.b();
                return;
            default:
                fk0Var.m0.u = false;
                return;
        }
    }
}
