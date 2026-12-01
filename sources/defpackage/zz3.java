package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zz3 extends LinearLayout {
    public final gl6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final g04 r;

    public zz3(g04 g04Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = g04Var;
        this.h = z;
        this.n = z2;
        this.a = new gl6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(aze.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        g04 g04Var = this.r;
        boolean z = g04Var.h;
        f04 f04Var = g04Var.G;
        for (Map.Entry entry : g04Var.H.entrySet()) {
            View view = (View) entry.getKey();
            if (view != null) {
                Rect rect = (Rect) entry.getValue();
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.scale(view.getScaleX(), view.getScaleY(), rect.width() / 2.0f, rect.height() / 2.0f);
                view.draw(canvas);
                canvas.restore();
            }
        }
        lm lmVar = g04Var.r;
        if (lmVar == null) {
            lmVar = new lm(350L, this, q53.h);
            g04Var.r = lmVar;
        }
        float f3 = 0.0f;
        if (g04Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = lmVar.e(false, f);
        int floor = (int) Math.floor(g04Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(g04Var.K));
        float f4 = g04Var.K - floor;
        RectF rectF3 = this.e;
        gl.W1(f4, rectF, rectF2, rectF3);
        if (f04Var != null) {
            float f5 = g04Var.K;
            if (g04Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = g04Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float A = nsb.A(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = nsb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = gl.M(gl.S1(8.0f, 16.0f, f3));
        int k = g04Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) nsb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            M = rectF3.height() / 2.0f;
            f2 = height;
        } else {
            f2 = M;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f2, M, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, gl.O(16.0f), gl.O(16.0f), direction);
            paint.setColor(g04Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (f04Var != null) {
            this.f.addCircle(gl.M(15.0f) + f04Var.getLeft(), (f04Var.getBottom() + f04Var.getTop()) / 2.0f, gl.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r.G) {
            canvas.save();
            canvas.clipPath(this.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gl6 gl6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        g04 g04Var = this.r;
        d04 d04Var = g04Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                gl6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != d04Var && !g04Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof d04;
                    Long l = null;
                    if (z2) {
                        d04 d04Var2 = (d04) childAt;
                        Long l2 = d04Var2.a;
                        if (l2 == null) {
                            l24 l24Var = d04Var2.w;
                            if (l24Var != null && (stickerSet = l24Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = d04Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = d04Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof f04) {
                        l = Long.valueOf(((f04) childAt).h);
                    }
                    if (g04Var.O && z2) {
                        d04 d04Var3 = (d04) childAt;
                        if (d04Var3.b) {
                            d04Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (sl5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(q53.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) gl6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < gl.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(q53.h).start();
                        }
                        gl6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != g04Var.y || g04Var.W) && (childAt != g04Var.E || g04Var.b0)) {
                        paddingLeft = mm9.v(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (d04Var != null) {
                Long l3 = d04Var.a;
                if (getPaddingRight() + d04Var.getMeasuredWidth() + paddingLeft <= g04Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - d04Var.getMeasuredWidth();
                    d04Var.layout(paddingLeft, i5 - (d04Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (d04Var.getMeasuredHeight() / 2) + i5);
                } else {
                    d04Var.layout(paddingLeft, i5 - (d04Var.getMeasuredHeight() / 2), d04Var.getMeasuredWidth() + paddingLeft, (d04Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (gl6Var.f(l3.longValue()) != null && ((Integer) gl6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        d04Var.setTranslationX(((Integer) gl6Var.f(l3.longValue())).intValue() - paddingLeft);
                        d04Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    gl6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!g04Var.W ? 1 : 0)) - (!g04Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (gl.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!g04Var.W ? 1 : 0) + (!g04Var.b0 ? 1 : 0) + i8);
            if (childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                paddingLeft3 = childAt2.getMeasuredWidth() + paddingLeft2 + paddingLeft3;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        d04 d04Var;
        d04 d04Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        g04 g04Var = this.r;
        float f2 = 0.0f;
        if (!g04Var.W && (d04Var2 = g04Var.y) != null) {
            f = d04Var2.getAlpha() * gl.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!g04Var.b0 && (d04Var = g04Var.E) != null) {
            f2 = d04Var.getAlpha() * gl.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = gl.M(3.0f);
                } else {
                    i3 = 0;
                }
                i5 = measuredWidth + i3 + i5;
            }
        }
        if (!this.h) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(Math.max(i5, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        }
    }
}
