package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
public final class wta extends i9 implements n57 {
    public Context c;
    public ActionBarContextView d;
    public e17 e;
    public WeakReference f;
    public boolean h;
    public p57 n;

    @Override
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.n(this);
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
    public final p57 d() {
        return this.n;
    }

    @Override
    public final uib e() {
        return new uib(this.d.getContext());
    }

    @Override
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        return ((sca) this.e.b).x(this, menuItem);
    }

    @Override
    public final CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override
    public final CharSequence h() {
        return this.d.getTitle();
    }

    @Override
    public final void i() {
        this.e.r(this, this.n);
    }

    @Override
    public final boolean j() {
        return this.d.M;
    }

    @Override
    public final void m(View view) {
        WeakReference weakReference;
        this.d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f = weakReference;
    }

    @Override
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override
    public final void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override
    public final void p(p57 p57Var) {
        i();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override
    public final void q(int i) {
        r(this.c.getString(i));
    }

    @Override
    public final void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override
    public final void s(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
