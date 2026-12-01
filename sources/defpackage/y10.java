package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class y10 extends u69 {
    public final s20 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final float y;

    public y10(s20 s20Var, Activity activity, float f) {
        super(activity);
        this.E = s20Var;
        this.y = f;
        this.x = new p1(this, (byte) 4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y10.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
