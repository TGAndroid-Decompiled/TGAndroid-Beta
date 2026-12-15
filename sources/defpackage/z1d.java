package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class z1d implements Runnable {
    public final a2d a;

    public z1d(a2d a2dVar) {
        this.a = a2dVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        a2d a2dVar = this.a;
        WeakHashMap weakHashMap = a2dVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new bi((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            a2dVar.a();
        } else {
            a2dVar.d.postDelayed(this, 250L);
        }
    }
}
