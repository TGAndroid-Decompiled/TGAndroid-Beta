package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class ydd extends Handler {
    public ydd(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
