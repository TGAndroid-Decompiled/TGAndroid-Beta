package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class x1d implements Runnable {
    public final y1d a;

    public x1d(y1d y1dVar) {
        this.a = y1dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        y1d y1dVar = this.a;
        WeakHashMap weakHashMap = y1dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            y1dVar.a();
        } else {
            y1dVar.d.postDelayed(this, 250L);
        }
    }
}
