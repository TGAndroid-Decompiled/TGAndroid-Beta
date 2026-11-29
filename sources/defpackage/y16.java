package defpackage;

import org.telegram.ui.LaunchActivity;
public final class y16 implements Runnable {
    public final byte a;
    public final hi5 b;

    public y16(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
        }
    }
}
