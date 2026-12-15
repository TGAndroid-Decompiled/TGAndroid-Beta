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

    public w4(yi9 yi9Var) {
        this.b = yi9Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        tx8 tx8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 H = ((yi9) obj).H(i);
                if (H == null) {
                    return null;
                }
                return H.a;
            default:
                int[] iArr = {0, 0};
                wx8 wx8Var = (wx8) obj;
                ArrayList arrayList = wx8Var.a;
                wx8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(wx8Var);
                    wx8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(wx8Var, ((tx8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((tx8) arrayList.get(i3)).a == i) {
                            tx8Var = (tx8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        tx8Var = null;
                    }
                }
                if (tx8Var == null) {
                    return null;
                }
                RectF rectF = tx8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(wx8Var, i);
                obtain2.setParent(wx8Var);
                obtain2.setPackageName(wx8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(tx8Var.l.i());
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
                ((yi9) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 N = ((yi9) this.b).N(i);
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
        tx8 tx8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((yi9) obj).Q(i, i2, bundle);
            default:
                wx8 wx8Var = (wx8) obj;
                ArrayList arrayList = wx8Var.a;
                if (i == -1) {
                    return wx8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((tx8) arrayList.get(i3)).a == i) {
                            tx8Var = (tx8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        tx8Var = null;
                    }
                }
                if (tx8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) wx8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(wx8Var.getContext().getPackageName());
                            obtain.setSource(wx8Var, i);
                            if (wx8Var.getParent() != null) {
                                wx8Var.getParent().requestSendAccessibilityEvent(wx8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        vx8 vx8Var = wx8Var.y;
                        if (vx8Var != null) {
                            ProfileActivity profileActivity = ((xx8) vx8Var).b;
                            RectF rectF = ProfileActivity.s7;
                            profileActivity.F2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(wx8 wx8Var) {
        this.b = wx8Var;
    }
}
