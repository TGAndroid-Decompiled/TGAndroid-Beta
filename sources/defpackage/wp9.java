package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class wp9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public wp9(xp9 xp9Var) {
        this.e = xp9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                xp9 xp9Var = (xp9) obj;
                boolean e = xp9Var.e();
                RecyclerView recyclerView = xp9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(j5d.class.getName());
                j5d j5dVar = (j5d) obj;
                mb8 mb8Var = j5dVar.e;
                if (mb8Var != null && mb8Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (j5dVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (j5dVar.canScrollHorizontally(-1)) {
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
                xp9 xp9Var = (xp9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = xp9Var.e();
                RecyclerView recyclerView = xp9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    em2 em2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                j5d j5dVar = (j5d) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && j5dVar.canScrollHorizontally(-1)) {
                        j5dVar.setCurrentItem(j5dVar.f - 1);
                        return true;
                    }
                } else if (j5dVar.canScrollHorizontally(1)) {
                    j5dVar.setCurrentItem(j5dVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public wp9(j5d j5dVar) {
        this.e = j5dVar;
    }
}
