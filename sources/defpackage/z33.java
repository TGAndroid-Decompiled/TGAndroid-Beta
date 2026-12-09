package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
public final class z33 extends y43 {
    public final Context e;
    public p43 f;
    public Executor g;
    public CancellationSignal h;
    public final y33 i;

    public z33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y33(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
