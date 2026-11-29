package defpackage;

import android.animation.AnimatorSet;
import java.util.LinkedList;
public final class x21 implements yt3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vs0 vs0Var = (vs0) obj;
                ((z21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    vs0Var.run();
                    return;
                }
                return;
            case 1:
                oo1 oo1Var = (oo1) obj;
                AnimatorSet animatorSet = ((o22) obj2).A0;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    oo1Var.run();
                    return;
                }
                return;
            case 2:
                o22 o22Var = (o22) ((w12) obj2).d;
                o22Var.w2.setTranslationY(0.0f);
                o22Var.w2.m(o22Var.i4);
                o22Var.X0.g();
                o22Var.b.invalidate();
                ((vr0) obj).run();
                o22Var.L1(0);
                return;
            case 3:
                j32 j32Var = (j32) obj2;
                Runnable runnable = (Runnable) obj;
                if (qsaVar == j32Var.H) {
                    j32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = j32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = j32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = j32Var.s;
                        j32Var.s = true;
                        j32Var.setOffsetY(f3);
                        j32Var.h = -1.0f;
                        j32Var.s = z2;
                    }
                    j32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 4:
                ((rx4) obj2).b(0.0f);
                ((qi4) obj).run();
                return;
            case 5:
                o18 o18Var = (o18) obj2;
                lj7 lj7Var = (lj7) obj;
                LinkedList linkedList = o18Var.V;
                o18Var.U = null;
                lj7Var.C = null;
                lj7Var.x();
                if (!z) {
                    lj7Var.h = 1.0f;
                    lj7Var.x();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        o18Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                uaa uaaVar = (uaa) obj2;
                qsa qsaVar2 = (qsa) obj;
                if (!z) {
                    uaaVar.z.remove(qsaVar2);
                    qsaVar.d();
                    return;
                }
                return;
            default:
                jy1 jy1Var = (jy1) obj2;
                qsa qsaVar3 = (qsa) obj;
                if (!z) {
                    jy1Var.z.remove(qsaVar3);
                    qsaVar.d();
                    return;
                }
                jy1Var.getClass();
                return;
        }
    }
}
