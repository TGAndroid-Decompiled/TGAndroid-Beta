package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class zxa implements sm9 {
    public final qxa a;
    public final m0b b;

    public zxa(m0b m0bVar, qxa qxaVar) {
        this.b = m0bVar;
        this.a = qxaVar;
    }

    @Override
    public final void e() {
        e eVar = this.b.i1;
        if (eVar != null) {
            Point point = cm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo9f(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.mo9f(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j(float f) {
        e eVar = this.b.i1;
        if (eVar != null) {
            Point point = cm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
