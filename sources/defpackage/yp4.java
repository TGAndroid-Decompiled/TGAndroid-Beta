package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class yp4 implements jf0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (aq4.k) {
            ArrayList arrayList = new ArrayList(aq4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                aq4 aq4Var = (aq4) obj;
                if (aq4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = aq4Var.i.iterator();
                    while (it.hasNext()) {
                        aq4 aq4Var2 = ((xp4) it.next()).a;
                        if (!z) {
                            ((yf3) aq4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
