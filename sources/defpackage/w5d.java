package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class w5d extends View {
    public v5d a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public z4c e;
    public boolean f;
    public rva h;
    public final io n;
    public final y5d r;

    public w5d(y5d y5dVar, Context context) {
        super(context);
        this.r = y5dVar;
        this.c = new RectF();
        this.n = new io(360L, this, m93.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v5d v5dVar = this.a;
        if (v5dVar != null && (i = this.r.K) != -1 && v5dVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        v5d v5dVar = this.a;
        y5d y5dVar = this.r;
        setMeasuredDimension(cn.M(y5dVar.r << 1) + v5dVar.a(y5dVar.c) + y5dVar.M, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
