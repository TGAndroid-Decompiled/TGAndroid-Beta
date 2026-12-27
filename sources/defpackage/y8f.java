package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
public final class y8f extends npe {
    public final byte a;
    public final a9f b;

    public y8f(a9f a9fVar, byte b) {
        this.a = b;
        this.b = a9fVar;
    }

    @Override
    public final void c() {
        View view;
        byte b = this.a;
        a9f a9fVar = this.b;
        switch (b) {
            case 0:
                if (a9fVar.o && (view = a9fVar.g) != null) {
                    view.setTranslationY(0.0f);
                    a9fVar.d.setTranslationY(0.0f);
                }
                a9fVar.d.setVisibility(8);
                a9fVar.d.setTransitioning(false);
                a9fVar.s = null;
                sa7 sa7Var = a9fVar.k;
                if (sa7Var != null) {
                    sa7Var.t(a9fVar.j);
                    a9fVar.j = null;
                    a9fVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = a9fVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = sne.a;
                    ine.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                a9fVar.s = null;
                a9fVar.d.requestLayout();
                return;
        }
    }
}
