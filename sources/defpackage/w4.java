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

    public w4(wj6 wj6Var) {
        this.b = wj6Var;
    }

    @Override
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        dr8 dr8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v4 m = ((wj6) obj).m(i);
                if (m == null) {
                    return null;
                }
                return m.a;
            default:
                int[] iArr = {0, 0};
                gr8 gr8Var = (gr8) obj;
                ArrayList arrayList = gr8Var.a;
                gr8Var.getLocationOnScreen(iArr);
                if (i == -1) {
                    AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(gr8Var);
                    gr8Var.onInitializeAccessibilityNodeInfo(obtain);
                    obtain.setEnabled(true);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        obtain.addChild(gr8Var, ((dr8) arrayList.get(i2)).a);
                    }
                    return obtain;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((dr8) arrayList.get(i3)).a == i) {
                            dr8Var = (dr8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        dr8Var = null;
                    }
                }
                if (dr8Var == null) {
                    return null;
                }
                RectF rectF = dr8Var.d;
                if (rectF.isEmpty()) {
                    return null;
                }
                AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain();
                obtain2.setSource(gr8Var, i);
                obtain2.setParent(gr8Var);
                obtain2.setPackageName(gr8Var.getContext().getPackageName());
                obtain2.addAction(16);
                obtain2.addAction(64);
                obtain2.setClickable(true);
                obtain2.setFocusable(true);
                obtain2.setEnabled(true);
                obtain2.setVisibleToUser(true);
                obtain2.setClassName(Button.class.getName());
                obtain2.setText(dr8Var.l.i());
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
                ((wj6) this.b).getClass();
                return null;
            default:
                return super.findAccessibilityNodeInfosByText(str, i);
        }
    }

    @Override
    public final AccessibilityNodeInfo findFocus(int i) {
        switch (this.a) {
            case 0:
                v4 p = ((wj6) this.b).p(i);
                if (p == null) {
                    return null;
                }
                return p.a;
            default:
                return super.findFocus(i);
        }
    }

    @Override
    public final boolean performAction(int i, int i2, Bundle bundle) {
        dr8 dr8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((wj6) obj).E(i, i2, bundle);
            default:
                gr8 gr8Var = (gr8) obj;
                ArrayList arrayList = gr8Var.a;
                if (i == -1) {
                    return gr8Var.performAccessibilityAction(i2, bundle);
                }
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        if (((dr8) arrayList.get(i3)).a == i) {
                            dr8Var = (dr8) arrayList.get(i3);
                        } else {
                            i3++;
                        }
                    } else {
                        dr8Var = null;
                    }
                }
                if (dr8Var != null) {
                    if (i2 == 64) {
                        if (((AccessibilityManager) gr8Var.getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
                            AccessibilityEvent obtain = AccessibilityEvent.obtain(32768);
                            obtain.setPackageName(gr8Var.getContext().getPackageName());
                            obtain.setSource(gr8Var, i);
                            if (gr8Var.getParent() != null) {
                                gr8Var.getParent().requestSendAccessibilityEvent(gr8Var, obtain);
                            }
                        }
                    } else if (i2 == 16) {
                        fr8 fr8Var = gr8Var.y;
                        if (fr8Var != null) {
                            ProfileActivity profileActivity = ((hr8) fr8Var).b;
                            RectF rectF = ProfileActivity.Z6;
                            profileActivity.t2(0.0f, 0.0f, i);
                        }
                    }
                    return true;
                }
                return false;
        }
    }

    public w4(gr8 gr8Var) {
        this.b = gr8Var;
    }
}
