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
public class y4 extends AccessibilityNodeProvider {
    public final byte a = 1;
    public final Object b;

    public y4(tm6 tm6Var) {
        this.b = tm6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        au8 au8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x4 l = ((tm6) obj).l(i);
                if (l == null) {
                    return null;
                }
                return l.a;
            default:
                int[] iArr = {0, 0};
                du8 du8Var = (du8) obj;
                ArrayList arrayList = du8Var.a;
                du8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(du8Var);
                    du8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(du8Var, ((au8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((au8) arrayList.get(i3)).a == i) {
                            au8Var = (au8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        au8Var = null;
                    }
                }
                if (au8Var == null) {
                    return null;
                }
                RectF rectF = au8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(du8Var, i);
                obtain2.setParent(du8Var);
                obtain2.setPackageName(du8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(au8Var.l.i());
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
                ((tm6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                x4 z = ((tm6) this.b).z(i);
                if (z == null) {
                    return null;
                }
                return z.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        au8 au8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((tm6) obj).D(i, i2, bundle);
            default:
                du8 du8Var = (du8) obj;
                ArrayList arrayList = du8Var.a;
                if (i == -1) {
                    return du8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((au8) arrayList.get(i3)).a == i) {
                            au8Var = (au8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        au8Var = null;
                    }
                }
                if (au8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) du8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(du8Var.getContext().getPackageName());
                            obtain.setSource(du8Var, i);
                            if (du8Var.getParent() != null) {
                                du8Var.getParent().requestSendAccessibilityEvent(du8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        cu8 cu8Var = du8Var.y;
                        if (cu8Var != null) {
                            ProfileActivity profileActivity = ((eu8) cu8Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public y4(du8 du8Var) {
        this.b = du8Var;
    }
}
