package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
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
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                s9a s9aVar = e8aVar.Y;
                if (s9aVar != null && e8aVar.a0) {
                    e8aVar.a0 = false;
                    w21 w21Var = s9aVar.e;
                    Objects.requireNonNull(w21Var);
                    s9aVar.b.post(new f21(w21Var, (byte) 7));
                    return;
                } else if (!e8aVar.w && e8aVar.S != null && s9aVar == null) {
                    e8aVar.Y = new s9a(e8aVar.e, e8aVar.f, e8aVar.k(), new d8a(e8aVar));
                    t9a t9aVar = new t9a();
                    e8aVar.Z = t9aVar;
                    b8a b8aVar = e8aVar.T;
                    if (b8aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = t9aVar.a;
                        if (!copyOnWriteArrayList.contains(b8aVar)) {
                            copyOnWriteArrayList.add(b8aVar);
                        }
                    }
                    e8aVar.Y.l(e8aVar.Z, null);
                    s9a s9aVar2 = e8aVar.Y;
                    float f = e8aVar.K;
                    s9aVar2.getClass();
                    s9aVar2.b.post(new iv(s9aVar2, f, (byte) 6));
                    e8aVar.Y.k(a.o());
                    s9a s9aVar3 = e8aVar.Y;
                    s9aVar3.getClass();
                    s9aVar3.b.post(new i8a(s9aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                e8aVar.C(true);
                return;
            default:
                e8aVar.C(true);
                return;
        }
    }
}
