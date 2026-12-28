package defpackage;

import org.telegram.ui.LaunchActivity;
public final class w66 implements Runnable {
    public final byte a;
    public final j66 b;

    public w66(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    j66Var.run();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    j66Var.run();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    j66Var.run();
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
        }
    }
}
