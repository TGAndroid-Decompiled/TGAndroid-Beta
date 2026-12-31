package defpackage;
public final class w9b implements Runnable {
    public final byte a;
    public final qab b;
    public final oh2 c;

    public w9b(qab qabVar, oh2 oh2Var, byte b) {
        this.a = b;
        this.b = qabVar;
        this.c = oh2Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        oh2 oh2Var = this.c;
        qab qabVar = this.b;
        switch (b) {
            case 0:
                if (!qabVar.i) {
                    qabVar.f = oh2Var;
                    qabVar.a();
                    Runnable runnable2 = qabVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (oh2Var != null) {
                    qab.T = qabVar.b;
                    qab.U = oh2Var;
                }
                if (!qabVar.i) {
                    qabVar.f = oh2Var;
                    if (oh2Var != null && (runnable = qabVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
