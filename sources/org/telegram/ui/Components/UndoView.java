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
public class UndoView extends FrameLayout implements hrd {
    public static final int m0 = 0;
    public final TextPaint H;
    public final Paint I;
    public final RectF J;
    public long K;
    public int L;
    public String M;
    public int N;
    public int O;
    public ArrayList P;
    public Runnable Q;
    public Runnable R;
    public long S;
    public float T;
    public boolean U;
    public final boolean V;
    public CharSequence W;
    public byte a;
    public int a0;
    public final sh1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final krd c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final tj9 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final vg0 h;
    public int h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public float k0;
    public float l0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, krd krdVar) {
        super(context);
        this.a = (byte) 0;
        this.y = mfe.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = an.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = krdVar;
        this.s = eVar;
        this.V = z;
        sh1 sh1Var = new sh1(this, context, krdVar);
        this.b = sh1Var;
        sh1Var.setTextSize(1, 15.0f);
        int i = ord.qj;
        qsd.X(sh1Var, i, krdVar);
        int i2 = ord.pj;
        qsd.G(sh1Var, i2, krdVar);
        sh1Var.setMovementMethod(new ode(this));
        addView(sh1Var, tzg.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, i, krdVar);
        qsd.G(textView, i2, krdVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new wm((byte) 0));
        addView(textView, tzg.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = ord.oj;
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
        addView((View) imageView, tzg.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        vg0Var.setRoundRadius(an.M(15.0f));
        addView(vg0Var, tzg.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ord.W(ord.u0(i2, krdVar) & 587202559, an.M(2.0f), an.M(2.0f)));
        addView(linearLayout, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new mde(this, (byte) 0));
        ImageView imageView2 = new ImageView(context);
        this.e = imageView2;
        imageView2.setImageResource(2131231007);
        qsd.s(imageView2, i2, krdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, tzg.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        sw2.t(textView2, 1, 14.0f);
        g19.y(textView2, i2, krdVar, null, 2131743334);
        linearLayout.addView(textView2, tzg.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(an.M(15.0f), an.M(15.0f), an.M(33.0f), an.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(ord.u0(i, krdVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setTypeface(an.o());
        textPaint.setColor(ord.u0(i, krdVar));
        setWillNotDraw(false);
        this.b0 = ord.Z(an.M(10.0f), ord.u0(i3, krdVar));
        setOnTouchListener(new q72((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 != 11 && i2 != 24 && i2 != 6 && i2 != 3 && i2 != 5 && i2 != 13 && i2 != 14 && i2 != 74) {
            if ((i2 != 7 || !kq7.w1(this.y).L0.isEmpty()) && (i = this.O) != 83 && i != 85) {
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
        if (getVisibility() == 0 && this.U) {
            this.w = null;
            this.x = null;
            this.U = false;
            Runnable runnable = this.Q;
            if (runnable != null) {
                if (z) {
                    runnable.run();
                }
                this.Q = null;
            }
            Runnable runnable2 = this.R;
            if (runnable2 != null) {
                if (!z) {
                    runnable2.run();
                }
                this.R = null;
            }
            int i2 = this.O;
            if (i2 == 0 || i2 == 1 || i2 == 95 || i2 == 26 || i2 == 27) {
                for (int i3 = 0; i3 < this.P.size(); i3++) {
                    long longValue = ((Long) this.P.get(i3)).longValue();
                    kq7 w1 = kq7.w1(this.y);
                    int i4 = this.O;
                    if (i4 != 0 && i4 != 26) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    TLRPC.Dialog dialog = (TLRPC.Dialog) w1.W.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            w1.A0.l(longValue);
                        } else {
                            w1.z0.l(longValue);
                            if (!z) {
                                w1.y.add(dialog);
                                w1.o5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(e38.r, Boolean.TRUE);
                        }
                    }
                    g(this.O, longValue);
                }
            }
            float f = 1.0f;
            boolean z3 = this.V;
            if (i != 0) {
                AnimatorSet animatorSet = new AnimatorSet();
                if (i == 1) {
                    if (z3) {
                        f = -1.0f;
                    }
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", f * (this.h0 + this.r)));
                    animatorSet.setDuration(250L);
                } else {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 0.8f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.8f), ObjectAnimator.ofFloat(this, View.ALPHA, 0.0f));
                    animatorSet.setDuration(180L);
                }
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.addListener(new wcb(this, (byte) 23));
                animatorSet.start();
                return;
            }
            if (z3) {
                f = -1.0f;
            }
            setEnterOffset(f * (this.h0 + this.r));
            setVisibility(4);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.T != 0.0f) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.l0) + an.M(9.0f);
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
        int i = this.O;
        if (i != 12 && i != 15 && i != 24 && i != 74 && i != 83) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        int i = this.O;
        if (i != 6 && i != 3 && i != 5 && i != 7 && i != 8 && i != 87 && i != 9 && i != 10 && i != 13 && i != 14 && i != 19 && i != 20 && i != 21 && i != 22 && i != 23 && i != 30 && i != 31 && i != 32 && i != 102 && i != 33 && i != 34 && i != 35 && i != 36 && i != 74 && i != 37 && i != 38 && i != 39 && i != 40 && i != 42 && i != 43 && i != 77 && i != 44 && i != 78 && i != 79 && i != 100 && i != 101 && i != 83) {
            return false;
        }
        return true;
    }

    @Override
    public Drawable getBackground() {
        return this.b0;
    }

    public Object getCurrentInfoObject() {
        return this.w;
    }

    public float getEnterOffset() {
        return this.l0;
    }

    public View getUndoButton() {
        return this.n;
    }

    public final void h(int i, int i2) {
        this.d0 = true;
        ord.B1(-115203550, this.b0);
        sh1 sh1Var = this.b;
        qsd.q(sh1Var);
        int i3 = ord.pj;
        krd krdVar = this.c0;
        qsd.G(sh1Var, i3, krdVar);
        TextView textView = this.c;
        qsd.q(textView);
        qsd.G(textView, i3, krdVar);
        sh1Var.setTextColor(-1);
        textView.setTextColor(-1);
        ArrayList arrayList = this.e0;
        int indexOf = arrayList.indexOf("info1");
        ArrayList arrayList2 = this.g0;
        ArrayList arrayList3 = this.f0;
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
        tj9 tj9Var = this.f;
        tj9Var.h(-14540254, "info1");
        tj9Var.h(-14540254, "info2");
    }

    public final void i(int i, String str, boolean z) {
        ArrayList arrayList = this.e0;
        int indexOf = arrayList.indexOf(str);
        ArrayList arrayList2 = this.g0;
        ArrayList arrayList3 = this.f0;
        if (indexOf >= 0) {
            arrayList3.set(indexOf, Integer.valueOf(i));
            arrayList2.set(indexOf, Boolean.valueOf(z));
        } else {
            arrayList.add(str);
            arrayList3.add(Integer.valueOf(i));
            arrayList2.add(Boolean.valueOf(z));
        }
        int u0 = ord.u0(i, this.c0);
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
        int i2 = (this.T > 0.0f ? 1 : (this.T == 0.0f ? 0 : -1));
        ShapeDrawable shapeDrawable = this.b0;
        if (i2 != 0) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + an.M(1.0f);
            if (measuredHeight > 0.0f) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                super.dispatchDraw(canvas);
            }
            shapeDrawable.draw(canvas);
            canvas.restore();
        } else {
            shapeDrawable.draw(canvas);
        }
        int i3 = this.O;
        if (i3 == 1 || i3 == 95 || i3 == 0 || i3 == 27 || i3 == 26 || i3 == 81 || i3 == 88) {
            if (this.K > 0) {
                i = (int) Math.ceil(((float) j) / 1000.0f);
            } else {
                i = 0;
            }
            int i4 = this.L;
            TextPaint textPaint = this.H;
            if (i4 != i) {
                this.L = i;
                this.M = String.format("%d", Integer.valueOf(Math.max(1, i)));
                StaticLayout staticLayout = this.i0;
                if (staticLayout != null) {
                    this.j0 = staticLayout;
                    this.k0 = 0.0f;
                }
                this.N = (int) Math.ceil(textPaint.measureText(format));
                this.i0 = new StaticLayout(this.M, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            float f = this.k0;
            if (f < 1.0f) {
                float f2 = f + 0.10666667f;
                this.k0 = f2;
                if (f2 > 1.0f) {
                    this.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            int alpha = textPaint.getAlpha();
            StaticLayout staticLayout2 = this.j0;
            RectF rectF = this.J;
            if (staticLayout2 != null) {
                float f3 = this.k0;
                if (f3 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0f - f3) * alpha));
                    canvas.save();
                    canvas.translate(rectF.centerX() - (this.N / 2), (an.M(10.0f) * this.k0) + an.M(17.2f));
                    this.j0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                }
            }
            if (this.i0 != null) {
                float f4 = this.k0;
                if (f4 != 1.0f) {
                    textPaint.setAlpha((int) (alpha * f4));
                }
                canvas.save();
                canvas.translate(rectF.centerX() - (this.N / 2), de9.d(1.0f, this.k0, an.M(10.0f), an.M(17.2f)));
                this.i0.draw(canvas);
                if (this.k0 != 1.0f) {
                    textPaint.setAlpha(alpha);
                }
                canvas.restore();
            }
            canvas.drawArc(rectF, -90.0f, (((float) this.K) / 5000.0f) * (-360.0f), false, this.I);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.K - (elapsedRealtime - this.S);
        this.K = j2;
        this.S = elapsedRealtime;
        if (j2 <= 0) {
            d(this.a0, true);
        }
        if (this.O != 82) {
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(this.r, 1073741824));
        this.b0.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAdditionalTranslationY(float f) {
        if (this.T != f) {
            this.T = f;
            setTranslationY(((this.l0 - this.h0) + an.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + an.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffsetMargin(int i) {
        this.h0 = i;
    }

    public void setHideAnimationType(int i) {
        this.a0 = i;
    }

    public void setInfoText(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override
    public final void updateColors() {
        krd krdVar;
        ArrayList arrayList = this.e0;
        try {
            if (!this.d0) {
                int i = 0;
                while (true) {
                    int size = arrayList.size();
                    krdVar = this.c0;
                    if (i >= size) {
                        break;
                    }
                    int u0 = ord.u0(((Integer) this.f0.get(i)).intValue(), krdVar);
                    tj9 tj9Var = this.f;
                    String str = (String) arrayList.get(i);
                    if (((Boolean) this.g0.get(i)).booleanValue()) {
                        u0 |= -16777216;
                    }
                    tj9Var.h(u0, str);
                    i++;
                }
                Paint paint = this.I;
                int i2 = ord.qj;
                paint.setColor(ord.u0(i2, krdVar));
                this.H.setColor(ord.u0(i2, krdVar));
                ord.B1(ord.u0(ord.oj, krdVar), this.b0);
                invalidate();
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    ord.G1(linearLayout.getBackground(), ord.u0(ord.pj, krdVar) & 587202559, true);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(jud judVar, Context context) {
        this(context, judVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
