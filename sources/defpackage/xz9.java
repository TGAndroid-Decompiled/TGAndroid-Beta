package defpackage;

import java.util.ArrayList;
public final class xz9 extends zth {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final b0a j;

    public xz9(b0a b0aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = b0aVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = arrayList;
        this.g = i6;
        this.h = i7;
        this.i = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override
    public final boolean b(int i, int i2) {
        z77 z77Var;
        b0a b0aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != b0aVar.s) {
                if (i == this.c && i2 == b0aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        z77 z77Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            z77Var = (z77) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                z77Var = (z77) this.i.get(i - i4);
            } else {
                z77Var = null;
            }
        }
        int i5 = b0aVar.w;
        if (i2 >= i5 && i2 < b0aVar.x) {
            z77Var2 = (z77) b0aVar.e.get(i2 - i5);
        } else {
            int i6 = b0aVar.H;
            if (i2 >= i6 && i2 < b0aVar.I) {
                z77Var2 = (z77) b0aVar.f.get(i2 - i6);
            }
        }
        if (z77Var2 != null && z77Var != null && z77Var2.I0() != null && z77Var.I0() != null && z77Var2.I0().id == z77Var.I0().id) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.j.r;
    }

    @Override
    public final int d() {
        return this.a;
    }
}
