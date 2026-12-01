package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class zc9 extends r4 {
    public final byte d = 0;
    public final Object e;

    public zc9(ad9 ad9Var) {
        this.e = ad9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                ad9 ad9Var = (ad9) obj;
                boolean e = ad9Var.e();
                RecyclerView recyclerView = ad9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(hnc.class.getName());
                hnc hncVar = (hnc) obj;
                cz7 cz7Var = hncVar.e;
                if (cz7Var != null && cz7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (hncVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (hncVar.canScrollHorizontally(-1)) {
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
                ad9 ad9Var = (ad9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = ad9Var.e();
                RecyclerView recyclerView = ad9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    qi2 qi2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                hnc hncVar = (hnc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && hncVar.canScrollHorizontally(-1)) {
                        hncVar.setCurrentItem(hncVar.f - 1);
                        return true;
                    }
                } else if (hncVar.canScrollHorizontally(1)) {
                    hncVar.setCurrentItem(hncVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public zc9(hnc hncVar) {
        this.e = hncVar;
    }
}
