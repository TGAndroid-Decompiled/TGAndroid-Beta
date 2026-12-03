package defpackage;
public final class zf3 implements Runnable {
    public final byte a;
    public final bg3 b;
    public final Runnable c;
    public final vu2 d;

    public zf3(bg3 bg3Var, Runnable runnable, vu2 vu2Var, byte b) {
        this.a = b;
        this.b = bg3Var;
        this.c = runnable;
        this.d = vu2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final vu2 vu2Var = this.d;
        final Runnable runnable = this.c;
        bg3 bg3Var = this.b;
        switch (b) {
            case 0:
                bg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                bg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                bg3Var.a.execute(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b2) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
