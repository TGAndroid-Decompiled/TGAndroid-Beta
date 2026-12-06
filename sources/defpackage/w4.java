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
    public final byte a = 0;
    public final Object b;

    public w4(in6 in6Var) {
        this.b = in6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        tv8 tv8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 I = ((in6) obj).I(i);
                if (I == null) {
                    return null;
                }
                return I.a;
            default:
                int[] iArr = {0, 0};
                wv8 wv8Var = (wv8) obj;
                ArrayList arrayList = wv8Var.a;
                wv8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(wv8Var);
                    wv8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(wv8Var, ((tv8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((tv8) arrayList.get(i3)).a == i) {
                            tv8Var = (tv8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        tv8Var = null;
                    }
                }
                if (tv8Var == null) {
                    return null;
                }
                RectF rectF = tv8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(wv8Var, i);
                obtain2.setParent(wv8Var);
                obtain2.setPackageName(wv8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(tv8Var.l.i());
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
                ((in6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 d0 = ((in6) this.b).d0(i);
                if (d0 == null) {
                    return null;
                }
                return d0.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        tv8 tv8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((in6) obj).E0(i, i2, bundle);
            default:
                wv8 wv8Var = (wv8) obj;
                ArrayList arrayList = wv8Var.a;
                if (i == -1) {
                    return wv8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((tv8) arrayList.get(i3)).a == i) {
                            tv8Var = (tv8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        tv8Var = null;
                    }
                }
                if (tv8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) wv8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(wv8Var.getContext().getPackageName());
                            obtain.setSource(wv8Var, i);
                            if (wv8Var.getParent() != null) {
                                wv8Var.getParent().requestSendAccessibilityEvent(wv8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        vv8 vv8Var = wv8Var.y;
                        if (vv8Var != null) {
                            ProfileActivity profileActivity = ((xv8) vv8Var).b;
                            RectF rectF = ProfileActivity.s7;
                            profileActivity.E2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(wv8 wv8Var) {
        this.b = wv8Var;
    }
}
