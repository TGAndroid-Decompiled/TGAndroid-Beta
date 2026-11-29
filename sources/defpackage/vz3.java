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
public final class vz3 extends LinearLayout {
    public final zj6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final boolean h;
    public final boolean n;
    public final c04 r;

    public vz3(c04 c04Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = c04Var;
        this.h = z;
        this.n = z2;
        this.a = new zj6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(owe.b(i, 0, getChildCount() - 1));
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
        c04 c04Var = this.r;
        boolean z = c04Var.h;
        b04 b04Var = c04Var.G;
        for (Map.Entry entry : c04Var.H.entrySet()) {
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
        mn mnVar = c04Var.r;
        if (mnVar == null) {
            mnVar = new mn(350L, this, r53.h);
            c04Var.r = mnVar;
        }
        float f3 = 0.0f;
        if (c04Var.n) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        float e = mnVar.e(false, f);
        int floor = (int) Math.floor(c04Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, (int) Math.ceil(c04Var.K));
        float f4 = c04Var.K - floor;
        RectF rectF3 = this.e;
        hm.X1(rectF, rectF2, f4, rectF3);
        if (b04Var != null) {
            float f5 = c04Var.K;
            if (c04Var.E != null) {
                i = 1;
            }
            f3 = 1.0f - Utilities.l(Math.abs(f5 - (i + 1)));
        }
        float f6 = c04Var.L;
        float f7 = (1.0f - f6) * 4.0f * f6;
        float z2 = yqb.z(f7, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = yqb.B(f7, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - B, rectF3.centerX() + z2, rectF3.centerY() + B);
        float L = hm.L(hm.R1(8.0f, 16.0f, f3));
        int k = c04Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) yqb.B(f3, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            L = rectF3.height() / 2.0f;
            f2 = height;
        } else {
            f2 = L;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f2, L, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, hm.N(16.0f), hm.N(16.0f), direction);
            paint.setColor(c04Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (b04Var != null) {
            this.f.addCircle(hm.L(15.0f) + b04Var.getLeft(), (b04Var.getBottom() + b04Var.getTop()) / 2.0f, hm.L(15.0f), direction);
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
        zj6 zj6Var;
        long j;
        TLRPC.StickerSet stickerSet;
        c04 c04Var = this.r;
        zz3 zz3Var = c04Var.F;
        int i5 = (i4 - i2) / 2;
        if (this.h) {
            int paddingLeft = getPaddingLeft();
            int i6 = 0;
            while (true) {
                int childCount = getChildCount();
                zj6Var = this.a;
                if (i6 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i6);
                if (childAt != zz3Var && !c04Var.H.containsKey(childAt) && childAt != null) {
                    childAt.layout(paddingLeft, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft, (childAt.getMeasuredHeight() / 2) + i5);
                    boolean z2 = childAt instanceof zz3;
                    Long l = null;
                    if (z2) {
                        zz3 zz3Var2 = (zz3) childAt;
                        Long l2 = zz3Var2.a;
                        if (l2 == null) {
                            h24 h24Var = zz3Var2.w;
                            if (h24Var != null && (stickerSet = h24Var.b) != null) {
                                l = Long.valueOf(stickerSet.id);
                            } else {
                                l2 = zz3Var2.r;
                                if (l2 == null) {
                                    TLRPC.Document document = zz3Var2.s;
                                    if (document != null) {
                                        l = Long.valueOf(document.id);
                                    }
                                }
                            }
                        }
                        l = l2;
                    } else if (childAt instanceof b04) {
                        l = Long.valueOf(((b04) childAt).h);
                    }
                    if (c04Var.O && z2) {
                        zz3 zz3Var3 = (zz3) childAt;
                        if (zz3Var3.b) {
                            zz3Var3.b = false;
                            childAt.setScaleX(0.0f);
                            childAt.setScaleY(0.0f);
                            childAt.setAlpha(0.0f);
                            ViewPropertyAnimator alpha = childAt.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f);
                            if (lk5.d()) {
                                j = 0;
                            } else {
                                j = 200;
                            }
                            alpha.setDuration(j).setInterpolator(r53.h).start();
                        }
                    }
                    if (l != null) {
                        Integer num = (Integer) zj6Var.f(l.longValue());
                        if (num != null && num.intValue() != paddingLeft && Math.abs(num.intValue() - paddingLeft) < hm.L(45.0f)) {
                            childAt.setTranslationX(num.intValue() - paddingLeft);
                            childAt.animate().translationX(0.0f).setDuration(250L).setInterpolator(r53.h).start();
                        }
                        zj6Var.k(l.longValue(), Integer.valueOf(paddingLeft));
                    }
                    if ((childAt != c04Var.y || c04Var.W) && (childAt != c04Var.E || c04Var.b0)) {
                        paddingLeft = mk9.w(3.0f, childAt.getMeasuredWidth(), paddingLeft);
                    }
                }
                i6++;
            }
            if (zz3Var != null) {
                Long l3 = zz3Var.a;
                if (getPaddingRight() + zz3Var.getMeasuredWidth() + paddingLeft <= c04Var.getMeasuredWidth()) {
                    int i7 = i3 - i;
                    paddingLeft = (i7 - getPaddingRight()) - zz3Var.getMeasuredWidth();
                    zz3Var.layout(paddingLeft, i5 - (zz3Var.getMeasuredHeight() / 2), i7 - getPaddingRight(), (zz3Var.getMeasuredHeight() / 2) + i5);
                } else {
                    zz3Var.layout(paddingLeft, i5 - (zz3Var.getMeasuredHeight() / 2), zz3Var.getMeasuredWidth() + paddingLeft, (zz3Var.getMeasuredHeight() / 2) + i5);
                }
                if (l3 != null) {
                    if (zj6Var.f(l3.longValue()) != null && ((Integer) zj6Var.f(l3.longValue())).intValue() != paddingLeft) {
                        zz3Var.setTranslationX(((Integer) zj6Var.f(l3.longValue())).intValue() - paddingLeft);
                        zz3Var.animate().translationX(0.0f).setDuration(350L).start();
                    }
                    zj6Var.k(l3.longValue(), Integer.valueOf(paddingLeft));
                    return;
                }
                return;
            }
            return;
        }
        int childCount2 = (getChildCount() - (!c04Var.W ? 1 : 0)) - (!c04Var.b0 ? 1 : 0);
        int paddingLeft2 = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (hm.L(30.0f) * childCount2)) / Math.max(1, childCount2 - 1));
        int paddingLeft3 = getPaddingLeft();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt((!c04Var.W ? 1 : 0) + (!c04Var.b0 ? 1 : 0) + i8);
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
        zz3 zz3Var;
        zz3 zz3Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        c04 c04Var = this.r;
        float f2 = 0.0f;
        if (!c04Var.W && (zz3Var2 = c04Var.y) != null) {
            f = zz3Var2.getAlpha() * hm.L(33.0f);
        } else {
            f = 0.0f;
        }
        int i4 = paddingRight - ((int) f);
        if (!c04Var.b0 && (zz3Var = c04Var.E) != null) {
            f2 = zz3Var.getAlpha() * hm.L(33.0f);
        }
        int i5 = i4 - ((int) f2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i6 + 1 < getChildCount()) {
                    i3 = hm.L(3.0f);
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
