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

    public w4(ui9 ui9Var) {
        this.b = ui9Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        px8 px8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 H = ((ui9) obj).H(i);
                if (H == null) {
                    return null;
                }
                return H.a;
            default:
                int[] iArr = {0, 0};
                sx8 sx8Var = (sx8) obj;
                ArrayList arrayList = sx8Var.a;
                sx8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(sx8Var);
                    sx8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(sx8Var, ((px8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((px8) arrayList.get(i3)).a == i) {
                            px8Var = (px8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        px8Var = null;
                    }
                }
                if (px8Var == null) {
                    return null;
                }
                RectF rectF = px8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(sx8Var, i);
                obtain2.setParent(sx8Var);
                obtain2.setPackageName(sx8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(px8Var.l.i());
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
                ((ui9) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 N = ((ui9) this.b).N(i);
                if (N == null) {
                    return null;
                }
                return N.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        px8 px8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ui9) obj).Q(i, i2, bundle);
            default:
                sx8 sx8Var = (sx8) obj;
                ArrayList arrayList = sx8Var.a;
                if (i == -1) {
                    return sx8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((px8) arrayList.get(i3)).a == i) {
                            px8Var = (px8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        px8Var = null;
                    }
                }
                if (px8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) sx8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(sx8Var.getContext().getPackageName());
                            obtain.setSource(sx8Var, i);
                            if (sx8Var.getParent() != null) {
                                sx8Var.getParent().requestSendAccessibilityEvent(sx8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        rx8 rx8Var = sx8Var.y;
                        if (rx8Var != null) {
                            ProfileActivity profileActivity = ((tx8) rx8Var).b;
                            RectF rectF = ProfileActivity.s7;
                            profileActivity.F2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(sx8 sx8Var) {
        this.b = sx8Var;
    }
}
