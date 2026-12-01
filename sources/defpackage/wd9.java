package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class wd9 extends dz6 implements td9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public sd9 l;
    public final yd9 n;
    public int j = -1;
    public int m = -1;

    public wd9(yd9 yd9Var, String str) {
        this.n = yd9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(sd9 sd9Var) {
        vd9 vd9Var = new vd9(this);
        this.l = sd9Var;
        int i = sd9Var.e;
        sd9Var.e = i + 1;
        int i2 = sd9Var.d;
        sd9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        sd9Var.b(11, i2, i, null, bundle);
        sd9Var.n.put(i2, vd9Var);
        this.m = i;
        if (this.i) {
            sd9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                sd9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                sd9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            int i = this.m;
            int i2 = sd9Var.d;
            sd9Var.d = i2 + 1;
            sd9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        yd9 yd9Var = this.n;
        yd9Var.w.remove(this);
        c();
        yd9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            sd9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            sd9Var.c(this.m, i);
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
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            int i2 = this.m;
            Bundle j = sw6.j(i, "unselectReason");
            int i3 = sd9Var.d;
            sd9Var.d = i3 + 1;
            sd9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            sd9Var.d(this.m, i);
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
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            int i = this.m;
            sd9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = sd9Var.d;
            sd9Var.d = i2 + 1;
            sd9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            int i = this.m;
            sd9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = sd9Var.d;
            sd9Var.d = i2 + 1;
            sd9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        sd9 sd9Var = this.l;
        if (sd9Var != null) {
            int i = this.m;
            sd9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = sd9Var.d;
            sd9Var.d = i2 + 1;
            sd9Var.b(14, i2, i, null, bundle);
        }
    }
}
