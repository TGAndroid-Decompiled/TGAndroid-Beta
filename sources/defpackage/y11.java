package defpackage;

import android.animation.AnimatorSet;
import java.util.LinkedList;
public final class y11 implements dt3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public y11(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fv0 fv0Var = (fv0) obj;
                ((a21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    fv0Var.run();
                    return;
                }
                return;
            case 1:
                qn1 qn1Var = (qn1) obj;
                AnimatorSet animatorSet = ((s12) obj2).A0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    qn1Var.run();
                    return;
                }
                return;
            case 2:
                s12 s12Var = (s12) ((a12) obj2).d;
                s12Var.w2.setTranslationY(0.0f);
                s12Var.w2.m(s12Var.i4);
                s12Var.X0.g();
                s12Var.b.invalidate();
                ((vq0) obj).run();
                s12Var.L1(0);
                return;
            case 3:
                n22 n22Var = (n22) obj2;
                Runnable runnable = (Runnable) obj;
                if (ptaVar == n22Var.H) {
                    n22Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = n22Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = n22Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = n22Var.s;
                        n22Var.s = true;
                        n22Var.setOffsetY(f3);
                        n22Var.h = -1.0f;
                        n22Var.s = z2;
                    }
                    n22Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 4:
                ((rx4) obj2).b(0.0f);
                ((qm4) obj).run();
                return;
            case 5:
                k28 k28Var = (k28) obj2;
                sj7 sj7Var = (sj7) obj;
                LinkedList linkedList = k28Var.V;
                k28Var.U = null;
                sj7Var.C = null;
                sj7Var.x();
                if (!z) {
                    sj7Var.h = 1.0f;
                    sj7Var.x();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        k28Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                uba ubaVar = (uba) obj2;
                pta ptaVar2 = (pta) obj;
                if (!z) {
                    ubaVar.z.remove(ptaVar2);
                    ptaVar.d();
                    return;
                }
                return;
            default:
                lx1 lx1Var = (lx1) obj2;
                pta ptaVar3 = (pta) obj;
                if (!z) {
                    lx1Var.z.remove(ptaVar3);
                    ptaVar.d();
                    return;
                }
                lx1Var.getClass();
                return;
        }
    }
}
