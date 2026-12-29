package defpackage;

import org.telegram.messenger.PushListenerController;
public final class x28 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;

    public x28(int i, String str) {
        this.c = i;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                o41 t = d38.h().t(fj6.a0(null, null, i, str), null);
                t.u = true;
                t.j();
                return;
            default:
                PushListenerController.lambda$sendRegistrationToServer$1(str, i);
                return;
        }
    }

    public x28(String str, int i) {
        this.b = str;
        this.c = i;
    }
}
