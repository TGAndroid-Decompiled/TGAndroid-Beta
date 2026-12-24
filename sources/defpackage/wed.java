package defpackage;

import android.os.SystemClock;
import j$.util.Collection;
import java.util.WeakHashMap;
public final class wed implements Runnable {
    public final xed a;

    public wed(xed xedVar) {
        this.a = xedVar;
    }

    @Override
    public final void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        xed xedVar = this.a;
        WeakHashMap weakHashMap = xedVar.e;
        Collection.EL.removeIf(weakHashMap.entrySet(), new cj((byte) 3, uptimeMillis));
        if (weakHashMap.isEmpty()) {
            xedVar.a();
        } else {
            xedVar.d.postDelayed(this, 250L);
        }
    }
}
