package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class woa implements ye9 {
    public final loa a;
    public final kra b;

    public woa(kra kraVar, loa loaVar) {
        this.b = kraVar;
        this.a = loaVar;
    }

    @Override
    public final boolean mo0c(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.woa.mo0c(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void o(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
