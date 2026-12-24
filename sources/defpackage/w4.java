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

    public w4(ew6 ew6Var) {
        this.b = ew6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        c69 c69Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 Y = ((ew6) obj).Y(i);
                if (Y == null) {
                    return null;
                }
                return Y.a;
            default:
                int[] iArr = {0, 0};
                f69 f69Var = (f69) obj;
                ArrayList arrayList = f69Var.a;
                f69Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(f69Var);
                    f69Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(f69Var, ((c69) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((c69) arrayList.get(i3)).a == i) {
                            c69Var = (c69) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        c69Var = null;
                    }
                }
                if (c69Var == null) {
                    return null;
                }
                RectF rectF = c69Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(f69Var, i);
                obtain2.setParent(f69Var);
                obtain2.setPackageName(f69Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(c69Var.l.i());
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
                ((ew6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 Z = ((ew6) this.b).Z(i);
                if (Z == null) {
                    return null;
                }
                return Z.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        c69 c69Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ew6) obj).c0(i, i2, bundle);
            default:
                f69 f69Var = (f69) obj;
                ArrayList arrayList = f69Var.a;
                if (i == -1) {
                    return f69Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((c69) arrayList.get(i3)).a == i) {
                            c69Var = (c69) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        c69Var = null;
                    }
                }
                if (c69Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) f69Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(f69Var.getContext().getPackageName());
                            obtain.setSource(f69Var, i);
                            if (f69Var.getParent() != null) {
                                f69Var.getParent().requestSendAccessibilityEvent(f69Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        e69 e69Var = f69Var.y;
                        if (e69Var != null) {
                            ProfileActivity profileActivity = ((g69) e69Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(f69 f69Var) {
        this.b = f69Var;
    }
}
