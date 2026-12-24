package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
@Deprecated
public class UndoView extends FrameLayout implements h0c {
    public static final int j0 = 0;
    public final TextPaint E;
    public final Paint F;
    public final RectF G;
    public long H;
    public int I;
    public String J;
    public int K;
    public int L;
    public ArrayList M;
    public Runnable N;
    public Runnable O;
    public long P;
    public float Q;
    public boolean R;
    public final boolean S;
    public CharSequence T;
    public int U;
    public final ShapeDrawable V;
    public final k0c W;
    public byte a;
    public boolean a0;
    public final dg1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final fd9 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final mf0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, k0c k0cVar) {
        super(context);
        this.a = (byte) 0;
        this.y = znc.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = bm.M(8.0f);
        this.h0 = 1.0f;
        this.W = k0cVar;
        this.s = eVar;
        this.S = z;
        dg1 dg1Var = new dg1(this, context, k0cVar);
        this.b = dg1Var;
        dg1Var.setTextSize(1, 15.0f);
        int i = p0c.qj;
        r1c.X(dg1Var, i, k0cVar);
        int i2 = p0c.pj;
        r1c.G(dg1Var, i2, k0cVar);
        dg1Var.setMovementMethod(new bmc(this));
        addView(dg1Var, o6f.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        r1c.X(textView, i, k0cVar);
        r1c.G(textView, i2, k0cVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new xl((byte) 0));
        addView(textView, o6f.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = p0c.oj;
        i(i3, "info1", true);
        i(i3, "info2", true);
        i(i, "luc12", false);
        i(i, "luc11", false);
        i(i, "luc10", false);
        i(i, "luc9", false);
        i(i, "luc8", false);
        i(i, "luc7", false);
        i(i, "luc6", false);
        i(i, "luc5", false);
        i(i, "luc4", false);
        i(i, "luc3", false);
        i(i, "luc2", false);
        i(i, "luc1", false);
        i(i, "Oval", false);
        addView((View) imageView, o6f.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.setRoundRadius(bm.M(15.0f));
        addView(mf0Var, o6f.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(p0c.W(p0c.u0(i2, k0cVar) & 587202559, bm.M(2.0f), bm.M(2.0f)));
        addView(linearLayout, o6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new zlc(this, (byte) 0));
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setImageResource(2131231006);
        r1c.s(imageView2, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, o6f.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        xu2.r(textView2, 1, 14.0f);
        vu8.y(textView2, i2, k0cVar, null, 2131743362);
        linearLayout.addView(textView2, o6f.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(bm.M(15.0f), bm.M(15.0f), bm.M(33.0f), bm.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(p0c.u0(i, k0cVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        textPaint.setColor(p0c.u0(i, k0cVar));
        setWillNotDraw(false);
        this.V = p0c.Z(bm.M(10.0f), p0c.u0(i3, k0cVar));
        setOnTouchListener(new s52((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 != 11 && i2 != 24 && i2 != 6 && i2 != 3 && i2 != 5 && i2 != 13 && i2 != 14 && i2 != 74) {
            if ((i2 != 7 || !pk7.u1(this.y).I0.isEmpty()) && (i = this.L) != 83 && i != 85) {
                if (i != 88 || (obj = this.x) == null || ((Integer) obj).intValue() <= 0) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public void d(int i, boolean z) {
        boolean z2;
        if (getVisibility() == 0 && this.R) {
            this.w = null;
            this.x = null;
            this.R = false;
            Runnable runnable = this.N;
            if (runnable != null) {
                if (z) {
                    runnable.run();
                }
                this.N = null;
            }
            Runnable runnable2 = this.O;
            if (runnable2 != null) {
                if (!z) {
                    runnable2.run();
                }
                this.O = null;
            }
            int i2 = this.L;
            if (i2 == 0 || i2 == 1 || i2 == 95 || i2 == 26 || i2 == 27) {
                for (int i3 = 0; i3 < this.M.size(); i3++) {
                    long longValue = ((Long) this.M.get(i3)).longValue();
                    pk7 u1 = pk7.u1(this.y);
                    int i4 = this.L;
                    if (i4 != 0 && i4 != 26) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    TLRPC.Dialog dialog = (TLRPC.Dialog) u1.T.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            u1.x0.l(longValue);
                        } else {
                            u1.w0.l(longValue);
                            if (!z) {
                                u1.y.add(dialog);
                                u1.k5(null);
                            }
                        }
                        if (!z) {
                            u1.getNotificationCenter().k(xw7.r, Boolean.TRUE);
                        }
                    }
                    g(this.L, longValue);
                }
            }
            float f = 1.0f;
            boolean z3 = this.S;
            if (i != 0) {
                AnimatorSet animatorSet = new AnimatorSet();
                if (i == 1) {
                    if (z3) {
                        f = -1.0f;
                    }
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", f * (this.e0 + this.r)));
                    animatorSet.setDuration(250L);
                } else {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 0.8f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.8f), ObjectAnimator.ofFloat(this, View.ALPHA, 0.0f));
                    animatorSet.setDuration(180L);
                }
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.addListener(new eeb(this, (byte) 20));
                animatorSet.start();
                return;
            }
            if (z3) {
                f = -1.0f;
            }
            setEnterOffset(f * (this.e0 + this.r));
            setVisibility(4);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.Q != 0.0f) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.i0) + bm.M(9.0f);
            if (measuredHeight > 0.0f) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                super.dispatchDraw(canvas);
            }
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    public final boolean e() {
        int i = this.L;
        if (i != 12 && i != 15 && i != 24 && i != 74 && i != 83) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        int i = this.L;
        if (i != 6 && i != 3 && i != 5 && i != 7 && i != 8 && i != 87 && i != 9 && i != 10 && i != 13 && i != 14 && i != 19 && i != 20 && i != 21 && i != 22 && i != 23 && i != 30 && i != 31 && i != 32 && i != 102 && i != 33 && i != 34 && i != 35 && i != 36 && i != 74 && i != 37 && i != 38 && i != 39 && i != 40 && i != 42 && i != 43 && i != 77 && i != 44 && i != 78 && i != 79 && i != 100 && i != 101 && i != 83) {
            return false;
        }
        return true;
    }

    @Override
    public Drawable getBackground() {
        return this.V;
    }

    public Object getCurrentInfoObject() {
        return this.w;
    }

    public float getEnterOffset() {
        return this.i0;
    }

    public View getUndoButton() {
        return this.n;
    }

    public final void h(int i, int i2) {
        this.a0 = true;
        p0c.A1(-115203550, this.V);
        dg1 dg1Var = this.b;
        r1c.q(dg1Var);
        int i3 = p0c.pj;
        k0c k0cVar = this.W;
        r1c.G(dg1Var, i3, k0cVar);
        TextView textView = this.c;
        r1c.q(textView);
        r1c.G(textView, i3, k0cVar);
        dg1Var.setTextColor(-1);
        textView.setTextColor(-1);
        ArrayList arrayList = this.b0;
        int indexOf = arrayList.indexOf("info1");
        ArrayList arrayList2 = this.d0;
        ArrayList arrayList3 = this.c0;
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            arrayList3.remove(indexOf);
            arrayList2.remove(indexOf);
        }
        int indexOf2 = arrayList.indexOf("info2");
        if (indexOf2 >= 0) {
            arrayList.remove(indexOf2);
            arrayList3.remove(indexOf2);
            arrayList2.remove(indexOf2);
        }
        fd9 fd9Var = this.f;
        fd9Var.h(-14540254, "info1");
        fd9Var.h(-14540254, "info2");
    }

    public final void i(int i, String str, boolean z) {
        ArrayList arrayList = this.b0;
        int indexOf = arrayList.indexOf(str);
        ArrayList arrayList2 = this.d0;
        ArrayList arrayList3 = this.c0;
        if (indexOf >= 0) {
            arrayList3.set(indexOf, Integer.valueOf(i));
            arrayList2.set(indexOf, Boolean.valueOf(z));
        } else {
            arrayList.add(str);
            arrayList3.add(Integer.valueOf(i));
            arrayList2.add(Boolean.valueOf(z));
        }
        int u0 = p0c.u0(i, this.W);
        if (z) {
            u0 |= -16777216;
        }
        this.f.h(u0, str);
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.b.invalidate();
        this.f.invalidate();
    }

    public final void j(int i, long j, Runnable runnable) {
        k(j, i, null, null, runnable, null);
    }

    public void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j));
        n(arrayList, i, obj, obj2, runnable, runnable2);
    }

    public final void l(long j, int i, Runnable runnable, Runnable runnable2) {
        k(j, i, null, null, runnable, runnable2);
    }

    public final void m(long j, Object obj, int i) {
        k(j, i, obj, null, null, null);
    }

    public final void n(java.util.ArrayList r37, int r38, java.lang.Object r39, java.lang.Object r40, java.lang.Runnable r41, java.lang.Runnable r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.UndoView.n(java.util.ArrayList, int, java.lang.Object, java.lang.Object, java.lang.Runnable, java.lang.Runnable):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        int i;
        String format;
        int i2 = (this.Q > 0.0f ? 1 : (this.Q == 0.0f ? 0 : -1));
        ShapeDrawable shapeDrawable = this.V;
        if (i2 != 0) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + bm.M(1.0f);
            if (measuredHeight > 0.0f) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                super.dispatchDraw(canvas);
            }
            shapeDrawable.draw(canvas);
            canvas.restore();
        } else {
            shapeDrawable.draw(canvas);
        }
        int i3 = this.L;
        if (i3 == 1 || i3 == 95 || i3 == 0 || i3 == 27 || i3 == 26 || i3 == 81 || i3 == 88) {
            if (this.H > 0) {
                i = (int) Math.ceil(((float) j) / 1000.0f);
            } else {
                i = 0;
            }
            int i4 = this.I;
            TextPaint textPaint = this.E;
            if (i4 != i) {
                this.I = i;
                this.J = String.format("%d", Integer.valueOf(Math.max(1, i)));
                StaticLayout staticLayout = this.f0;
                if (staticLayout != null) {
                    this.g0 = staticLayout;
                    this.h0 = 0.0f;
                }
                this.K = (int) Math.ceil(textPaint.measureText(format));
                this.f0 = new StaticLayout(this.J, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            float f = this.h0;
            if (f < 1.0f) {
                float f2 = f + 0.10666667f;
                this.h0 = f2;
                if (f2 > 1.0f) {
                    this.h0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            int alpha = textPaint.getAlpha();
            StaticLayout staticLayout2 = this.g0;
            RectF rectF = this.G;
            if (staticLayout2 != null) {
                float f3 = this.h0;
                if (f3 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0f - f3) * alpha));
                    canvas.save();
                    canvas.translate(rectF.centerX() - (this.K / 2), (bm.M(10.0f) * this.h0) + bm.M(17.2f));
                    this.g0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                }
            }
            if (this.f0 != null) {
                float f4 = this.h0;
                if (f4 != 1.0f) {
                    textPaint.setAlpha((int) (alpha * f4));
                }
                canvas.save();
                canvas.translate(rectF.centerX() - (this.K / 2), j47.z(1.0f, this.h0, bm.M(10.0f), bm.M(17.2f)));
                this.f0.draw(canvas);
                if (this.h0 != 1.0f) {
                    textPaint.setAlpha(alpha);
                }
                canvas.restore();
            }
            canvas.drawArc(rectF, -90.0f, (((float) this.H) / 5000.0f) * (-360.0f), false, this.F);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.H - (elapsedRealtime - this.P);
        this.H = j2;
        this.P = elapsedRealtime;
        if (j2 <= 0) {
            d(this.U, true);
        }
        if (this.L != 82) {
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(this.r, 1073741824));
        this.V.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAdditionalTranslationY(float f) {
        if (this.Q != f) {
            this.Q = f;
            setTranslationY(((this.i0 - this.e0) + bm.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + bm.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffsetMargin(int i) {
        this.e0 = i;
    }

    public void setHideAnimationType(int i) {
        this.U = i;
    }

    public void setInfoText(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override
    public final void updateColors() {
        k0c k0cVar;
        ArrayList arrayList = this.b0;
        try {
            if (!this.a0) {
                int i = 0;
                while (true) {
                    int size = arrayList.size();
                    k0cVar = this.W;
                    if (i >= size) {
                        break;
                    }
                    int u0 = p0c.u0(((Integer) this.c0.get(i)).intValue(), k0cVar);
                    fd9 fd9Var = this.f;
                    String str = (String) arrayList.get(i);
                    if (((Boolean) this.d0.get(i)).booleanValue()) {
                        u0 |= -16777216;
                    }
                    fd9Var.h(u0, str);
                    i++;
                }
                Paint paint = this.F;
                int i2 = p0c.qj;
                paint.setColor(p0c.u0(i2, k0cVar));
                this.E.setColor(p0c.u0(i2, k0cVar));
                p0c.A1(p0c.u0(p0c.oj, k0cVar), this.V);
                invalidate();
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    p0c.F1(linearLayout.getBackground(), p0c.u0(p0c.pj, k0cVar) & 587202559, true);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(k3c k3cVar, Context context) {
        this(context, k3cVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
