package defpackage;

import android.os.Bundle;
public final class yd9 extends dz6 implements ud9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public td9 f;
    public int g;
    public final zd9 h;

    public yd9(zd9 zd9Var, String str, String str2) {
        this.h = zd9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(td9 td9Var) {
        this.f = td9Var;
        int i = td9Var.e;
        td9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = td9Var.d;
        td9Var.d = i2 + 1;
        td9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            td9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                td9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                td9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        td9 td9Var = this.f;
        if (td9Var != null) {
            int i = this.g;
            int i2 = td9Var.d;
            td9Var.d = i2 + 1;
            td9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        zd9 zd9Var = this.h;
        zd9Var.w.remove(this);
        c();
        zd9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        td9 td9Var = this.f;
        if (td9Var != null) {
            td9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        td9 td9Var = this.f;
        if (td9Var != null) {
            td9Var.c(this.g, i);
            return;
        }
        this.d = i;
        this.e = 0;
    }

    @Override
    public final void g() {
        h(0);
    }

    @Override
    public final void h(int i) {
        this.c = false;
        td9 td9Var = this.f;
        if (td9Var != null) {
            int i2 = this.g;
            Bundle j = rw6.j(i, "unselectReason");
            int i3 = td9Var.d;
            td9Var.d = i3 + 1;
            td9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        td9 td9Var = this.f;
        if (td9Var != null) {
            td9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
