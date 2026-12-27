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

    public w4(xv6 xv6Var) {
        this.b = xv6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        x59 x59Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 D = ((xv6) obj).D(i);
                if (D == null) {
                    return null;
                }
                return D.a;
            default:
                int[] iArr = {0, 0};
                a69 a69Var = (a69) obj;
                ArrayList arrayList = a69Var.a;
                a69Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(a69Var);
                    a69Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(a69Var, ((x59) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((x59) arrayList.get(i3)).a == i) {
                            x59Var = (x59) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        x59Var = null;
                    }
                }
                if (x59Var == null) {
                    return null;
                }
                RectF rectF = x59Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(a69Var, i);
                obtain2.setParent(a69Var);
                obtain2.setPackageName(a69Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(x59Var.l.i());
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
                ((xv6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 E = ((xv6) this.b).E(i);
                if (E == null) {
                    return null;
                }
                return E.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        x59 x59Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((xv6) obj).I(i, i2, bundle);
            default:
                a69 a69Var = (a69) obj;
                ArrayList arrayList = a69Var.a;
                if (i == -1) {
                    return a69Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((x59) arrayList.get(i3)).a == i) {
                            x59Var = (x59) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        x59Var = null;
                    }
                }
                if (x59Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) a69Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(a69Var.getContext().getPackageName());
                            obtain.setSource(a69Var, i);
                            if (a69Var.getParent() != null) {
                                a69Var.getParent().requestSendAccessibilityEvent(a69Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        z59 z59Var = a69Var.y;
                        if (z59Var != null) {
                            ProfileActivity profileActivity = ((b69) z59Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(a69 a69Var) {
        this.b = a69Var;
    }
}
