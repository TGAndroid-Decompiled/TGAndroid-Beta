package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class xoa implements bf9 {
    public final ooa a;
    public final uqa b;

    public xoa(uqa uqaVar, ooa ooaVar) {
        this.b = uqaVar;
        this.a = ooaVar;
    }

    @Override
    public final boolean mo11e(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoa.mo11e(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void j() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void p(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
