package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class y6d extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final z6d f;

    public y6d(z6d z6dVar, Context context) {
        super(context);
        this.f = z6dVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new tk((byte) 20));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z6d z6dVar = this.f;
        f8d f8dVar = z6dVar.r;
        f8d f8dVar2 = z6dVar.s;
        f8dVar.setPivotX(f8dVar2.getMeasuredWidth());
        f8dVar.setPivotY(f8dVar2.getMeasuredHeight());
        f8dVar.setTranslationX((1.0f / getScaleX()) * (-cn.M(4.0f)) * z6dVar.w);
        f8dVar.setTranslationY((1.0f / getScaleY()) * (-cn.M(4.0f)) * z6dVar.w);
        f8dVar.setRoundCorners((1.0f / getScaleY()) * cn.M(8.0f) * z6dVar.w);
        f8dVar.setScaleX(((1.0f - z6dVar.w) * 0.6f) + 0.4f);
        f8dVar.setScaleY(((1.0f - z6dVar.w) * 0.6f) + 0.4f);
        f8dVar.setAlpha(Math.min(1.0f, 1.0f - z6dVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = cn.M(16.0f);
        this.c = cn.M(16.0f);
        this.d = cn.M(60.0f);
        this.e = cn.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6d.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
