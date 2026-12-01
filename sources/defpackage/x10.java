package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class x10 extends w69 {
    public final w10 E;
    public final w10 F;
    public long G;
    public final float H;
    public final s20 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public x10(s20 s20Var, Activity activity, float f) {
        super(activity);
        this.I = s20Var;
        this.H = f;
        this.w = 0;
        this.E = new w10(this, (byte) 0);
        this.F = new w10(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x10.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
