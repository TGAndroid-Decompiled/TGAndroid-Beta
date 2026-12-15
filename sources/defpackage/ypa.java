package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class ypa implements rf9 {
    public final npa a;
    public final nsa b;

    public ypa(nsa nsaVar, npa npaVar) {
        this.b = nsaVar;
        this.a = npaVar;
    }

    @Override
    public final void e() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo23g(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ypa.mo23g(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
