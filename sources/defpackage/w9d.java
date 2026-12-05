package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class w9d extends g9 implements m67 {
    public final Context c;
    public final o67 d;
    public aj2 e;
    public WeakReference f;
    public final x9d h;

    public w9d(x9d x9dVar, Context context, aj2 aj2Var) {
        this.h = x9dVar;
        this.c = context;
        this.e = aj2Var;
        o67 o67Var = new o67(context);
        o67Var.l = true;
        this.d = o67Var;
        o67Var.e = this;
    }

    @Override
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        aj2 aj2Var = this.e;
        if (aj2Var != null) {
            return ((ofa) aj2Var.b).B(this, menuItem);
        }
        return false;
    }

    @Override
    public final void R1(o67 o67Var) {
        if (this.e != null) {
            h();
            c9 c9Var = this.h.f.d;
            if (c9Var != null) {
                c9Var.l();
            }
        }
    }

    @Override
    public final void b() {
        x9d x9dVar = this.h;
        if (x9dVar.i != this) {
            return;
        }
        if (x9dVar.p) {
            x9dVar.j = this;
            x9dVar.k = this.e;
        } else {
            this.e.F(this);
        }
        this.e = null;
        x9dVar.a(false);
        ActionBarContextView actionBarContextView = x9dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        x9dVar.c.setHideOnContentScrollEnabled(x9dVar.t);
        x9dVar.i = null;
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
    public final o67 d() {
        return this.d;
    }

    @Override
    public final cnb e() {
        return new cnb(this.c);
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
        o67 o67Var = this.d;
        o67Var.w();
        try {
            this.e.K(this, o67Var);
        } finally {
            o67Var.v();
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
