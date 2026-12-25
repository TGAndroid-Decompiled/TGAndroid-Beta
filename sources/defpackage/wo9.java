package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class wo9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public wo9(xo9 xo9Var) {
        this.e = xo9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    @Override
    public final void c(View view, v4 v4Var) {
        boolean z;
        byte b = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (b) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v4Var.a);
                xo9 xo9Var = (xo9) obj;
                boolean e = xo9Var.e();
                RecyclerView recyclerView = xo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(y3d.class.getName());
                y3d y3dVar = (y3d) obj;
                na8 na8Var = y3dVar.e;
                if (na8Var != null && na8Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (y3dVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (y3dVar.canScrollHorizontally(-1)) {
                    v4Var.a(8192);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean d(View view, int i, Bundle bundle) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                xo9 xo9Var = (xo9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = xo9Var.e();
                RecyclerView recyclerView = xo9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    cm2 cm2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                y3d y3dVar = (y3d) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && y3dVar.canScrollHorizontally(-1)) {
                        y3dVar.setCurrentItem(y3dVar.f - 1);
                        return true;
                    }
                } else if (y3dVar.canScrollHorizontally(1)) {
                    y3dVar.setCurrentItem(y3dVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public wo9(y3d y3dVar) {
        this.e = y3dVar;
    }
}
