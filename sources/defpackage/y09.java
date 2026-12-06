package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class y09 extends vy5 {
    public final mna e;
    public final b19 f;

    public y09(b19 b19Var, mna mnaVar) {
        this.f = b19Var;
        this.e = mnaVar;
    }

    public static TL_stars.SavedStarGift v(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof q15) {
            return ((q15) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        super.a(recyclerView, ef9Var);
        ef9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        if (u(v(ef9Var))) {
            return vy5.m(15, 0);
        }
        return vy5.m(0, 0);
    }

    @Override
    public final boolean k() {
        return this.f.h;
    }

    @Override
    public final boolean l() {
        return this.f.h;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        h19 h19Var;
        b19 b19Var = this.f;
        ya yaVar = b19Var.f;
        if (b19Var.e != null && b19Var.h && u(v(ef9Var)) && u(v(ef9Var2))) {
            int b = ef9Var.b();
            int b2 = ef9Var2.b();
            int indexOf = b19Var.e.l.indexOf(v(ef9Var));
            int indexOf2 = b19Var.e.l.indexOf(v(ef9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = b19Var.d;
                o4b o4bVar = b19Var.e;
                mna mnaVar = this.e;
                if (z) {
                    o4bVar.o(indexOf, indexOf2);
                    mnaVar.e.o(b19Var.e.d);
                } else {
                    if (o4bVar.q == null) {
                        o4bVar.q = o4bVar.i();
                    }
                    o4bVar.o(indexOf, indexOf2);
                }
                yaVar.h3.j(b, b2);
                yaVar.h3.T();
                if (b19Var.d) {
                    HashMap hashMap = f19.a0;
                    mnaVar.f(true);
                }
                e eVar = mnaVar.a;
                if ((eVar instanceof ProfileActivity) && (h19Var = ((ProfileActivity) eVar).w0) != null) {
                    h19Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        if (i != 0) {
            ya yaVar = this.f.f;
            if (yaVar != null) {
                yaVar.N0(false);
            }
            if (ef9Var != null) {
                ef9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        b19 b19Var = this.f;
        if (b19Var.h) {
            if (b19Var.e == this.e.d) {
                if (savedStarGift == null || !savedStarGift.pinned_to_top) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void r(ef9 ef9Var) {
    }
}
