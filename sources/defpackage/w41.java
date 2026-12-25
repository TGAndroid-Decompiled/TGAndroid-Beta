package defpackage;

import java.util.LinkedList;
public final class w41 implements jz3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w41(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pu0 pu0Var = (pu0) obj;
                ((y41) obj2).setInOutOffset(0.0f);
                if (!z) {
                    pu0Var.run();
                    return;
                }
                return;
            case 1:
                y42 y42Var = (y42) obj2;
                tt0 tt0Var = (tt0) obj;
                if (y42Var.C2 == h8bVar) {
                    y42Var.K1.E(1.0f);
                    y42Var.L1.E(1.0f);
                    y42Var.K1.u();
                    y42Var.L1.u();
                    y42Var.d.invalidate();
                    tt0Var.run();
                    return;
                }
                return;
            case 2:
                r52 r52Var = (r52) obj2;
                Runnable runnable = (Runnable) obj;
                if (h8bVar == r52Var.K) {
                    r52Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = r52Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = r52Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = r52Var.s;
                        r52Var.s = true;
                        r52Var.setOffsetY(f3);
                        r52Var.h = -1.0f;
                        r52Var.s = z2;
                    }
                    r52Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((w65) obj2).b(0.0f);
                ((yo4) obj).run();
                return;
            case 4:
                af8 af8Var = (af8) obj2;
                pu7 pu7Var = (pu7) obj;
                LinkedList linkedList = af8Var.b0;
                af8Var.a0 = null;
                pu7Var.A = null;
                pu7Var.A();
                if (!z) {
                    pu7Var.f = 1.0f;
                    pu7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        af8Var.c0.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                opa opaVar = (opa) obj2;
                h8b h8bVar2 = (h8b) obj;
                if (!z) {
                    opaVar.A.remove(h8bVar2);
                    h8bVar.d();
                    return;
                }
                return;
            default:
                k02 k02Var = (k02) obj2;
                h8b h8bVar3 = (h8b) obj;
                if (!z) {
                    k02Var.A.remove(h8bVar3);
                    h8bVar.d();
                    return;
                }
                k02Var.getClass();
                return;
        }
    }
}
