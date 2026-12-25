package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class xo9 extends r4 {
    public final RecyclerView d;
    public final wo9 e = new wo9(this);

    public xo9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                bi6 bi6Var = (bi6) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = bi6Var.b;
                cm2 cm2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !bi6Var.b.canScrollVertically(-1) && !bi6Var.b.canScrollHorizontally(-1) && !bi6Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    zn9 zn9Var = bi6Var.b.x;
                    if (zn9Var != null) {
                        accessibilityEvent.setItemCount(zn9Var.b());
                    }
                }
                if (bi6Var.r() > 0) {
                    accessibilityEvent.setFromIndex(bi6Var.K0());
                    accessibilityEvent.setToIndex(bi6Var.M0());
                }
            }
        }
    }

    @Override
    public final void c(View view, v4 v4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, v4Var.a);
        if (!e()) {
            RecyclerView recyclerView = this.d;
            if (recyclerView.getLayoutManager() != null) {
                go9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.y0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.d0() && !recyclerView.y0.g) {
            return false;
        }
        return true;
    }
}
