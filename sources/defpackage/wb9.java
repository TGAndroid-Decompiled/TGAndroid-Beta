package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
public final class wb9 extends r4 {
    public final RecyclerView d;
    public final vb9 e = new vb9(this);

    public wb9(RecyclerView recyclerView) {
        this.d = recyclerView;
    }

    @Override
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !e()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                e76 e76Var = (e76) recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = e76Var.b;
                xh2 xh2Var = recyclerView2.b;
                if (accessibilityEvent != null) {
                    boolean z = true;
                    if (!recyclerView2.canScrollVertically(1) && !e76Var.b.canScrollVertically(-1) && !e76Var.b.canScrollHorizontally(-1) && !e76Var.b.canScrollHorizontally(1)) {
                        z = false;
                    }
                    accessibilityEvent.setScrollable(z);
                    xa9 xa9Var = e76Var.b.x;
                    if (xa9Var != null) {
                        accessibilityEvent.setItemCount(xa9Var.b());
                    }
                }
                if (e76Var.r() > 0) {
                    accessibilityEvent.setFromIndex(e76Var.K0());
                    accessibilityEvent.setToIndex(e76Var.M0());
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
                fb9 layoutManager = recyclerView.getLayoutManager();
                RecyclerView recyclerView2 = layoutManager.b;
                layoutManager.R(recyclerView2.b, recyclerView2.v0, v4Var);
            }
        }
    }

    @Override
    public final boolean d(android.view.View r3, int r4, android.os.Bundle r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb9.d(android.view.View, int, android.os.Bundle):boolean");
    }

    public final boolean e() {
        RecyclerView recyclerView = this.d;
        if (!recyclerView.b0() && !recyclerView.v0.g) {
            return false;
        }
        return true;
    }
}
