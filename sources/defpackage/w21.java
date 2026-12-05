package defpackage;

import java.util.LinkedList;
public final class w21 implements tu3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(axa axaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ts0 ts0Var = (ts0) obj;
                ((y21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ts0Var.run();
                    return;
                }
                return;
            case 1:
                w22 w22Var = (w22) obj2;
                tr0 tr0Var = (tr0) obj;
                if (w22Var.z2 == axaVar) {
                    w22Var.H1.D(1.0f);
                    w22Var.I1.D(1.0f);
                    w22Var.H1.t();
                    w22Var.I1.t();
                    w22Var.d.invalidate();
                    tr0Var.run();
                    return;
                }
                return;
            case 2:
                q32 q32Var = (q32) obj2;
                Runnable runnable = (Runnable) obj;
                if (axaVar == q32Var.H) {
                    q32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = q32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = q32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = q32Var.s;
                        q32Var.s = true;
                        q32Var.setOffsetY(f3);
                        q32Var.h = -1.0f;
                        q32Var.s = z2;
                    }
                    q32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((rz4) obj2).b(0.0f);
                ((qk4) obj).run();
                return;
            case 4:
                n58 n58Var = (n58) obj2;
                yl7 yl7Var = (yl7) obj;
                LinkedList linkedList = n58Var.V;
                n58Var.U = null;
                yl7Var.A = null;
                yl7Var.z();
                if (!z) {
                    yl7Var.f = 1.0f;
                    yl7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        n58Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                uea ueaVar = (uea) obj2;
                axa axaVar2 = (axa) obj;
                if (!z) {
                    ueaVar.A.remove(axaVar2);
                    axaVar.d();
                    return;
                }
                return;
            default:
                ky1 ky1Var = (ky1) obj2;
                axa axaVar3 = (axa) obj;
                if (!z) {
                    ky1Var.A.remove(axaVar3);
                    axaVar.d();
                    return;
                }
                ky1Var.getClass();
                return;
        }
    }
}
