package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class zh9 extends a27 implements wh9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public vh9 l;
    public final bi9 n;
    public int j = -1;
    public int m = -1;

    public zh9(bi9 bi9Var, String str) {
        this.n = bi9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(vh9 vh9Var) {
        yh9 yh9Var = new yh9(this);
        this.l = vh9Var;
        int i = vh9Var.e;
        vh9Var.e = i + 1;
        int i2 = vh9Var.d;
        vh9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        vh9Var.b(11, i2, i, null, bundle);
        vh9Var.n.put(i2, yh9Var);
        this.m = i;
        if (this.i) {
            vh9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                vh9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                vh9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            int i = this.m;
            int i2 = vh9Var.d;
            vh9Var.d = i2 + 1;
            vh9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        bi9 bi9Var = this.n;
        bi9Var.w.remove(this);
        c();
        bi9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            vh9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            vh9Var.c(this.m, i);
            return;
        }
        this.j = i;
        this.k = 0;
    }

    @Override
    public final void g() {
        h(0);
    }

    @Override
    public final void h(int i) {
        this.i = false;
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            int i2 = this.m;
            Bundle j = a37.j(i, "unselectReason");
            int i3 = vh9Var.d;
            vh9Var.d = i3 + 1;
            vh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            vh9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override
    public final String j() {
        return this.g;
    }

    @Override
    public final String k() {
        return this.h;
    }

    @Override
    public final void m(String str) {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            int i = this.m;
            vh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = vh9Var.d;
            vh9Var.d = i2 + 1;
            vh9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            int i = this.m;
            vh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = vh9Var.d;
            vh9Var.d = i2 + 1;
            vh9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        vh9 vh9Var = this.l;
        if (vh9Var != null) {
            int i = this.m;
            vh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = vh9Var.d;
            vh9Var.d = i2 + 1;
            vh9Var.b(14, i2, i, null, bundle);
        }
    }
}
