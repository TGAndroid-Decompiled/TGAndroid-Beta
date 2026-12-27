package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class z8f extends i9 implements ff7 {
    public final Context c;
    public final hf7 d;
    public sa7 e;
    public WeakReference f;
    public final a9f h;

    public z8f(a9f a9fVar, Context context, sa7 sa7Var) {
        this.h = a9fVar;
        this.c = context;
        this.e = sa7Var;
        hf7 hf7Var = new hf7(context);
        hf7Var.l = true;
        this.d = hf7Var;
        hf7Var.e = this;
    }

    @Override
    public final void b() {
        a9f a9fVar = this.h;
        if (a9fVar.i != this) {
            return;
        }
        if (a9fVar.p) {
            a9fVar.j = this;
            a9fVar.k = this.e;
        } else {
            this.e.t(this);
        }
        this.e = null;
        a9fVar.a(false);
        ActionBarContextView actionBarContextView = a9fVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        a9fVar.c.setHideOnContentScrollEnabled(a9fVar.t);
        a9fVar.i = null;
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
    public final hf7 d() {
        return this.d;
    }

    @Override
    public final vzb e() {
        return new vzb(this.c);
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
        hf7 hf7Var = this.d;
        hf7Var.w();
        try {
            this.e.A(this, hf7Var);
        } finally {
            hf7Var.v();
        }
    }

    @Override
    public final boolean i() {
        return this.h.f.M;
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

    @Override
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        sa7 sa7Var = this.e;
        if (sa7Var != null) {
            return ((t5f) sa7Var.b).D(this, menuItem);
        }
        return false;
    }

    @Override
    public final void u0(hf7 hf7Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }
}
