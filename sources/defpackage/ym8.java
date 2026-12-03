package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
public final class ym8 extends en8 {
    public final zm8 G;

    public ym8(zm8 zm8Var, Context context, int i, nv7 nv7Var) {
        super(context, i, nv7Var, null);
        this.G = zm8Var;
    }

    @Override
    public final boolean f() {
        od9 U;
        bn8 bn8Var = this.G.d;
        mub mubVar = bn8Var.c;
        View G = mubVar.G(this);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
        }
        if (U != null) {
            int b = U.b();
            int i = bn8Var.E;
            if (i == bn8Var.n && b == (bn8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean g(en8 en8Var) {
        od9 U;
        int b;
        bn8 bn8Var = this.G.d;
        mub mubVar = bn8Var.c;
        View G = mubVar.G(en8Var);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            return bn8Var.x[b - bn8Var.o0];
        }
        return false;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void i(en8 en8Var, boolean z) {
        od9 U;
        int b;
        bn8 bn8Var = this.G.d;
        bn8Var.c.getChildCount();
        if (z && bn8Var.M) {
            Arrays.fill(bn8Var.x, false);
            for (int i = bn8Var.o0; i < bn8Var.o0 + bn8Var.E; i++) {
                od9 L = bn8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof en8) {
                        ((en8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(en8Var, z);
        mub mubVar = bn8Var.c;
        View G = mubVar.G(en8Var);
        if (G == null) {
            U = null;
        } else {
            U = mubVar.U(G);
        }
        if (U != null && (b = U.b()) != -1) {
            bn8Var.x[b - bn8Var.o0] = z;
        }
        bn8Var.k0();
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(en8 en8Var) {
        this.G.d.p0(en8Var);
    }

    @Override
    public final boolean m(ArrayList arrayList) {
        bn8 bn8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            bn8Var.c.getClass();
            int S = RecyclerView.S(this) - bn8Var.o0;
            if (S >= 0) {
                oz ozVar = this.d;
                ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < bn8Var.n) {
                    for (int length = bn8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = bn8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    bn8Var.w[i] = (CharSequence) arrayList.remove(0);
                    bn8Var.E++;
                    i++;
                }
                bn8Var.v0();
                bn8Var.h0 = (bn8Var.o0 + i) - 1;
                bn8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean p() {
        return this.G.d.M;
    }
}
