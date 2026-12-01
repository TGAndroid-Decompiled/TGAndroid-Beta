package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
public final class wc9 extends r4 {
    public final byte d = 1;
    public final Object e;

    public wc9(xc9 xc9Var) {
        this.e = xc9Var;
    }

    @Override
    public final void b(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc9.b(android.view.View, android.view.accessibility.AccessibilityEvent):void");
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
                xc9 xc9Var = (xc9) obj;
                boolean e = xc9Var.e();
                RecyclerView recyclerView = xc9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, v4Var);
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v4Var.i(enc.class.getName());
                enc encVar = (enc) obj;
                zy7 zy7Var = encVar.e;
                if (zy7Var != null && zy7Var.b() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                accessibilityNodeInfo.setScrollable(z);
                if (encVar.canScrollHorizontally(1)) {
                    v4Var.a(4096);
                }
                if (encVar.canScrollHorizontally(-1)) {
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
                xc9 xc9Var = (xc9) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                boolean e = xc9Var.e();
                RecyclerView recyclerView = xc9Var.d;
                if (!e && recyclerView.getLayoutManager() != null) {
                    qi2 qi2Var = recyclerView.getLayoutManager().b.b;
                }
                return false;
            default:
                enc encVar = (enc) obj;
                if (super.d(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && encVar.canScrollHorizontally(-1)) {
                        encVar.setCurrentItem(encVar.f - 1);
                        return true;
                    }
                } else if (encVar.canScrollHorizontally(1)) {
                    encVar.setCurrentItem(encVar.f + 1);
                    return true;
                }
                return false;
        }
    }

    public wc9(enc encVar) {
        this.e = encVar;
    }
}
