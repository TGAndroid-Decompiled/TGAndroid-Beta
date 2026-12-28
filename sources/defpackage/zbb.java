package defpackage;

import org.telegram.ui.StickersActivity;
public final class zbb implements Runnable {
    public final byte a;
    public final StickersActivity b;

    public zbb(StickersActivity stickersActivity, byte b) {
        this.a = b;
        this.b = stickersActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        StickersActivity stickersActivity = this.b;
        switch (b) {
            case 0:
                stickersActivity.x0();
                return;
            default:
                stickersActivity.n--;
                return;
        }
    }
}
