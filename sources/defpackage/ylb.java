package defpackage;

import android.os.Handler;
import android.os.Looper;
public final class ylb {
    public static final ylb a = new Object();

    public final amb a(Looper looper, Handler.Callback callback) {
        return new amb(new Handler(looper, callback));
    }
}
