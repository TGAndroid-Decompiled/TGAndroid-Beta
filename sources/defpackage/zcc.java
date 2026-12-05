package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zcc extends ke9 {
    public final byte a = 0;
    public int b;
    public final Object c;

    public zcc(zn0 zn0Var, int i) {
        this.c = zn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        h1d h1dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (h1dVar = ((pyc) ((zn0) this.c).c).o0) != null) {
                    h1dVar.a();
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
                cdc cdcVar = (cdc) obj;
                qdc qdcVar = cdcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > pl.M(96.0f)) {
                    View findFocus = qdcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = qdcVar;
                    }
                    pl.v1(findFocus);
                }
                if (i2 != 0 && qdcVar.c()) {
                    cdcVar.k1 = qdcVar.getContentTopOffset();
                    cdcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                pyc pycVar = (pyc) ((zn0) obj).c;
                if (i3 == 0) {
                    pycVar.I0();
                    return;
                } else {
                    recyclerView.post(new wwc(pycVar, (byte) 9));
                    return;
                }
        }
    }

    public zcc(cdc cdcVar) {
        this.c = cdcVar;
    }
}
