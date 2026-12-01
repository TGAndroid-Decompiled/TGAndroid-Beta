package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class y82 implements Runnable {
    public final byte a;
    public final g92 b;

    public y82(g92 g92Var, byte b) {
        this.a = b;
        this.b = g92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g92 g92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = g92Var.n;
                ara araVar = (ara) atomicReference.get();
                if (araVar != null) {
                    g92Var.removeView(araVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = g92Var.w;
                ara araVar2 = (ara) atomicReference2.get();
                if (araVar2 != null) {
                    g92Var.removeView(araVar2);
                    atomicReference2.set(null);
                    if (!g92Var.b) {
                        g92Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                g92Var.k0 = false;
                g92Var.i0.c(false);
                if (g92Var.a()) {
                    g92Var.f();
                    return;
                }
                return;
        }
    }
}
