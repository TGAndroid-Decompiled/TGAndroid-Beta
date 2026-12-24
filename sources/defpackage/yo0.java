package defpackage;

import android.content.DialogInterface;
public final class yo0 implements Runnable {
    public final byte a;
    public final hp0 b;

    public yo0(hp0 hp0Var, byte b) {
        this.a = b;
        this.b = hp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                bm.x1(hp0Var.j1);
                return;
            case 1:
                xw7.f(znc.t0).k(195, hp0Var.S1, Boolean.TRUE);
                return;
            case 2:
                xw7.f(znc.t0).k(195, hp0Var.S1, Boolean.FALSE);
                return;
            case 3:
                yv8 yv8Var = new yv8(hp0Var.n1, hp0Var.a, null, hp0Var.H0);
                yv8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b2) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                yv8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b2) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                yv8Var.show();
                return;
            default:
                yv8 yv8Var2 = new yv8(hp0Var.n1, hp0Var.a, null, hp0Var.H0);
                yv8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b2) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                yv8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b2) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                yv8Var2.show();
                return;
        }
    }
}
