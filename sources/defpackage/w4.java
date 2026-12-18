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

    public w4(uu6 uu6Var) {
        this.b = uu6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        o49 o49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 Y = ((uu6) obj).Y(i);
                if (Y == null) {
                    return null;
                }
                return Y.a;
            default:
                int[] iArr = {0, 0};
                r49 r49Var = (r49) obj;
                ArrayList arrayList = r49Var.a;
                r49Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(r49Var);
                    r49Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(r49Var, ((o49) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((o49) arrayList.get(i3)).a == i) {
                            o49Var = (o49) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        o49Var = null;
                    }
                }
                if (o49Var == null) {
                    return null;
                }
                RectF rectF = o49Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(r49Var, i);
                obtain2.setParent(r49Var);
                obtain2.setPackageName(r49Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(o49Var.l.i());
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
                ((uu6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 Z = ((uu6) this.b).Z(i);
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
        o49 o49Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((uu6) obj).e0(i, i2, bundle);
            default:
                r49 r49Var = (r49) obj;
                ArrayList arrayList = r49Var.a;
                if (i == -1) {
                    return r49Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((o49) arrayList.get(i3)).a == i) {
                            o49Var = (o49) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        o49Var = null;
                    }
                }
                if (o49Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) r49Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(r49Var.getContext().getPackageName());
                            obtain.setSource(r49Var, i);
                            if (r49Var.getParent() != null) {
                                r49Var.getParent().requestSendAccessibilityEvent(r49Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        q49 q49Var = r49Var.y;
                        if (q49Var != null) {
                            ProfileActivity profileActivity = ((s49) q49Var).b;
                            RectF rectF = ProfileActivity.v7;
                            profileActivity.M2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(r49 r49Var) {
        this.b = r49Var;
    }
}
