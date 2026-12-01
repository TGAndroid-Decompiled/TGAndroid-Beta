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

    public w4(yl6 yl6Var) {
        this.b = yl6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        pt8 pt8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 F0 = ((yl6) obj).F0(i);
                if (F0 == null) {
                    return null;
                }
                return F0.a;
            default:
                int[] iArr = {0, 0};
                st8 st8Var = (st8) obj;
                ArrayList arrayList = st8Var.a;
                st8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(st8Var);
                    st8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(st8Var, ((pt8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((pt8) arrayList.get(i3)).a == i) {
                            pt8Var = (pt8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        pt8Var = null;
                    }
                }
                if (pt8Var == null) {
                    return null;
                }
                RectF rectF = pt8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(st8Var, i);
                obtain2.setParent(st8Var);
                obtain2.setPackageName(st8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(pt8Var.l.i());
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
                ((yl6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 H0 = ((yl6) this.b).H0(i);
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
        pt8 pt8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((yl6) obj).M0(i, i2, bundle);
            default:
                st8 st8Var = (st8) obj;
                ArrayList arrayList = st8Var.a;
                if (i == -1) {
                    return st8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((pt8) arrayList.get(i3)).a == i) {
                            pt8Var = (pt8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        pt8Var = null;
                    }
                }
                if (pt8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) st8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(st8Var.getContext().getPackageName());
                            obtain.setSource(st8Var, i);
                            if (st8Var.getParent() != null) {
                                st8Var.getParent().requestSendAccessibilityEvent(st8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        rt8 rt8Var = st8Var.y;
                        if (rt8Var != null) {
                            ProfileActivity profileActivity = ((tt8) rt8Var).b;
                            RectF rectF = ProfileActivity.Z6;
                            profileActivity.t2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(st8 st8Var) {
        this.b = st8Var;
    }
}
