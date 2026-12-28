package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
public final class vv5 implements pq7 {
    public final mo7 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public vv5(mo7 mo7Var) {
        this.a = mo7Var;
    }

    @Override
    public final void close() {
        Iterator it = this.b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            mo7 mo7Var = this.a;
            if (hasNext) {
                mo7Var.g((hm7) it.next());
            } else {
                mo7Var.close();
                return;
            }
        }
    }

    @Override
    public final void g(hm7 hm7Var) {
        if (ysh.a(hm7Var)) {
            this.b.add(hm7Var);
        }
    }

    @Override
    public final void h(int i, ByteBuffer byteBuffer, p21 p21Var) {
        this.a.h(i, byteBuffer, p21Var);
    }

    @Override
    public final int k(dt4 dt4Var) {
        mo7 mo7Var = this.a;
        int k = mo7Var.k(dt4Var);
        if (sm7.m(dt4Var.t)) {
            mo7Var.g(new no7(dt4Var.G));
        }
        return k;
    }
}
