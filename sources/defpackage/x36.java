package defpackage;

import org.telegram.ui.LaunchActivity;
public final class x36 implements Runnable {
    public final byte a;
    public final nk5 b;

    public x36(nk5 nk5Var, byte b) {
        this.a = b;
        this.b = nk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nk5 nk5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    return;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
        }
    }
}
