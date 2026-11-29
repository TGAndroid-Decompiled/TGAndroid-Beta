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

    public w4(rk6 rk6Var) {
        this.b = rk6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        mr8 mr8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 k = ((rk6) obj).k(i);
                if (k == null) {
                    return null;
                }
                return k.a;
            default:
                int[] iArr = {0, 0};
                pr8 pr8Var = (pr8) obj;
                ArrayList arrayList = pr8Var.a;
                pr8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(pr8Var);
                    pr8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(pr8Var, ((mr8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((mr8) arrayList.get(i3)).a == i) {
                            mr8Var = (mr8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        mr8Var = null;
                    }
                }
                if (mr8Var == null) {
                    return null;
                }
                RectF rectF = mr8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(pr8Var, i);
                obtain2.setParent(pr8Var);
                obtain2.setPackageName(pr8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(mr8Var.l.i());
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
                ((rk6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 l = ((rk6) this.b).l(i);
                if (l == null) {
                    return null;
                }
                return l.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        mr8 mr8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((rk6) obj).D(i, i2, bundle);
            default:
                pr8 pr8Var = (pr8) obj;
                ArrayList arrayList = pr8Var.a;
                if (i == -1) {
                    return pr8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((mr8) arrayList.get(i3)).a == i) {
                            mr8Var = (mr8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        mr8Var = null;
                    }
                }
                if (mr8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) pr8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(pr8Var.getContext().getPackageName());
                            obtain.setSource(pr8Var, i);
                            if (pr8Var.getParent() != null) {
                                pr8Var.getParent().requestSendAccessibilityEvent(pr8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        or8 or8Var = pr8Var.y;
                        if (or8Var != null) {
                            ProfileActivity profileActivity = ((qr8) or8Var).b;
                            RectF rectF = ProfileActivity.e7;
                            profileActivity.w2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(pr8 pr8Var) {
        this.b = pr8Var;
    }
}
