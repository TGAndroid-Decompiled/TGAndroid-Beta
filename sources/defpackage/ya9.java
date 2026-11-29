package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class ya9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public ya9(za9 za9Var) {
        this.e = za9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                za9 za9Var = (za9) obj;
                boolean e = za9Var.e();
                RecyclerView recyclerView = za9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(hlc.class.getName());
                hlc hlcVar = (hlc) obj;
                bx7 bx7Var = hlcVar.e;
                if (bx7Var != null && bx7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (hlcVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (hlcVar.canScrollHorizontally(-1)) {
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
                za9 za9Var = (za9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = za9Var.e();
                RecyclerView recyclerView = za9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    vi2 vi2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                hlc hlcVar = (hlc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && hlcVar.canScrollHorizontally(-1)) {
                        hlcVar.setCurrentItem(hlcVar.f - 1);
                        return true;
                    }
                } else if (hlcVar.canScrollHorizontally(1)) {
                    hlcVar.setCurrentItem(hlcVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public ya9(hlc hlcVar) {
        this.e = hlcVar;
    }
}
