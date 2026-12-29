package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class za4 extends kq6 {
    public final ab4 f;

    public za4(ab4 ab4Var) {
        super((byte) 2);
        this.f = ab4Var;
    }

    @Override
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        ab4 ab4Var = this.f;
        View view = ab4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return ab4Var.k(i, i2);
                        }
                        if (ab4Var.k != i) {
                            return false;
                        }
                        ab4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        ab4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = ab4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = ab4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            ab4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            ab4Var.m(i4, 65536);
                        }
                        ab4Var.k = i;
                        view.invalidate();
                        ab4Var.m(i, 32768);
                        return true;
                    }
                } else if (ab4Var.l != i) {
                    return false;
                } else {
                    ab4Var.l = Integer.MIN_VALUE;
                    ab4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = ab4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    ab4Var.l = Integer.MIN_VALUE;
                    ab4Var.m(i3, 8);
                }
                ab4Var.l = i;
                ab4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = cif.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 g(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 h(int i) {
        int i2;
        ab4 ab4Var = this.f;
        if (i == 2) {
            i2 = ab4Var.k;
        } else {
            i2 = ab4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return g(i2);
    }
}
