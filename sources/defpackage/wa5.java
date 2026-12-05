package defpackage;

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class wa5 extends x89 {
    public final nd5 r;

    public wa5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = nd5Var;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        nd5 nd5Var = this.r;
        byte b = nd5Var.v3;
        if (b != 0 && b != 1) {
            z = false;
        } else {
            z = true;
        }
        accessibilityNodeInfo.setEnabled(z);
        if (nd5Var.v3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ag6.M0(2131742886, null)));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nd5 nd5Var = this.r;
        aa5 aa5Var = nd5Var.m4;
        ArrayList arrayList = nd5Var.O3;
        if (motionEvent.getAction() == 0 && nd5Var.v3 == 0 && nd5Var.P2 != null) {
            pl.f3(aa5Var, 300L);
            nd5Var.G3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (nd5Var.G3) {
                pl.r(aa5Var);
                nd5Var.G3 = false;
            } else if (nd5Var.H3) {
                pl.r(nd5Var.l4);
                nd5Var.C1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        nd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(nd5Var.N3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ne5) arrayList.get(i)).j(true);
                }
                nd5Var.H3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
