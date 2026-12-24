package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class xyc extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final yyc f;

    public xyc(yyc yycVar, Context context) {
        super(context);
        this.f = yycVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new sj((byte) 22));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yyc yycVar = this.f;
        c0d c0dVar = yycVar.r;
        c0d c0dVar2 = yycVar.s;
        c0dVar.setPivotX(c0dVar2.getMeasuredWidth());
        c0dVar.setPivotY(c0dVar2.getMeasuredHeight());
        c0dVar.setTranslationX((1.0f / getScaleX()) * (-bm.M(4.0f)) * yycVar.w);
        c0dVar.setTranslationY((1.0f / getScaleY()) * (-bm.M(4.0f)) * yycVar.w);
        c0dVar.setRoundCorners((1.0f / getScaleY()) * bm.M(8.0f) * yycVar.w);
        c0dVar.setScaleX(((1.0f - yycVar.w) * 0.6f) + 0.4f);
        c0dVar.setScaleY(((1.0f - yycVar.w) * 0.6f) + 0.4f);
        c0dVar.setAlpha(Math.min(1.0f, 1.0f - yycVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = bm.M(16.0f);
        this.c = bm.M(16.0f);
        this.d = bm.M(60.0f);
        this.e = bm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
