package defpackage;

import org.telegram.ui.LaunchActivity;
public final class w36 implements r88 {
    public final byte a;
    public final m8a b;

    public w36(m8a m8aVar, byte b) {
        this.a = b;
        this.b = m8aVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        m8a m8aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    m8aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    m8aVar.run();
                    return;
                }
                return;
        }
    }
}
