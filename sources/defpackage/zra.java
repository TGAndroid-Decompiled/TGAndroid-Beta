package defpackage;

import android.graphics.Point;
import org.telegram.ui.ActionBar.e;
public final class zra implements sh9 {
    public final qra a;
    public final kua b;

    public zra(kua kuaVar, qra qraVar) {
        this.b = kuaVar;
        this.a = qraVar;
    }

    @Override
    public final boolean mo14f(float r17, float r18, int r19, android.view.View r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zra.mo14f(float, float, int, android.view.View):boolean");
    }

    @Override
    public final void g() {
        e eVar = this.b.h1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final void m(float f) {
        e eVar = this.b.h1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
