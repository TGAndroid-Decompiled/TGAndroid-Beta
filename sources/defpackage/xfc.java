package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xfc extends xg9 {
    public final byte a = 0;
    public int b;
    public final Object c;

    public xfc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        g4d g4dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (g4dVar = ((m1d) ((ko0) this.c).c).o0) != null) {
                    g4dVar.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                agc agcVar = (agc) obj;
                ogc ogcVar = agcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = ogcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = ogcVar;
                    }
                    bm.w1(findFocus);
                }
                if (i2 != 0 && ogcVar.c()) {
                    agcVar.k1 = ogcVar.getContentTopOffset();
                    agcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                m1d m1dVar = (m1d) ((ko0) obj).c;
                if (i3 == 0) {
                    m1dVar.J0();
                    return;
                } else {
                    recyclerView.post(new tzc(m1dVar, (byte) 9));
                    return;
                }
        }
    }

    public xfc(agc agcVar) {
        this.c = agcVar;
    }
}
