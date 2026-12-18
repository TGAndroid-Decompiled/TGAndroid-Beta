package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class z5d extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final a6d f;

    public z5d(a6d a6dVar, Context context) {
        super(context);
        this.f = a6dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tj((byte) 20));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a6d a6dVar = this.f;
        e7d e7dVar = a6dVar.r;
        e7d e7dVar2 = a6dVar.s;
        e7dVar.setPivotX(e7dVar2.getMeasuredWidth());
        e7dVar.setPivotY(e7dVar2.getMeasuredHeight());
        e7dVar.setTranslationX((1.0f / getScaleX()) * (-cm.M(4.0f)) * a6dVar.w);
        e7dVar.setTranslationY((1.0f / getScaleY()) * (-cm.M(4.0f)) * a6dVar.w);
        e7dVar.setRoundCorners((1.0f / getScaleY()) * cm.M(8.0f) * a6dVar.w);
        e7dVar.setScaleX(((1.0f - a6dVar.w) * 0.6f) + 0.4f);
        e7dVar.setScaleY(((1.0f - a6dVar.w) * 0.6f) + 0.4f);
        e7dVar.setAlpha(Math.min(1.0f, 1.0f - a6dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cm.M(16.0f);
        this.c = cm.M(16.0f);
        this.d = cm.M(60.0f);
        this.e = cm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5d.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
