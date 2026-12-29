package defpackage;

import org.telegram.ui.LaunchActivity;
public final class z66 implements Runnable {
    public final byte a;
    public final m66 b;

    public z66(m66 m66Var, byte b) {
        this.a = b;
        this.b = m66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m66 m66Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    m66Var.run();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    m66Var.run();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    m66Var.run();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
        }
    }
}
