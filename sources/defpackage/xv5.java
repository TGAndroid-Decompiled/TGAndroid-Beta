package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class xv5 implements ur7 {
    public final rp7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public xv5(rp7 rp7Var) {
        this.a = rp7Var;
    }

    @Override
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            rp7 rp7Var = this.a;
            if (hasNext) {
                rp7Var.g((mn7) it.next());
            } else {
                rp7Var.close();
                return;
            }
        }
    }

    @Override
    public final void g(mn7 mn7Var) {
        if (rwh.a(mn7Var)) {
            this.b.add(mn7Var);
        }
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, q21 q21Var) {
        this.a.h(i, byteBuffer, q21Var);
    }

    @Override
    public final int k(et4 et4Var) {
        rp7 rp7Var = this.a;
        int k = rp7Var.k(et4Var);
        if (xn7.m(et4Var.t)) {
            rp7Var.g(new sp7(et4Var.G));
        }
        return k;
    }
}
