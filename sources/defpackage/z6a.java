package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class z6a implements Runnable {
    public final byte a;
    public final e7a b;

    public z6a(e7a e7aVar, byte b) {
        this.a = b;
        this.b = e7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e7a e7aVar = this.b;
        switch (b) {
            case 0:
                s8a s8aVar = e7aVar.Y;
                if (s8aVar != null && e7aVar.a0) {
                    e7aVar.a0 = false;
                    u21 u21Var = s8aVar.e;
                    Objects.requireNonNull(u21Var);
                    s8aVar.b.post(new d21(u21Var, (byte) 7));
                    return;
                } else if (!e7aVar.w && e7aVar.S != null && s8aVar == null) {
                    e7aVar.Y = new s8a(e7aVar.e, e7aVar.f, e7aVar.k(), new d7a(e7aVar));
                    t8a t8aVar = new t8a();
                    e7aVar.Z = t8aVar;
                    b7a b7aVar = e7aVar.T;
                    if (b7aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = t8aVar.a;
                        if (!copyOnWriteArrayList.contains(b7aVar)) {
                            copyOnWriteArrayList.add(b7aVar);
                        }
                    }
                    e7aVar.Y.l(e7aVar.Z, null);
                    s8a s8aVar2 = e7aVar.Y;
                    float f = e7aVar.K;
                    s8aVar2.getClass();
                    s8aVar2.b.post(new iv(s8aVar2, f, (byte) 6));
                    e7aVar.Y.k(a.o());
                    s8a s8aVar3 = e7aVar.Y;
                    s8aVar3.getClass();
                    s8aVar3.b.post(new i7a(s8aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                e7aVar.C(true);
                return;
            default:
                e7aVar.C(true);
                return;
        }
    }
}
