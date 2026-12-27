package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class z7a implements Runnable {
    public final byte a;
    public final e8a b;

    public z7a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override
    public final void run() {
        d8a d8aVar;
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.T = null;
                e8aVar.J();
                return;
            default:
                boolean z = e8aVar.w;
                if (!z) {
                    l9a l9aVar = e8aVar.R;
                    if (l9aVar != null) {
                        if (e8aVar.S) {
                            e8aVar.S = false;
                            q21 q21Var = l9aVar.e;
                            Objects.requireNonNull(q21Var);
                            l9aVar.b.post(new z11(q21Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    e8aVar.S = false;
                    if (!z && l9aVar == null) {
                        if (!e8aVar.J) {
                            e8aVar.J = true;
                            an.h3(new wm6(e8aVar, (byte) 3));
                        }
                        l9a l9aVar2 = new l9a(e8aVar.e, e8aVar.f, e8aVar.k(), new c8a(e8aVar));
                        e8aVar.R = l9aVar2;
                        k9a k9aVar = e8aVar.X;
                        if (k9aVar != null) {
                            d8aVar = new d8a(e8aVar, k9aVar);
                        } else {
                            d8aVar = null;
                        }
                        e8aVar.Y = d8aVar;
                        l9aVar2.l(d8aVar, null);
                        l9a l9aVar3 = e8aVar.R;
                        float f = e8aVar.K;
                        l9aVar3.getClass();
                        l9aVar3.b.post(new gv(l9aVar3, f, (byte) 6));
                        e8aVar.R.k(a.o());
                        l9a l9aVar4 = e8aVar.R;
                        l9aVar4.getClass();
                        l9aVar4.b.post(new b8a(l9aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
