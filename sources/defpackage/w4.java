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

    public w4(oo6 oo6Var) {
        this.b = oo6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        yw8 yw8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 e0 = ((oo6) obj).e0(i);
                if (e0 == null) {
                    return null;
                }
                return e0.a;
            default:
                int[] iArr = {0, 0};
                bx8 bx8Var = (bx8) obj;
                ArrayList arrayList = bx8Var.a;
                bx8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(bx8Var);
                    bx8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(bx8Var, ((yw8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((yw8) arrayList.get(i3)).a == i) {
                            yw8Var = (yw8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        yw8Var = null;
                    }
                }
                if (yw8Var == null) {
                    return null;
                }
                RectF rectF = yw8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(bx8Var, i);
                obtain2.setParent(bx8Var);
                obtain2.setPackageName(bx8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(yw8Var.l.i());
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
                ((oo6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 p0 = ((oo6) this.b).p0(i);
                if (p0 == null) {
                    return null;
                }
                return p0.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        yw8 yw8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((oo6) obj).F0(i, i2, bundle);
            default:
                bx8 bx8Var = (bx8) obj;
                ArrayList arrayList = bx8Var.a;
                if (i == -1) {
                    return bx8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((yw8) arrayList.get(i3)).a == i) {
                            yw8Var = (yw8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        yw8Var = null;
                    }
                }
                if (yw8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) bx8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(bx8Var.getContext().getPackageName());
                            obtain.setSource(bx8Var, i);
                            if (bx8Var.getParent() != null) {
                                bx8Var.getParent().requestSendAccessibilityEvent(bx8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        ax8 ax8Var = bx8Var.y;
                        if (ax8Var != null) {
                            ProfileActivity profileActivity = ((cx8) ax8Var).b;
                            RectF rectF = ProfileActivity.s7;
                            profileActivity.E2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(bx8 bx8Var) {
        this.b = bx8Var;
    }
}
