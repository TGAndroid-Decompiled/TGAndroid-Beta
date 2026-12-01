package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ync extends View {
    public xnc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public upb e;
    public boolean f;
    public qha h;
    public final lm n;
    public final aoc r;

    public ync(aoc aocVar, Context context) {
        super(context);
        this.r = aocVar;
        this.c = new RectF();
        this.n = new lm(360L, this, q53.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ync.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xnc xncVar = this.a;
        if (xncVar != null && (i = this.r.H) != -1 && xncVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xnc xncVar = this.a;
        aoc aocVar = this.r;
        setMeasuredDimension(gl.M(aocVar.r << 1) + xncVar.a(aocVar.c) + aocVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
