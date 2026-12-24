package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class wx2 extends ContentObserver {
    public final vc a;
    public final yx2 b;

    public wx2(yx2 yx2Var) {
        super(null);
        this.b = yx2Var;
        this.a = new vc((byte) 26);
    }

    @Override
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override
    public final void onChange(boolean z) {
        super.onChange(z);
        synchronized (this.b.f) {
            if (this.b.d) {
                return;
            }
            Utilities.e.a(this.a);
            Utilities.e.c(this.a, 500L);
        }
    }
}
