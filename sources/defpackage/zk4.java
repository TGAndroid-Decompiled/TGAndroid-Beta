package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class zk4 implements me0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (bl4.k) {
            ArrayList arrayList = new ArrayList(bl4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bl4 bl4Var = (bl4) obj;
                if (bl4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = bl4Var.i.iterator();
                    while (it.hasNext()) {
                        bl4 bl4Var2 = ((yk4) it.next()).a;
                        if (!z) {
                            ((gd3) bl4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
