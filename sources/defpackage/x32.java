package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class x32 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final y57 b;
    public final boolean c;
    public final ViewGroup d;
    public final k99 e;

    public x32(k99 k99Var, ViewGroup viewGroup, y57 y57Var, boolean z, byte b) {
        this.a = b;
        this.e = k99Var;
        this.d = viewGroup;
        this.b = y57Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        k99 k99Var = this.e;
        ViewGroup viewGroup = this.d;
        y57 y57Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                mha mhaVar = (mha) viewGroup;
                mhaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y32 y32Var = (y32) k99Var;
                nh4 nh4Var = y32Var.I;
                z32 z32Var = y32Var.Y;
                if (z32Var.b.U2.z()) {
                    int e1 = y57Var.e1();
                    nh4Var.a = y57.B0(y57Var.k);
                    nh4Var.b = e1;
                    mhaVar.b(z32Var.U.containsKey(nh4Var), z);
                } else {
                    mhaVar.b(false, z);
                }
                return true;
            case 1:
                xf3 xf3Var = (xf3) viewGroup;
                xf3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var = ((oh4) k99Var).c;
                if (vh4Var.p0.u()) {
                    nh4 nh4Var2 = vh4Var.T;
                    int e12 = y57Var.e1();
                    nh4Var2.a = y57.B0(y57Var.k);
                    nh4Var2.b = e12;
                    xf3Var.d0(vh4Var.p0.d(vh4Var.T), z);
                } else {
                    xf3Var.d0(false, z);
                }
                return true;
            case 2:
                mha mhaVar2 = (mha) viewGroup;
                mhaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var2 = ((qh4) k99Var).w;
                if (vh4Var2.p0.u()) {
                    nh4 nh4Var3 = vh4Var2.T;
                    int e13 = y57Var.e1();
                    nh4Var3.a = y57.B0(y57Var.k);
                    nh4Var3.b = e13;
                    mhaVar2.b(vh4Var2.p0.d(vh4Var2.T), z);
                } else {
                    mhaVar2.b(false, z);
                }
                return true;
            case 3:
                iha ihaVar = (iha) viewGroup;
                ihaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var3 = ((qh4) k99Var).w;
                if (vh4Var3.p0.u()) {
                    nh4 nh4Var4 = vh4Var3.T;
                    int e14 = y57Var.e1();
                    nh4Var4.a = y57.B0(y57Var.k);
                    nh4Var4.b = e14;
                    ihaVar.e(vh4Var3.p0.d(vh4Var3.T), z);
                } else {
                    ihaVar.e(false, z);
                }
                return true;
            default:
                pha phaVar = (pha) viewGroup;
                phaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vh4 vh4Var4 = ((sh4) k99Var).w;
                if (vh4Var4.p0.u()) {
                    nh4 nh4Var5 = vh4Var4.T;
                    int e15 = y57Var.e1();
                    nh4Var5.a = y57.B0(y57Var.k);
                    nh4Var5.b = e15;
                    phaVar.f(vh4Var4.p0.d(vh4Var4.T), z);
                } else {
                    phaVar.f(false, z);
                }
                return true;
        }
    }
}
