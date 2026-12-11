package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class zqc extends View {
    public yqc a;
    public int b;
    public final RectF c;
    public CharSequence d;
    public ysb e;
    public boolean f;
    public nka h;
    public final fn n;
    public final brc r;

    public zqc(brc brcVar, Context context) {
        super(context);
        this.r = brcVar;
        this.c = new RectF();
        this.n = new fn(360L, this, r63.h);
    }

    @Override
    public int getId() {
        return this.a.a;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yqc yqcVar = this.a;
        if (yqcVar != null && (i = this.r.H) != -1 && yqcVar.a == i) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yqc yqcVar = this.a;
        brc brcVar = this.r;
        setMeasuredDimension(am.M(brcVar.r << 1) + yqcVar.a(brcVar.c) + brcVar.J, View.MeasureSpec.getSize(i2));
    }

    public void setReordering(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        invalidate();
    }
}
