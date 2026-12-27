package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
public final class wq4 implements gg0 {
    public static final AtomicReference a = new AtomicReference();

    @Override
    public final void a(boolean z) {
        synchronized (yq4.k) {
            ArrayList arrayList = new ArrayList(yq4.l.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yq4 yq4Var = (yq4) obj;
                if (yq4Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = yq4Var.i.iterator();
                    while (it.hasNext()) {
                        yq4 yq4Var2 = ((vq4) it.next()).a;
                        if (!z) {
                            ((ug3) yq4Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
