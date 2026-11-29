package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class w4d extends f9 implements b47 {
    public final Context c;
    public final d47 d;
    public nz6 e;
    public WeakReference f;
    public final x4d h;

    public w4d(x4d x4dVar, Context context, nz6 nz6Var) {
        this.h = x4dVar;
        this.c = context;
        this.e = nz6Var;
        d47 d47Var = new d47(context);
        d47Var.l = true;
        this.d = d47Var;
        d47Var.e = this;
    }

    @Override
    public final boolean B(d47 d47Var, MenuItem menuItem) {
        nz6 nz6Var = this.e;
        if (nz6Var != null) {
            return ((nba) nz6Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override
    public final void Q1(d47 d47Var) {
        if (this.e != null) {
            h();
            b9 b9Var = this.h.f.d;
            if (b9Var != null) {
                b9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        x4d x4dVar = this.h;
        if (x4dVar.i != this) {
            return;
        }
        if (x4dVar.p) {
            x4dVar.j = this;
            x4dVar.k = this.e;
        } else {
            this.e.s(this);
        }
        this.e = null;
        x4dVar.a(false);
        ActionBarContextView actionBarContextView = x4dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        x4dVar.c.setHideOnContentScrollEnabled(x4dVar.t);
        x4dVar.i = null;
    }

    @Override
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override
    public final d47 d() {
        return this.d;
    }

    @Override
    public final tib e() {
        return new tib(this.c);
    }

    @Override
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        d47 d47Var = this.d;
        d47Var.w();
        try {
            this.e.B(this, d47Var);
        } finally {
            d47Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.J;
    }

    @Override
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
