package defpackage;

import android.content.DialogInterface;
public final class zo0 implements Runnable {
    public final byte a;
    public final ip0 b;

    public zo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                bm.w1(ip0Var.j1);
                return;
            case 1:
                dv7.f(njc.t0).k(195, ip0Var.S1, Boolean.TRUE);
                return;
            case 2:
                dv7.f(njc.t0).k(195, ip0Var.S1, Boolean.FALSE);
                return;
            case 3:
                lt8 lt8Var = new lt8(ip0Var.n1, ip0Var.a, null, ip0Var.H0);
                lt8Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b2) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                lt8Var.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b2) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                lt8Var.show();
                return;
            default:
                lt8 lt8Var2 = new lt8(ip0Var.n1, ip0Var.a, null, ip0Var.H0);
                lt8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b2) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(false);
                                    return;
                                }
                                return;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                lt8Var2.setOnShowListener(new DialogInterface.OnShowListener() {
                    @Override
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b2 = r2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b2) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(true);
                                    return;
                                }
                                return;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                lt8Var2.show();
                return;
        }
    }
}
