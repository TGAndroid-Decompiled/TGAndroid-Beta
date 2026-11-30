package defpackage;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
public final class x32 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final a77 b;
    public final boolean c;
    public final ViewGroup d;
    public final qa9 e;

    public x32(qa9 qa9Var, ViewGroup viewGroup, a77 a77Var, boolean z, byte b) {
        this.a = b;
        this.e = qa9Var;
        this.d = viewGroup;
        this.b = a77Var;
        this.c = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        qa9 qa9Var = this.e;
        ViewGroup viewGroup = this.d;
        a77 a77Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                sia siaVar = (sia) viewGroup;
                siaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y32 y32Var = (y32) qa9Var;
                th4 th4Var = y32Var.I;
                z32 z32Var = y32Var.Y;
                if (z32Var.b.U2.y()) {
                    int e1 = a77Var.e1();
                    th4Var.a = a77.B0(a77Var.k);
                    th4Var.b = e1;
                    siaVar.b(z32Var.U.containsKey(th4Var), z);
                } else {
                    siaVar.b(false, z);
                }
                return true;
            case 1:
                ag3 ag3Var = (ag3) viewGroup;
                ag3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ci4 ci4Var = ((uh4) qa9Var).c;
                if (ci4Var.p0.u()) {
                    th4 th4Var2 = ci4Var.T;
                    int e12 = a77Var.e1();
                    th4Var2.a = a77.B0(a77Var.k);
                    th4Var2.b = e12;
                    ag3Var.e0(ci4Var.p0.d(ci4Var.T), z);
                } else {
                    ag3Var.e0(false, z);
                }
                return true;
            case 2:
                sia siaVar2 = (sia) viewGroup;
                siaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                ci4 ci4Var2 = ((wh4) qa9Var).w;
                if (ci4Var2.p0.u()) {
                    th4 th4Var3 = ci4Var2.T;
                    int e13 = a77Var.e1();
                    th4Var3.a = a77.B0(a77Var.k);
                    th4Var3.b = e13;
                    siaVar2.b(ci4Var2.p0.d(ci4Var2.T), z);
                } else {
                    siaVar2.b(false, z);
                }
                return true;
            case 3:
                oia oiaVar = (oia) viewGroup;
                oiaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ci4 ci4Var3 = ((wh4) qa9Var).w;
                if (ci4Var3.p0.u()) {
                    th4 th4Var4 = ci4Var3.T;
                    int e14 = a77Var.e1();
                    th4Var4.a = a77.B0(a77Var.k);
                    th4Var4.b = e14;
                    oiaVar.e(ci4Var3.p0.d(ci4Var3.T), z);
                } else {
                    oiaVar.e(false, z);
                }
                return true;
            default:
                via viaVar = (via) viewGroup;
                viaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ci4 ci4Var4 = ((yh4) qa9Var).w;
                if (ci4Var4.p0.u()) {
                    th4 th4Var5 = ci4Var4.T;
                    int e15 = a77Var.e1();
                    th4Var5.a = a77.B0(a77Var.k);
                    th4Var5.b = e15;
                    viaVar.f(ci4Var4.p0.d(ci4Var4.T), z);
                } else {
                    viaVar.f(false, z);
                }
                return true;
        }
    }
}
