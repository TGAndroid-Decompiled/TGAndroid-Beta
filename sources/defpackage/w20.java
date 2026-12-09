package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class w20 extends la9 {
    public final q30 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final float y;

    public w20(q30 q30Var, Activity activity, float f) {
        super(activity);
        this.E = q30Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
