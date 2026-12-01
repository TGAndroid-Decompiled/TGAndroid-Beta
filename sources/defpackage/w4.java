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

    public w4(xl6 xl6Var) {
        this.b = xl6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        qt8 qt8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 F0 = ((xl6) obj).F0(i);
                if (F0 == null) {
                    return null;
                }
                return F0.a;
            default:
                int[] iArr = {0, 0};
                tt8 tt8Var = (tt8) obj;
                ArrayList arrayList = tt8Var.a;
                tt8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(tt8Var);
                    tt8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(tt8Var, ((qt8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((qt8) arrayList.get(i3)).a == i) {
                            qt8Var = (qt8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        qt8Var = null;
                    }
                }
                if (qt8Var == null) {
                    return null;
                }
                RectF rectF = qt8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(tt8Var, i);
                obtain2.setParent(tt8Var);
                obtain2.setPackageName(tt8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(qt8Var.l.i());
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
                ((xl6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 H0 = ((xl6) this.b).H0(i);
                if (H0 == null) {
                    return null;
                }
                return H0.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        qt8 qt8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((xl6) obj).M0(i, i2, bundle);
            default:
                tt8 tt8Var = (tt8) obj;
                ArrayList arrayList = tt8Var.a;
                if (i == -1) {
                    return tt8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((qt8) arrayList.get(i3)).a == i) {
                            qt8Var = (qt8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        qt8Var = null;
                    }
                }
                if (qt8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) tt8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(tt8Var.getContext().getPackageName());
                            obtain.setSource(tt8Var, i);
                            if (tt8Var.getParent() != null) {
                                tt8Var.getParent().requestSendAccessibilityEvent(tt8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        st8 st8Var = tt8Var.y;
                        if (st8Var != null) {
                            ProfileActivity profileActivity = ((ut8) st8Var).b;
                            RectF rectF = ProfileActivity.Z6;
                            profileActivity.u2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(tt8 tt8Var) {
        this.b = tt8Var;
    }
}
