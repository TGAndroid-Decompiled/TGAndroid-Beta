package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class z42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final fc7 b;
    public final boolean c;
    public final ViewGroup d;
    public final ai9 e;

    public z42(ai9 ai9Var, ViewGroup viewGroup, fc7 fc7Var, boolean z, byte b) {
        this.a = b;
        this.e = ai9Var;
        this.d = viewGroup;
        this.b = fc7Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        ai9 ai9Var = this.e;
        ViewGroup viewGroup = this.d;
        fc7 fc7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                jqa jqaVar = (jqa) viewGroup;
                jqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                a52 a52Var = (a52) ai9Var;
                nk4 nk4Var = a52Var.I;
                b52 b52Var = a52Var.Y;
                if (b52Var.d.h2.L()) {
                    int i1 = fc7Var.i1();
                    nk4Var.a = fc7.E0(fc7Var.k);
                    nk4Var.b = i1;
                    jqaVar.b(b52Var.i0.containsKey(nk4Var), z);
                } else {
                    jqaVar.b(false, z);
                }
                return true;
            case 1:
                ii3 ii3Var = (ii3) viewGroup;
                ii3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var = ((ok4) ai9Var).c;
                if (vk4Var.p0.m()) {
                    nk4 nk4Var2 = vk4Var.T;
                    int i12 = fc7Var.i1();
                    nk4Var2.a = fc7.E0(fc7Var.k);
                    nk4Var2.b = i12;
                    ii3Var.b0(vk4Var.p0.b(vk4Var.T), z);
                } else {
                    ii3Var.b0(false, z);
                }
                return true;
            case 2:
                jqa jqaVar2 = (jqa) viewGroup;
                jqaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var2 = ((qk4) ai9Var).w;
                if (vk4Var2.p0.m()) {
                    nk4 nk4Var3 = vk4Var2.T;
                    int i13 = fc7Var.i1();
                    nk4Var3.a = fc7.E0(fc7Var.k);
                    nk4Var3.b = i13;
                    jqaVar2.b(vk4Var2.p0.b(vk4Var2.T), z);
                } else {
                    jqaVar2.b(false, z);
                }
                return true;
            case 3:
                fqa fqaVar = (fqa) viewGroup;
                fqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var3 = ((qk4) ai9Var).w;
                if (vk4Var3.p0.m()) {
                    nk4 nk4Var4 = vk4Var3.T;
                    int i14 = fc7Var.i1();
                    nk4Var4.a = fc7.E0(fc7Var.k);
                    nk4Var4.b = i14;
                    fqaVar.e(vk4Var3.p0.b(vk4Var3.T), z);
                } else {
                    fqaVar.e(false, z);
                }
                return true;
            default:
                mqa mqaVar = (mqa) viewGroup;
                mqaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vk4 vk4Var4 = ((sk4) ai9Var).w;
                if (vk4Var4.p0.m()) {
                    nk4 nk4Var5 = vk4Var4.T;
                    int i15 = fc7Var.i1();
                    nk4Var5.a = fc7.E0(fc7Var.k);
                    nk4Var5.b = i15;
                    mqaVar.f(vk4Var4.p0.b(vk4Var4.T), z);
                } else {
                    mqaVar.f(false, z);
                }
                return true;
        }
    }
}
