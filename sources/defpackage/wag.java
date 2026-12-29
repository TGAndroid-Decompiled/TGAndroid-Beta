package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class wag extends Handler {
    public wag(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
