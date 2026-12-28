package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.Button;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ProfileActivity;
public class w4 extends AccessibilityNodeProvider {
    public final byte a = 1;
    public final Object b;

    public w4(pp6 pp6Var) {
        this.b = pp6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        jx8 jx8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 g = ((pp6) obj).g(i);
                if (g == null) {
                    return null;
                }
                return g.a;
            default:
                int[] iArr = {0, 0};
                mx8 mx8Var = (mx8) obj;
                ArrayList arrayList = mx8Var.a;
                mx8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(mx8Var);
                    mx8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(mx8Var, ((jx8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((jx8) arrayList.get(i3)).a == i) {
                            jx8Var = (jx8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        jx8Var = null;
                    }
                }
                if (jx8Var == null) {
                    return null;
                }
                RectF rectF = jx8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(mx8Var, i);
                obtain2.setParent(mx8Var);
                obtain2.setPackageName(mx8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(jx8Var.l.i());
                Rect rect = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                obtain2.setBoundsInParent(rect);
                rect.offset(iArr[0], iArr[1]);
                obtain2.setBoundsInScreen(rect);
                return obtain2;
        }
    }

    @Override
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        switch (this.a) {
            case 0:
                ((pp6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 h = ((pp6) this.b).h(i);
                if (h == null) {
                    return null;
                }
                return h.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        jx8 jx8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((pp6) obj).D(i, i2, bundle);
            default:
                mx8 mx8Var = (mx8) obj;
                ArrayList arrayList = mx8Var.a;
                if (i == -1) {
                    return mx8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((jx8) arrayList.get(i3)).a == i) {
                            jx8Var = (jx8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        jx8Var = null;
                    }
                }
                if (jx8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) mx8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(mx8Var.getContext().getPackageName());
                            obtain.setSource(mx8Var, i);
                            if (mx8Var.getParent() != null) {
                                mx8Var.getParent().requestSendAccessibilityEvent(mx8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        lx8 lx8Var = mx8Var.y;
                        if (lx8Var != null) {
                            ProfileActivity profileActivity = ((nx8) lx8Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(mx8 mx8Var) {
        this.b = mx8Var;
    }
}
