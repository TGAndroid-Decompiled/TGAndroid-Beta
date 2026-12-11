package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class w19 extends xz5 {
    public final aoa e;
    public final z19 f;

    public w19(z19 z19Var, aoa aoaVar) {
        this.f = z19Var;
        this.e = aoaVar;
    }

    public static TL_stars.SavedStarGift v(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof u25) {
            return ((u25) view).getSavedGift();
        }
        return null;
    }

    @Override
    public final void a(RecyclerView recyclerView, zf9 zf9Var) {
        super.a(recyclerView, zf9Var);
        zf9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, zf9 zf9Var) {
        if (u(v(zf9Var))) {
            return xz5.m(15, 0);
        }
        return xz5.m(0, 0);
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
    public final boolean o(RecyclerView recyclerView, zf9 zf9Var, zf9 zf9Var2) {
        f29 f29Var;
        z19 z19Var = this.f;
        ya yaVar = z19Var.f;
        if (z19Var.e != null && z19Var.h && u(v(zf9Var)) && u(v(zf9Var2))) {
            int b = zf9Var.b();
            int b2 = zf9Var2.b();
            int indexOf = z19Var.e.l.indexOf(v(zf9Var));
            int indexOf2 = z19Var.e.l.indexOf(v(zf9Var2));
            if (indexOf >= 0 && indexOf2 >= 0) {
                boolean z = z19Var.d;
                f5b f5bVar = z19Var.e;
                aoa aoaVar = this.e;
                if (z) {
                    f5bVar.o(indexOf, indexOf2);
                    aoaVar.e.o(z19Var.e.d);
                } else {
                    if (f5bVar.q == null) {
                        f5bVar.q = f5bVar.i();
                    }
                    f5bVar.o(indexOf, indexOf2);
                }
                yaVar.h3.j(b, b2);
                yaVar.h3.T();
                if (z19Var.d) {
                    HashMap hashMap = d29.a0;
                    aoaVar.f(true);
                }
                e eVar = aoaVar.a;
                if ((eVar instanceof ProfileActivity) && (f29Var = ((ProfileActivity) eVar).w0) != null) {
                    f29Var.c();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void q(zf9 zf9Var, int i) {
        if (i != 0) {
            ya yaVar = this.f.f;
            if (yaVar != null) {
                yaVar.N0(false);
            }
            if (zf9Var != null) {
                zf9Var.a.setPressed(true);
            }
        }
    }

    public final boolean u(TL_stars.SavedStarGift savedStarGift) {
        z19 z19Var = this.f;
        if (z19Var.h) {
            if (z19Var.e == this.e.d) {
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
    public final void r(zf9 zf9Var) {
    }
}
