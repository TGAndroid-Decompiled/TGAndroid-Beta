package defpackage;

import org.telegram.ui.LaunchActivity;
public final class yc6 implements Runnable {
    public final byte a;
    public final mc6 b;

    public yc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
        }
    }
}
