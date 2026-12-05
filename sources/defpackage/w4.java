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

    public w4(ng9 ng9Var) {
        this.b = ng9Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        ov8 ov8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 x0 = ((ng9) obj).x0(i);
                if (x0 == null) {
                    return null;
                }
                return x0.a;
            default:
                int[] iArr = {0, 0};
                rv8 rv8Var = (rv8) obj;
                ArrayList arrayList = rv8Var.a;
                rv8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(rv8Var);
                    rv8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(rv8Var, ((ov8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((ov8) arrayList.get(i3)).a == i) {
                            ov8Var = (ov8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        ov8Var = null;
                    }
                }
                if (ov8Var == null) {
                    return null;
                }
                RectF rectF = ov8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(rv8Var, i);
                obtain2.setParent(rv8Var);
                obtain2.setPackageName(rv8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(ov8Var.l.i());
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
                ((ng9) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 G0 = ((ng9) this.b).G0(i);
                if (G0 == null) {
                    return null;
                }
                return G0.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        ov8 ov8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ng9) obj).L0(i, i2, bundle);
            default:
                rv8 rv8Var = (rv8) obj;
                ArrayList arrayList = rv8Var.a;
                if (i == -1) {
                    return rv8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((ov8) arrayList.get(i3)).a == i) {
                            ov8Var = (ov8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        ov8Var = null;
                    }
                }
                if (ov8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) rv8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(rv8Var.getContext().getPackageName());
                            obtain.setSource(rv8Var, i);
                            if (rv8Var.getParent() != null) {
                                rv8Var.getParent().requestSendAccessibilityEvent(rv8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        qv8 qv8Var = rv8Var.y;
                        if (qv8Var != null) {
                            ProfileActivity profileActivity = ((sv8) qv8Var).b;
                            RectF rectF = ProfileActivity.a7;
                            profileActivity.u2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(rv8 rv8Var) {
        this.b = rv8Var;
    }
}
