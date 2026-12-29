package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
public final class zlf extends FrameLayout {
    public static final int h = 0;
    public final float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final amf f;

    public zlf(amf amfVar, Context context) {
        super(context);
        this.f = amfVar;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        setOutlineProvider(new hk((byte) 25));
        setClipToOutline(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        amf amfVar = this.f;
        enf enfVar = amfVar.r;
        enf enfVar2 = amfVar.s;
        enfVar.setPivotX(enfVar2.getMeasuredWidth());
        enfVar.setPivotY(enfVar2.getMeasuredHeight());
        enfVar.setTranslationX((1.0f / getScaleX()) * (-nm.M(4.0f)) * amfVar.w);
        enfVar.setTranslationY((1.0f / getScaleY()) * (-nm.M(4.0f)) * amfVar.w);
        enfVar.setRoundCorners((1.0f / getScaleY()) * nm.M(8.0f) * amfVar.w);
        enfVar.setScaleX(((1.0f - amfVar.w) * 0.6f) + 0.4f);
        enfVar.setScaleY(((1.0f - amfVar.w) * 0.6f) + 0.4f);
        enfVar.setAlpha(Math.min(1.0f, 1.0f - amfVar.w));
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = nm.M(16.0f);
        this.c = nm.M(16.0f);
        this.d = nm.M(60.0f);
        this.e = nm.M(16.0f);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlf.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
