package defpackage;

import android.os.Bundle;
public final class xd9 extends ez6 implements td9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public sd9 f;
    public int g;
    public final yd9 h;

    public xd9(yd9 yd9Var, String str, String str2) {
        this.h = yd9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(sd9 sd9Var) {
        this.f = sd9Var;
        int i = sd9Var.e;
        sd9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = sd9Var.d;
        sd9Var.d = i2 + 1;
        sd9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            sd9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                sd9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                sd9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        sd9 sd9Var = this.f;
        if (sd9Var != null) {
            int i = this.g;
            int i2 = sd9Var.d;
            sd9Var.d = i2 + 1;
            sd9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        yd9 yd9Var = this.h;
        yd9Var.w.remove(this);
        c();
        yd9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        sd9 sd9Var = this.f;
        if (sd9Var != null) {
            sd9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        sd9 sd9Var = this.f;
        if (sd9Var != null) {
            sd9Var.c(this.g, i);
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
        sd9 sd9Var = this.f;
        if (sd9Var != null) {
            int i2 = this.g;
            Bundle j = sw6.j(i, "unselectReason");
            int i3 = sd9Var.d;
            sd9Var.d = i3 + 1;
            sd9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        sd9 sd9Var = this.f;
        if (sd9Var != null) {
            sd9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
