package defpackage;

import java.util.ArrayList;
public final class y2a extends mre {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final c3a j;

    public y2a(c3a c3aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = c3aVar;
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
        k97 k97Var;
        c3a c3aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != c3aVar.s) {
                if (i == this.c && i2 == c3aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        k97 k97Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            k97Var = (k97) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                k97Var = (k97) this.i.get(i - i4);
            } else {
                k97Var = null;
            }
        }
        int i5 = c3aVar.w;
        if (i2 >= i5 && i2 < c3aVar.x) {
            k97Var2 = (k97) c3aVar.e.get(i2 - i5);
        } else {
            int i6 = c3aVar.E;
            if (i2 >= i6 && i2 < c3aVar.F) {
                k97Var2 = (k97) c3aVar.f.get(i2 - i6);
            }
        }
        if (k97Var2 != null && k97Var != null && k97Var2.F0() != null && k97Var.F0() != null && k97Var2.F0().id == k97Var.F0().id) {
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
