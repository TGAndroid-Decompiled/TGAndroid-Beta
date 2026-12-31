package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class y84 extends tm6 {
    public final z84 f;

    public y84(z84 z84Var) {
        super((byte) 2);
        this.f = z84Var;
    }

    @Override
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        z84 z84Var = this.f;
        View view = z84Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return z84Var.k(i, i2);
                        }
                        if (z84Var.k != i) {
                            return false;
                        }
                        z84Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        z84Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = z84Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = z84Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            z84Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            z84Var.m(i4, 65536);
                        }
                        z84Var.k = i;
                        view.invalidate();
                        z84Var.m(i, 32768);
                        return true;
                    }
                } else if (z84Var.l != i) {
                    return false;
                } else {
                    z84Var.l = Integer.MIN_VALUE;
                    z84Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = z84Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    z84Var.l = Integer.MIN_VALUE;
                    z84Var.m(i3, 8);
                }
                z84Var.l = i;
                z84Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = fqf.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final x4 l(int i) {
        return new x4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final x4 z(int i) {
        int i2;
        z84 z84Var = this.f;
        if (i == 2) {
            i2 = z84Var.k;
        } else {
            i2 = z84Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return l(i2);
    }
}
