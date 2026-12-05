package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
public class xua extends h96 {
    public final j63 r;
    public int s;
    public float t;

    public xua(Context context) {
        super(context);
        this.r = j63.f;
        this.t = 1.0f;
    }

    @Override
    public final void g(View view, pe9 pe9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            pe9Var.b(-j, -k, m, this.r);
        }
        pl.f3(new wua(this, (byte) 0), Math.max(0, m));
    }

    @Override
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), 150) * this.t);
    }

    @Override
    public final void q(pe9 pe9Var) {
        PointF a = a(this.a);
        if (a != null && (a.x != 0.0f || a.y != 0.0f)) {
            qe9.b(a);
            this.k = a;
            this.o = (int) (a.x * 10000.0f);
            this.p = (int) (a.y * 10000.0f);
            pe9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
            return;
        }
        pe9Var.d = this.a;
        h();
    }
}
