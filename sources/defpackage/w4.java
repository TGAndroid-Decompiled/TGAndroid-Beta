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

    public w4(bw6 bw6Var) {
        this.b = bw6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        d59 d59Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 Y = ((bw6) obj).Y(i);
                if (Y == null) {
                    return null;
                }
                return Y.a;
            default:
                int[] iArr = {0, 0};
                g59 g59Var = (g59) obj;
                ArrayList arrayList = g59Var.a;
                g59Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(g59Var);
                    g59Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(g59Var, ((d59) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((d59) arrayList.get(i3)).a == i) {
                            d59Var = (d59) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        d59Var = null;
                    }
                }
                if (d59Var == null) {
                    return null;
                }
                RectF rectF = d59Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(g59Var, i);
                obtain2.setParent(g59Var);
                obtain2.setPackageName(g59Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(d59Var.l.i());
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
                ((bw6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 Z = ((bw6) this.b).Z(i);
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
        d59 d59Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((bw6) obj).c0(i, i2, bundle);
            default:
                g59 g59Var = (g59) obj;
                ArrayList arrayList = g59Var.a;
                if (i == -1) {
                    return g59Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((d59) arrayList.get(i3)).a == i) {
                            d59Var = (d59) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        d59Var = null;
                    }
                }
                if (d59Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) g59Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(g59Var.getContext().getPackageName());
                            obtain.setSource(g59Var, i);
                            if (g59Var.getParent() != null) {
                                g59Var.getParent().requestSendAccessibilityEvent(g59Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        f59 f59Var = g59Var.y;
                        if (f59Var != null) {
                            ProfileActivity profileActivity = ((h59) f59Var).b;
                            RectF rectF = ProfileActivity.o7;
                            profileActivity.Q2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(g59 g59Var) {
        this.b = g59Var;
    }
}
