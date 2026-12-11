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

    public w4(no6 no6Var) {
        this.b = no6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        pw8 pw8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 N0 = ((no6) obj).N0(i);
                if (N0 == null) {
                    return null;
                }
                return N0.a;
            default:
                int[] iArr = {0, 0};
                sw8 sw8Var = (sw8) obj;
                ArrayList arrayList = sw8Var.a;
                sw8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(sw8Var);
                    sw8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(sw8Var, ((pw8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((pw8) arrayList.get(i3)).a == i) {
                            pw8Var = (pw8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        pw8Var = null;
                    }
                }
                if (pw8Var == null) {
                    return null;
                }
                RectF rectF = pw8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(sw8Var, i);
                obtain2.setParent(sw8Var);
                obtain2.setPackageName(sw8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(pw8Var.l.i());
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
                ((no6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 O0 = ((no6) this.b).O0(i);
                if (O0 == null) {
                    return null;
                }
                return O0.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        pw8 pw8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((no6) obj).S0(i, i2, bundle);
            default:
                sw8 sw8Var = (sw8) obj;
                ArrayList arrayList = sw8Var.a;
                if (i == -1) {
                    return sw8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((pw8) arrayList.get(i3)).a == i) {
                            pw8Var = (pw8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        pw8Var = null;
                    }
                }
                if (pw8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) sw8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(sw8Var.getContext().getPackageName());
                            obtain.setSource(sw8Var, i);
                            if (sw8Var.getParent() != null) {
                                sw8Var.getParent().requestSendAccessibilityEvent(sw8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        rw8 rw8Var = sw8Var.y;
                        if (rw8Var != null) {
                            ProfileActivity profileActivity = ((tw8) rw8Var).b;
                            RectF rectF = ProfileActivity.s7;
                            profileActivity.F2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(sw8 sw8Var) {
        this.b = sw8Var;
    }
}
