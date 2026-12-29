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

    public w4(kq6 kq6Var) {
        this.b = kq6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        az8 az8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 g = ((kq6) obj).g(i);
                if (g == null) {
                    return null;
                }
                return g.a;
            default:
                int[] iArr = {0, 0};
                dz8 dz8Var = (dz8) obj;
                ArrayList arrayList = dz8Var.a;
                dz8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(dz8Var);
                    dz8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(dz8Var, ((az8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((az8) arrayList.get(i3)).a == i) {
                            az8Var = (az8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        az8Var = null;
                    }
                }
                if (az8Var == null) {
                    return null;
                }
                RectF rectF = az8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(dz8Var, i);
                obtain2.setParent(dz8Var);
                obtain2.setPackageName(dz8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(az8Var.l.i());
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
                ((kq6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 h = ((kq6) this.b).h(i);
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
        az8 az8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((kq6) obj).D(i, i2, bundle);
            default:
                dz8 dz8Var = (dz8) obj;
                ArrayList arrayList = dz8Var.a;
                if (i == -1) {
                    return dz8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((az8) arrayList.get(i3)).a == i) {
                            az8Var = (az8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        az8Var = null;
                    }
                }
                if (az8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) dz8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(dz8Var.getContext().getPackageName());
                            obtain.setSource(dz8Var, i);
                            if (dz8Var.getParent() != null) {
                                dz8Var.getParent().requestSendAccessibilityEvent(dz8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        cz8 cz8Var = dz8Var.y;
                        if (cz8Var != null) {
                            ProfileActivity profileActivity = ((ez8) cz8Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(dz8 dz8Var) {
        this.b = dz8Var;
    }
}
