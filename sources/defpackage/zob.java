package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
public class zob extends cpb {
    public final u9b p0;

    public zob(u9b u9bVar, g63 g63Var) {
        this.p0 = u9bVar;
        this.g0 = g63Var;
    }

    public final void V(Canvas canvas) {
        Layout staticTextLayout = this.p0.getStaticTextLayout();
        int v0 = pqb.v0(pqb.De, this.g0);
        this.o.setColor(v0);
        this.p.setColor(v0);
        g(canvas, staticTextLayout, this.u, this.v, true, true, 0.0f);
    }

    @Override
    public final void h(int i, lj2 lj2Var, boolean z) {
        lj2Var.d = this.p0.getStaticTextLayout();
        lj2Var.b = 0.0f;
        lj2Var.c = 0.0f;
        lj2Var.a = 0;
    }

    @Override
    public final int j(int i, int i2, int i3, int i4, xob xobVar, boolean z) {
        yob yobVar = (yob) xobVar;
        if (i2 < 0) {
            i2 = 1;
        }
        Layout staticTextLayout = yobVar.getStaticTextLayout();
        if (i2 > staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) {
            i2 = (int) ((staticTextLayout.getLineBottom(staticTextLayout.getLineCount() - 1) + 0.0f) - 1.0f);
        }
        lj2 lj2Var = this.a0;
        Layout layout = (Layout) lj2Var.d;
        if (layout != null) {
            int i5 = (int) (i - lj2Var.c);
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
                    return lj2Var.a + layout.getOffsetForHorizontal(i6, i5);
                } catch (Exception e) {
                    yc4.g(e, true);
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
