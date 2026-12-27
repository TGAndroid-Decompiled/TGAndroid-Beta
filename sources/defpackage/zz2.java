package defpackage;

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;
public final class zz2 extends ContentObserver {
    public final wd a;
    public final b03 b;

    public zz2(b03 b03Var) {
        super(null);
        this.b = b03Var;
        this.a = new wd((byte) 25);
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
