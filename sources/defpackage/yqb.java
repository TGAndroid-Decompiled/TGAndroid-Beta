package defpackage;
public final class yqb implements Runnable {
    public final byte a;
    public final qrb b;
    public final b73 c;

    public yqb(qrb qrbVar, b73 b73Var, byte b) {
        this.a = b;
        this.b = qrbVar;
        this.c = b73Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        b73 b73Var = this.c;
        qrb qrbVar = this.b;
        switch (b) {
            case 0:
                if (!qrbVar.i) {
                    qrbVar.f = b73Var;
                    qrbVar.a();
                    Runnable runnable2 = qrbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (b73Var != null) {
                    qrb.M = qrbVar.b;
                    qrb.N = b73Var;
                }
                if (!qrbVar.i) {
                    qrbVar.f = b73Var;
                    if (b73Var != null && (runnable = qrbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
