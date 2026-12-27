package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class zpd extends cqd {
    public final pqb p0;

    public zpd(pqb pqbVar, ua3 ua3Var) {
        this.p0 = pqbVar;
        this.g0 = ua3Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int u0 = ord.u0(ord.xe, this.g0);
        this.o.setColor(u0);
        this.p.setColor(u0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, ln2 ln2Var, boolean z) {
        ln2Var.d = this.p0.getStaticTextLayout();
        ln2Var.b = 0.0f;
        ln2Var.c = 0.0f;
        ln2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, xpd xpdVar, boolean z) {
        ypd ypdVar = (ypd) xpdVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = ypdVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        ln2 ln2Var = this.a0;
        Layout layout = (Layout) ln2Var.d;
        if (layout != null) {
            int i5 = (int) (i - ln2Var.c);
            int i6 = 0;
            while (true) {
                if (i6 < layout.getLineCount()) {
                    if (i2 > layout.getLineTop(i6) + i4 && i2 < layout.getLineBottom(i6) + i4) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 >= 0) {
                try {
                    return ln2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return -1;
    }

    @Override
    public final int l() {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        return staticTextLayout.getLineBottom(0) - staticTextLayout.getLineTop(0);
    }
}
