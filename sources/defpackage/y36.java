package defpackage;

import org.telegram.ui.LaunchActivity;
public final class y36 implements Runnable {
    public final byte a;
    public final ok5 b;

    public y36(ok5 ok5Var, byte b) {
        this.a = b;
        this.b = ok5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok5 ok5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
        }
    }
}
