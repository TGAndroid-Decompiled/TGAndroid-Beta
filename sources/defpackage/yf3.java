package defpackage;
public final class yf3 implements Runnable {
    public final byte a;
    public final ag3 b;
    public final Runnable c;
    public final uu2 d;

    public yf3(ag3 ag3Var, Runnable runnable, uu2 uu2Var, byte b) {
        this.a = b;
        this.b = ag3Var;
        this.c = runnable;
        this.d = uu2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final uu2 uu2Var = this.d;
        final Runnable runnable = this.c;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                ag3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu2 uu2Var2 = uu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) uu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) uu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) uu2Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                ag3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu2 uu2Var2 = uu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) uu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) uu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) uu2Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ag3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        uu2 uu2Var2 = uu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) uu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) uu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) uu2Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
