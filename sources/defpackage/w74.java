package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class w74 extends al6 {
    public final x74 f;

    public w74(x74 x74Var) {
        super((byte) 2);
        this.f = x74Var;
    }

    @Override
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        x74 x74Var = this.f;
        View view = x74Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return x74Var.k(i, i2);
                        }
                        if (x74Var.k != i) {
                            return false;
                        }
                        x74Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        x74Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = x74Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = x74Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            x74Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            x74Var.m(i4, 65536);
                        }
                        x74Var.k = i;
                        view.invalidate();
                        x74Var.m(i, 32768);
                        return true;
                    }
                } else if (x74Var.l != i) {
                    return false;
                } else {
                    x74Var.l = Integer.MIN_VALUE;
                    x74Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = x74Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    x74Var.l = Integer.MIN_VALUE;
                    x74Var.m(i3, 8);
                }
                x74Var.l = i;
                x74Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = hlc.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 k(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 l(int i) {
        int i2;
        x74 x74Var = this.f;
        if (i == 2) {
            i2 = x74Var.k;
        } else {
            i2 = x74Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return k(i2);
    }
}
