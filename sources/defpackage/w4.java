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

    public w4(cq6 cq6Var) {
        this.b = cq6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        kz8 kz8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 M = ((cq6) obj).M(i);
                if (M == null) {
                    return null;
                }
                return M.a;
            default:
                int[] iArr = {0, 0};
                nz8 nz8Var = (nz8) obj;
                ArrayList arrayList = nz8Var.a;
                nz8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(nz8Var);
                    nz8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(nz8Var, ((kz8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((kz8) arrayList.get(i3)).a == i) {
                            kz8Var = (kz8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        kz8Var = null;
                    }
                }
                if (kz8Var == null) {
                    return null;
                }
                RectF rectF = kz8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(nz8Var, i);
                obtain2.setParent(nz8Var);
                obtain2.setPackageName(nz8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(kz8Var.l.i());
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
                ((cq6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 O = ((cq6) this.b).O(i);
                if (O == null) {
                    return null;
                }
                return O.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        kz8 kz8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((cq6) obj).S(i, i2, bundle);
            default:
                nz8 nz8Var = (nz8) obj;
                ArrayList arrayList = nz8Var.a;
                if (i == -1) {
                    return nz8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((kz8) arrayList.get(i3)).a == i) {
                            kz8Var = (kz8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        kz8Var = null;
                    }
                }
                if (kz8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) nz8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(nz8Var.getContext().getPackageName());
                            obtain.setSource(nz8Var, i);
                            if (nz8Var.getParent() != null) {
                                nz8Var.getParent().requestSendAccessibilityEvent(nz8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        mz8 mz8Var = nz8Var.y;
                        if (mz8Var != null) {
                            ProfileActivity profileActivity = ((oz8) mz8Var).b;
                            RectF rectF = ProfileActivity.g7;
                            profileActivity.H2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(nz8 nz8Var) {
        this.b = nz8Var;
    }
}
