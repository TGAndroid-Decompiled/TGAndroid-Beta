package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class xg9 extends g17 implements ug9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public tg9 l;
    public final zg9 n;
    public int j = -1;
    public int m = -1;

    public xg9(zg9 zg9Var, String str) {
        this.n = zg9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(tg9 tg9Var) {
        wg9 wg9Var = new wg9(this);
        this.l = tg9Var;
        int i = tg9Var.e;
        tg9Var.e = i + 1;
        int i2 = tg9Var.d;
        tg9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        tg9Var.b(11, i2, i, null, bundle);
        tg9Var.n.put(i2, wg9Var);
        this.m = i;
        if (this.i) {
            tg9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                tg9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                tg9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            int i = this.m;
            int i2 = tg9Var.d;
            tg9Var.d = i2 + 1;
            tg9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        zg9 zg9Var = this.n;
        zg9Var.w.remove(this);
        c();
        zg9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            tg9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            tg9Var.c(this.m, i);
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
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            int i2 = this.m;
            Bundle j = xz6.j(i, "unselectReason");
            int i3 = tg9Var.d;
            tg9Var.d = i3 + 1;
            tg9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            tg9Var.d(this.m, i);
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
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            int i = this.m;
            tg9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = tg9Var.d;
            tg9Var.d = i2 + 1;
            tg9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            int i = this.m;
            tg9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = tg9Var.d;
            tg9Var.d = i2 + 1;
            tg9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        tg9 tg9Var = this.l;
        if (tg9Var != null) {
            int i = this.m;
            tg9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = tg9Var.d;
            tg9Var.d = i2 + 1;
            tg9Var.b(14, i2, i, null, bundle);
        }
    }
}
