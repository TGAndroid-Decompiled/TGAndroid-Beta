package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ydc extends yf9 {
    public final byte a = 0;
    public int b;
    public final Object c;

    public ydc(jo0 jo0Var, int i) {
        this.c = jo0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        i2d i2dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (i2dVar = ((ozc) ((jo0) this.c).c).o0) != null) {
                    i2dVar.a();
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
                bec becVar = (bec) obj;
                pec pecVar = becVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = pecVar.findFocus();
                    if (findFocus == null) {
                        findFocus = pecVar;
                    }
                    bm.w1(findFocus);
                }
                if (i2 != 0 && pecVar.c()) {
                    becVar.k1 = pecVar.getContentTopOffset();
                    becVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                ozc ozcVar = (ozc) ((jo0) obj).c;
                if (i3 == 0) {
                    ozcVar.I0();
                    return;
                } else {
                    recyclerView.post(new wxc(ozcVar, (byte) 9));
                    return;
                }
        }
    }

    public ydc(bec becVar) {
        this.c = becVar;
    }
}
