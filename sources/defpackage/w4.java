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

    public w4(if9 if9Var) {
        this.b = if9Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        hu8 hu8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 G0 = ((if9) obj).G0(i);
                if (G0 == null) {
                    return null;
                }
                return G0.a;
            default:
                int[] iArr = {0, 0};
                ku8 ku8Var = (ku8) obj;
                ArrayList arrayList = ku8Var.a;
                ku8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(ku8Var);
                    ku8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(ku8Var, ((hu8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((hu8) arrayList.get(i3)).a == i) {
                            hu8Var = (hu8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        hu8Var = null;
                    }
                }
                if (hu8Var == null) {
                    return null;
                }
                RectF rectF = hu8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(ku8Var, i);
                obtain2.setParent(ku8Var);
                obtain2.setPackageName(ku8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(hu8Var.l.i());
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
                ((if9) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 H0 = ((if9) this.b).H0(i);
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
        hu8 hu8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((if9) obj).M0(i, i2, bundle);
            default:
                ku8 ku8Var = (ku8) obj;
                ArrayList arrayList = ku8Var.a;
                if (i == -1) {
                    return ku8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((hu8) arrayList.get(i3)).a == i) {
                            hu8Var = (hu8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        hu8Var = null;
                    }
                }
                if (hu8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) ku8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(ku8Var.getContext().getPackageName());
                            obtain.setSource(ku8Var, i);
                            if (ku8Var.getParent() != null) {
                                ku8Var.getParent().requestSendAccessibilityEvent(ku8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        ju8 ju8Var = ku8Var.y;
                        if (ju8Var != null) {
                            ProfileActivity profileActivity = ((lu8) ju8Var).b;
                            RectF rectF = ProfileActivity.a7;
                            profileActivity.u2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(ku8 ku8Var) {
        this.b = ku8Var;
    }
}
