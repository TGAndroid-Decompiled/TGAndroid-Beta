package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class yed extends Handler {
    public yed(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
