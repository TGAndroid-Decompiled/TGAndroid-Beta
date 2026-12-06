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
public final class y04 extends LinearLayout {
    public final qm6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final f14 r;

    public y04(f14 f14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = f14Var;
        this.h = z;
        this.n = z2;
        this.a = new qm6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(t1f.b(i, 0, getChildCount() - 1));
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
        f14 f14Var = this.r;
        boolean z = f14Var.h;
        e14 e14Var = f14Var.G;
        for (Map.Entry entry : f14Var.H.entrySet()) {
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
        zm zmVar = f14Var.r;
        if (zmVar == null) {
            zmVar = new zm(350L, this, n63.h);
            f14Var.r = zmVar;
        }
        float f3 = 0.0f;
        if (f14Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = zmVar.e(false, f);
        int floor = (int) Math.floor(f14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(f14Var.K));
        float f4 = f14Var.K - floor;
        RectF rectF3 = this.e;
        ul.X1(f4, rectF, rectF2, rectF3);
        if (e14Var != null) {
            float f5 = f14Var.K;
            if (f14Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = f14Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float z2 = pvb.z(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = pvb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float M = ul.M(ul.T1(8.0f, 16.0f, f3));
        int k = f14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) pvb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, ul.O(16.0f), ul.O(16.0f), direction);
            paint.setColor(f14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (e14Var != null) {
            this.f.addCircle(ul.M(15.0f) + e14Var.getLeft(), (e14Var.getBottom() + e14Var.getTop()) / 2.0f, ul.M(15.0f), direction);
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
        qm6 qm6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        f14 f14Var = this.r;
        c14 c14Var = f14Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                qm6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != c14Var && !f14Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof c14;
                    Long l = null;
                    if (z2) {
                        c14 c14Var2 = (c14) childAt;
                        Long l2 = c14Var2.a;
                        if (l2 == null) {
                            k34 k34Var = c14Var2.w;
                            if (k34Var != null && (stickerSet = k34Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = c14Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = c14Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof e14) {
                        l = Long.valueOf(((e14) childAt).h);
                    }
                    if (f14Var.O && z2) {
                        c14 c14Var3 = (c14) childAt;
                        if (c14Var3.b) {
                            c14Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (an5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(n63.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) qm6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < ul.M(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(n63.h).start();
                        }
                        qm6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != f14Var.y || f14Var.W) && (childAt != f14Var.E || f14Var.b0)) {
                        paddingLeft = to9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (c14Var != null) {
                Long l3 = c14Var.a;
                if (getPaddingRight() + c14Var.getMeasuredWidth() + paddingLeft <= f14Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - c14Var.getMeasuredWidth();
                    c14Var.layout(paddingLeft, i5 - (c14Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (c14Var.getMeasuredHeight() / 2) + i5);
                } else {
                    c14Var.layout(paddingLeft, i5 - (c14Var.getMeasuredHeight() / 2), c14Var.getMeasuredWidth() + paddingLeft, (c14Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (qm6Var.f(l3.longValue()) != null && ((Integer) qm6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        c14Var.setTranslationX(((Integer) qm6Var.f(l3.longValue())).intValue() - paddingLeft);
                        c14Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    qm6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!f14Var.W ? 1 : 0)) - (!f14Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (ul.M(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!f14Var.W ? 1 : 0) + (!f14Var.b0 ? 1 : 0) + i8);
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
        c14 c14Var;
        c14 c14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        f14 f14Var = this.r;
        float f2 = 0.0f;
        if (!f14Var.W && (c14Var2 = f14Var.y) != null) {
            f = c14Var2.getAlpha() * ul.M(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!f14Var.b0 && (c14Var = f14Var.E) != null) {
            f2 = c14Var.getAlpha() * ul.M(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = ul.M(3.0f);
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
