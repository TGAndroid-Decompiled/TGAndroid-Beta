package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
public final class ze1 extends ContentObserver {
    public final byte a;

    public ze1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                gp.C(gp.g());
                return;
            default:
                s0g.e.set(true);
                return;
        }
    }
}
