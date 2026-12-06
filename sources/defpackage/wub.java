package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class wub implements Runnable {
    public final byte a;
    public final Object b;

    public wub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        ss2 ss2Var = (ss2) this.b;
        synchronized (((AtomicMarkableReference) ss2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) ss2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) ss2Var.h).getReference();
                ((AtomicMarkableReference) ss2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((nk7) ss2Var.a).i((String) ss2Var.c, str);
        }
    }

    private final void b() {
        dl4 dl4Var = (dl4) this.b;
        Map map = null;
        ((AtomicReference) dl4Var.c).set(null);
        synchronized (dl4Var) {
            if (((AtomicMarkableReference) dl4Var.b).isMarked()) {
                map = ((g26) ((AtomicMarkableReference) dl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) dl4Var.b;
                atomicMarkableReference.set((g26) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ss2 ss2Var = (ss2) dl4Var.d;
            ((nk7) ss2Var.a).h((String) ss2Var.c, map, dl4Var.a);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wub.run():void");
    }
}
