package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class z0a implements Runnable {
    public final byte a;
    public final e1a b;

    public z0a(e1a e1aVar, byte b) {
        this.a = b;
        this.b = e1aVar;
    }

    @Override
    public final void run() {
        d1a d1aVar;
        byte b = this.a;
        e1a e1aVar = this.b;
        switch (b) {
            case 0:
                e1aVar.Q = null;
                e1aVar.J();
                return;
            default:
                boolean z = e1aVar.w;
                if (!z) {
                    k2a k2aVar = e1aVar.O;
                    if (k2aVar != null) {
                        if (e1aVar.P) {
                            e1aVar.P = false;
                            d11 d11Var = k2aVar.e;
                            Objects.requireNonNull(d11Var);
                            k2aVar.b.post(new m01(d11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    e1aVar.P = false;
                    if (!z && k2aVar == null) {
                        if (!e1aVar.G) {
                            e1aVar.G = true;
                            bm.g3(new ch6(e1aVar, (byte) 3));
                        }
                        k2a k2aVar2 = new k2a(e1aVar.e, e1aVar.f, e1aVar.k(), new c1a(e1aVar));
                        e1aVar.O = k2aVar2;
                        j2a j2aVar = e1aVar.U;
                        if (j2aVar != null) {
                            d1aVar = new d1a(e1aVar, j2aVar);
                        } else {
                            d1aVar = null;
                        }
                        e1aVar.V = d1aVar;
                        k2aVar2.l(d1aVar, null);
                        k2a k2aVar3 = e1aVar.O;
                        float f = e1aVar.H;
                        k2aVar3.getClass();
                        k2aVar3.b.post(new gu(k2aVar3, f, (byte) 5));
                        e1aVar.O.k(a.o());
                        k2a k2aVar4 = e1aVar.O;
                        k2aVar4.getClass();
                        k2aVar4.b.post(new b1a(k2aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
