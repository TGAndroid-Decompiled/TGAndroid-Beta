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
public final class wk3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public wk3(Context context) {
        super(context);
        LinearLayout j = dd8.j(context, 1);
        addView(j, g2i.e(-2, -2, 17));
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        j.addView(wf0Var, g2i.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(rf6.M0(2131748458, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        j.addView(textView, g2i.t(-2, -2, 1, 0, 8, 0, 0));
        k61 k61Var = new k61(null, context, true);
        this.d = k61Var;
        k61Var.i(rf6.M0(2131748457, null), false, true);
        j.addView(k61Var, g2i.t((int) ((k61Var.d.e() + pm.M(24.0f)) / pm.p), 38, 1, 0, 18, 0, 0));
        k61Var.setOnClickListener(new u20((byte) 1));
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
                    paint.setStrokeWidth(pm.M(1.33f));
                    paint.setColor(((jl3) obj).getThemedColor(ave.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(pm.M(1.33f));
                    paint2.setColor(((hn6) obj).getThemedColor(ave.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                h4a h4aVar = (h4a) obj;
                if (!this.c && h4aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, pm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (h4aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        i76 i76Var = limitPreviewView.i0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((zp0) ((uf0) i76Var).b).C0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = pm.M(13.0f);
                do8 do8Var = (do8) this.d;
                Drawable drawable = do8Var.m1;
                int i2 = (do8Var.x1 - do8Var.u0) - M;
                if (do8Var.C0 == 1) {
                    i2 = (int) (do8Var.k1.getTranslationY() + i2);
                }
                int M2 = pm.M(20.0f) + i2;
                int M3 = pm.M(15.0f) + getMeasuredHeight();
                int i3 = do8Var.u0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = pm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - do8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = pm.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    ave.q0.setColor(ave.v0(null, ave.b5, false));
                    rectF.set(do8Var.v0, do8Var.u0 + i, getMeasuredWidth() - do8Var.v0, pm.M(24.0f) + do8Var.u0 + i);
                    canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
                }
                if (f != 0.0f) {
                    int M5 = pm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, pm.M(4.0f) + i6);
                    int v0 = ave.v0(null, ave.rj, false);
                    int alpha = Color.alpha(v0);
                    ave.q0.setColor(v0);
                    ave.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
                }
                int v02 = ave.v0(null, ave.b5, false);
                ave.q0.setColor(Color.argb((int) (do8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(do8Var.v0, 0.0f, getMeasuredWidth() - do8Var.v0, pm.m, ave.q0);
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
                do8 do8Var = (do8) this.d;
                if (motionEvent.getAction() == 0 && do8Var.x1 != 0) {
                    if (motionEvent.getY() < pm.M(12.0f) + do8Var.x1 && do8Var.o1.getAlpha() == 0.0f) {
                        do8Var.dismiss();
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
                ((do8) this.d).B0();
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
                do8 do8Var = (do8) this.d;
                on onVar = do8Var.w1;
                zn8 zn8Var = do8Var.l1;
                xn8 xn8Var = do8Var.k1;
                if (!do8Var.Y) {
                    this.c = true;
                    int i4 = do8Var.v0;
                    setPadding(i4, pm.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) xn8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) do8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = pm.M(15.0f) + do8Var.u0 + pm.m;
                int R = zn8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        onVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (do8Var.v0 << 1)), 1073741824), i2);
                        M = onVar.getMeasuredHeight();
                    } else {
                        M = ((zn8Var.M(i5) - 1) * pm.M(50.0f)) + pm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = pm.M(8.0f) + i3;
                if (xn8Var.getPaddingTop() != M3) {
                    this.c = true;
                    xn8Var.setPinnedSectionOffsetY(-M3);
                    xn8Var.setPadding(0, M3, 0, pm.n);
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
                if (!((do8) this.d).L && super.onTouchEvent(motionEvent)) {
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
                    ((wf0) this.b).setImageDrawable(new a79(2131624333, pm.M(130.0f), pm.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public wk3(do8 do8Var, Context context) {
        super(context);
        this.d = do8Var;
        this.c = false;
        this.b = new RectF();
    }

    public wk3(hn6 hn6Var, Activity activity, boolean z) {
        super(activity);
        this.d = hn6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public wk3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public wk3(h4a h4aVar, Context context, boolean z) {
        super(context);
        this.d = h4aVar;
        this.c = z;
    }

    public wk3(jl3 jl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = jl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
