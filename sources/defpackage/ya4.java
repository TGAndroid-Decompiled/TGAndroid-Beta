package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
public final class ya4 extends pp6 {
    public final za4 f;

    public ya4(za4 za4Var) {
        super((byte) 2);
        this.f = za4Var;
    }

    @Override
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        za4 za4Var = this.f;
        View view = za4Var.i;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return za4Var.k(i, i2);
                        }
                        if (za4Var.k != i) {
                            return false;
                        }
                        za4Var.k = Integer.MIN_VALUE;
                        view.invalidate();
                        za4Var.m(i, 65536);
                        return true;
                    }
                    AccessibilityManager accessibilityManager = za4Var.h;
                    if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = za4Var.k) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            za4Var.k = Integer.MIN_VALUE;
                            view.invalidate();
                            za4Var.m(i4, 65536);
                        }
                        za4Var.k = i;
                        view.invalidate();
                        za4Var.m(i, 32768);
                        return true;
                    }
                } else if (za4Var.l != i) {
                    return false;
                } else {
                    za4Var.l = Integer.MIN_VALUE;
                    za4Var.m(i, 8);
                    return true;
                }
            } else if ((view.isFocused() || view.requestFocus()) && (i3 = za4Var.l) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    za4Var.l = Integer.MIN_VALUE;
                    za4Var.m(i3, 8);
                }
                za4Var.l = i;
                za4Var.m(i, 8);
                return true;
            }
            return false;
        }
        WeakHashMap weakHashMap = fef.a;
        return view.performAccessibilityAction(i2, bundle);
    }

    @Override
    public final v4 g(int i) {
        return new v4(AccessibilityNodeInfo.obtain(this.f.j(i).a));
    }

    @Override
    public final v4 h(int i) {
        int i2;
        za4 za4Var = this.f;
        if (i == 2) {
            i2 = za4Var.k;
        } else {
            i2 = za4Var.l;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return g(i2);
    }
}
