package defpackage;
public final class zpb implements Runnable {
    public final byte a;
    public final rqb b;
    public final z63 c;

    public zpb(rqb rqbVar, z63 z63Var, byte b) {
        this.a = b;
        this.b = rqbVar;
        this.c = z63Var;
    }

    @Override
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        z63 z63Var = this.c;
        rqb rqbVar = this.b;
        switch (b) {
            case 0:
                if (!rqbVar.i) {
                    rqbVar.f = z63Var;
                    rqbVar.a();
                    Runnable runnable2 = rqbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (z63Var != null) {
                    rqb.M = rqbVar.b;
                    rqb.N = z63Var;
                }
                if (!rqbVar.i) {
                    rqbVar.f = z63Var;
                    if (z63Var != null && (runnable = rqbVar.e) != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
