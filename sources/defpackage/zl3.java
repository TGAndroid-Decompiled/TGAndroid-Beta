package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zl3 extends FrameLayout {
    public final byte a = 5;
    public Object b;
    public boolean c;
    public final Object d;

    public zl3(Context context) {
        super(context);
        LinearLayout i = nu9.i(context, 1);
        addView(i, o6f.e(-2, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        i.addView(mf0Var, o6f.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(wi6.M0(2131748491, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        i.addView(textView, o6f.t(-2, -2, 1, 0, 8, 0, 0));
        l61 l61Var = new l61(null, context, true);
        this.d = l61Var;
        l61Var.i(wi6.M0(2131748490, null), false, true);
        i.addView(l61Var, o6f.t((int) ((l61Var.d.e() + bm.M(24.0f)) / bm.p), 38, 1, 0, 18, 0, 0));
        l61Var.setOnClickListener(new f20((byte) 1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-16777216, -11184811}));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.b;
                if (this.c) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(bm.M(1.33f));
                    paint.setColor(((om3) obj).getThemedColor(p0c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(bm.M(1.33f));
                    paint2.setColor(((qq6) obj).getThemedColor(p0c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                aba abaVar = (aba) obj;
                if (!this.c && abaVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (abaVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        switch (this.a) {
            case 1:
                boolean z2 = this.c;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.d;
                if (view instanceof TextView) {
                    boolean drawChild = super.drawChild(canvas, view, j);
                    float f = limitPreviewView.a;
                    boolean z3 = false;
                    if (f != 0.0f && f <= 1.0f && z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (f == 1.0f && !z2) {
                        z3 = true;
                    }
                    if ((z || z3) && limitPreviewView.e()) {
                        canvas.saveLayer(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (Paint) this.b, 31);
                        xa6 xa6Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((sp0) ((mh0) xa6Var).b).w0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                        canvas.restore();
                        invalidate();
                        return drawChild;
                    }
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        switch (this.a) {
            case 4:
                RectF rectF = (RectF) this.b;
                int M = bm.M(13.0f);
                it8 it8Var = (it8) this.d;
                Drawable drawable = it8Var.j1;
                int i2 = (it8Var.u1 - it8Var.r0) - M;
                if (it8Var.z0 == 1) {
                    i2 = (int) (it8Var.h1.getTranslationY() + i2);
                }
                int M2 = bm.M(20.0f) + i2;
                int M3 = bm.M(15.0f) + getMeasuredHeight();
                int i3 = it8Var.r0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = bm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - it8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = bm.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    p0c.q0.setColor(p0c.v0(null, p0c.b5, false));
                    rectF.set(it8Var.s0, it8Var.r0 + i, getMeasuredWidth() - it8Var.s0, bm.M(24.0f) + it8Var.r0 + i);
                    canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, p0c.q0);
                }
                if (f != 0.0f) {
                    int M5 = bm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, bm.M(4.0f) + i6);
                    int v0 = p0c.v0(null, p0c.rj, false);
                    int alpha = Color.alpha(v0);
                    p0c.q0.setColor(v0);
                    p0c.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
                }
                int v02 = p0c.v0(null, p0c.b5, false);
                p0c.q0.setColor(Color.argb((int) (it8Var.l1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(it8Var.s0, 0.0f, getMeasuredWidth() - it8Var.s0, bm.m, p0c.q0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                it8 it8Var = (it8) this.d;
                if (motionEvent.getAction() == 0 && it8Var.u1 != 0) {
                    if (motionEvent.getY() < bm.M(12.0f) + it8Var.u1 && it8Var.l1.getAlpha() == 0.0f) {
                        it8Var.dismiss();
                        return true;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((it8) this.d).C0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        switch (this.a) {
            case 4:
                int size = View.MeasureSpec.getSize(i2);
                it8 it8Var = (it8) this.d;
                an anVar = it8Var.t1;
                et8 et8Var = it8Var.i1;
                ct8 ct8Var = it8Var.h1;
                if (!it8Var.V) {
                    this.c = true;
                    int i4 = it8Var.s0;
                    setPadding(i4, bm.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) ct8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) it8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = bm.M(15.0f) + it8Var.r0 + bm.m;
                int R = et8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        anVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (it8Var.s0 << 1)), 1073741824), i2);
                        M = anVar.getMeasuredHeight();
                    } else {
                        M = ((et8Var.M(i5) - 1) * bm.M(50.0f)) + bm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = bm.M(8.0f) + i3;
                if (ct8Var.getPaddingTop() != M3) {
                    this.c = true;
                    ct8Var.setPinnedSectionOffsetY(-M3);
                    ct8Var.setPadding(0, M3, 0, bm.n);
                    this.c = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (!((it8) this.d).I && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 0 && !this.c) {
                    ((mf0) this.b).setImageDrawable(new cd9(2131624320, bm.M(130.0f), bm.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public zl3(it8 it8Var, Context context) {
        super(context);
        this.d = it8Var;
        this.c = false;
        this.b = new RectF();
    }

    public zl3(qq6 qq6Var, Activity activity, boolean z) {
        super(activity);
        this.d = qq6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public zl3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public zl3(aba abaVar, Context context, boolean z) {
        super(context);
        this.d = abaVar;
        this.c = z;
    }

    public zl3(om3 om3Var, Activity activity, boolean z) {
        super(activity);
        this.d = om3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
