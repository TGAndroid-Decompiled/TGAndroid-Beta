package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
public final class xa6 implements j67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public p57 c;
    public ExpandedMenuView d;
    public i67 e;
    public wa6 f;

    public xa6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override
    public final boolean b(chb chbVar) {
        boolean hasVisibleItems = chbVar.hasVisibleItems();
        Context context = chbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        ?? obj = new Object();
        obj.a = chbVar;
        pe peVar = new pe(context);
        ae aeVar = (ae) peVar.c;
        xa6 xa6Var = new xa6((ContextThemeWrapper) aeVar.c);
        obj.c = xa6Var;
        xa6Var.e = obj;
        chbVar.b(xa6Var, context);
        xa6 xa6Var2 = obj.c;
        wa6 wa6Var = xa6Var2.f;
        if (wa6Var == null) {
            wa6Var = new wa6(xa6Var2);
            xa6Var2.f = wa6Var;
        }
        aeVar.l = wa6Var;
        aeVar.m = obj;
        View view = chbVar.o;
        if (view != null) {
            aeVar.h = view;
        } else {
            aeVar.e = chbVar.n;
            aeVar.f = chbVar.m;
        }
        aeVar.k = obj;
        cf s = peVar.s();
        obj.b = s;
        s.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.b.show();
        i67 i67Var = this.e;
        if (i67Var != null) {
            i67Var.l0(chbVar);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void d(p57 p57Var, boolean z) {
        i67 i67Var = this.e;
        if (i67Var != null) {
            i67Var.d(p57Var, z);
        }
    }

    @Override
    public final boolean g(t57 t57Var) {
        return false;
    }

    @Override
    public final void h(i67 i67Var) {
        throw null;
    }

    @Override
    public final boolean i(t57 t57Var) {
        return false;
    }

    @Override
    public final void j() {
        wa6 wa6Var = this.f;
        if (wa6Var != null) {
            wa6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void k(Context context, p57 p57Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = p57Var;
        wa6 wa6Var = this.f;
        if (wa6Var != null) {
            wa6Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
