package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
public final class xac extends FrameLayout implements fwb {
    public final Drawable E;
    public final Drawable F;
    public final a4d G;
    public final Paint H;
    private final Path I;
    public final GradientDrawable J;
    public float K;
    public float L;
    public fya M;
    public final c3d N;
    public long O;
    public ValueAnimator P;
    public float Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public TL_wallet.walletTransaction W;
    public final int a;
    public final LinearLayout a0;
    public final iwb b;
    public final lf0 b0;
    public final zc0 c;
    public Drawable c0;
    public final ImageView d;
    public final TextView d0;
    public final lf0 e;
    public final TextView e0;
    public final ImageView f;
    public boolean f0;
    public boolean g0;
    public final GradientDrawable h;
    public boolean h0;
    public boolean i0;
    public ShapeDrawable j0;
    public boolean k0;
    public boolean l0;
    public boolean n;
    public final psb r;
    public final TextView s;
    public final TextView w;
    public final TextView x;
    public final TextView y;

    public xac(int i, iwb iwbVar, Context context) {
        super(context);
        this.c = new zc0((iwb) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.h = gradientDrawable;
        this.r = new psb(this, (byte) 18);
        this.H = new Paint(1);
        this.I = new Path();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.J = gradientDrawable2;
        this.N = new c3d();
        this.a = i;
        this.b = iwbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        addView(imageView, k1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(bm.M(23.0f));
        addView(lf0Var, k1f.d(46, 46.0f, 51, 13.0f, 12.0f, 0.0f, 15.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232242);
        imageView2.setColorFilter(-1);
        imageView2.setVisibility(8);
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-15431455);
        imageView2.setBackground(gradientDrawable);
        addView(imageView2, k1f.d(20, 20.0f, 51, 41.0f, 40.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        addView(linearLayout, k1f.d(-1, -1.0f, 119, 71.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, k1f.l(1.0f, 0, -2));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setMaxWidth(bm.M(120.0f));
        TextView m = js8.m(linearLayout2, textView, k1f.k(0.0f, 9.0f, 0.0f, 0.0f, -1, 18), context);
        this.w = m;
        m.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        m.setEllipsize(truncateAt);
        m.setIncludeFontPadding(false);
        m.setGravity(16);
        m.setTextSize(1, 13.0f);
        TextView m2 = js8.m(linearLayout2, m, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, 16), context);
        this.x = m2;
        m2.setSingleLine(true);
        m2.setEllipsize(truncateAt);
        m2.setIncludeFontPadding(false);
        m2.setGravity(16);
        m2.setTextSize(1, 13.0f);
        linearLayout2.addView(m2, k1f.k(0.0f, 2.0f, 0.0f, 10.0f, -1, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.a0 = linearLayout3;
        linearLayout3.setOrientation(0);
        linearLayout2.addView(linearLayout3, k1f.k(0.0f, -2.0f, 0.0f, 8.0f, -2, -2));
        lf0 lf0Var2 = new lf0(context);
        this.b0 = lf0Var2;
        lf0Var2.setRoundRadius(bm.M(8.0f));
        linearLayout3.addView(lf0Var2, k1f.t(40, 40, 51, 2, 2, 6, 2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setOrientation(1);
        linearLayout3.addView(linearLayout4, k1f.q(0, -1, 1.0f, 51, 0, 2, 10, 2));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        js8.v(textView2, 1, 14.0f);
        TextView m3 = js8.m(linearLayout4, textView2, k1f.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.e0 = m3;
        m3.setTextSize(1, 14.0f);
        linearLayout4.addView(m3, k1f.t(-1, -2, 55, 0, 0, 0, 0));
        a4d a4dVar = new a4d(context);
        this.G = a4dVar;
        this.y = a4dVar.a;
        Drawable e = k10.e(context, 2131232854);
        this.E = e;
        e.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        Drawable e2 = k10.e(context, 2131232870);
        this.F = e2;
        e2.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        linearLayout.addView(a4dVar, k1f.q(-2, -1, 0.0f, 53, 8, 0, 0, 0));
        setClipChildren(false);
        setClipToPadding(false);
        gradientDrawable2.setCornerRadius(bm.M(16.0f));
        setBackground(gradientDrawable2);
        updateColors();
    }

    private void setDateBelowNft(boolean z) {
        boolean z2;
        float f;
        float f2;
        View view = this.x;
        LinearLayout linearLayout = (LinearLayout) view.getParent();
        if (linearLayout != null) {
            int indexOfChild = linearLayout.indexOfChild(view);
            View view2 = this.a0;
            if (indexOfChild > linearLayout.indexOfChild(view2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != z) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                linearLayout.removeView(view);
                linearLayout.addView(view, linearLayout.indexOfChild(view2) + (z ? 1 : 0), layoutParams);
                if (z) {
                    f = 4.0f;
                } else {
                    f = -2.0f;
                }
                layoutParams2.topMargin = bm.M(f);
                if (z) {
                    f2 = 2.0f;
                } else {
                    f2 = 8.0f;
                }
                layoutParams2.bottomMargin = bm.M(f2);
                layoutParams.topMargin = bm.M(2.0f);
                layoutParams.bottomMargin = bm.M(10.0f);
            }
        }
    }

    private void setIconColor(cr5 cr5Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setShaderFactory(new sac(cr5Var));
        this.d.setBackground(shapeDrawable);
    }

    private void setPendingProgress(float f) {
        this.K = f;
        this.J.setColor(nwb.r1(this.K, nwb.w0(nwb.d6, this.b)));
        c();
        setElevation(bm.M(8.0f) * f);
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineAmbientShadowColor(1493903946);
            setOutlineSpotShadowColor(1493903946);
        }
        if (!this.R) {
            f = 0.0f;
        }
        a4d a4dVar = this.G;
        a4dVar.d = f;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0 && a4dVar.c == null) {
            v0d v0dVar = new v0d(40, a4dVar.getContext(), true);
            a4dVar.c = v0dVar;
            v0dVar.setContinuousRotation(300.0f);
            a4dVar.addView(a4dVar.c, k1f.c(40.0f, 40));
        }
        v0d v0dVar2 = a4dVar.c;
        if (v0dVar2 != null && i == 0) {
            v0dVar2.setPaused(true);
            a4dVar.removeView(a4dVar.c);
            a4dVar.c = null;
        }
        a4dVar.a();
        a4dVar.requestLayout();
        invalidate();
    }

    public final CharSequence a(wac wacVar, String str) {
        int indexOf;
        String a = wacVar.a(str);
        Typeface typeface = pzc.x;
        if (str != null && a != null && (indexOf = a.indexOf(8230)) > 0 && indexOf < a.length() - 1) {
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf + 1);
            int length = str.length();
            if (str.startsWith(substring) && str.endsWith(substring2)) {
                if (length >= substring2.length() + substring.length() + 4) {
                    String substring3 = str.substring(substring.length(), substring.length() + 2);
                    String substring4 = str.substring((length - substring2.length()) - 2, length - substring2.length());
                    SpannableString spannableString = new SpannableString(a);
                    spannableString.setSpan(new pzc(substring, substring3, substring4, substring2, this.b), 0, spannableString.length(), 33);
                    return spannableString;
                }
            }
        }
        return a;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.a7));
    }

    public final void b(boolean z, float f) {
        TL_wallet.walletTransaction wallettransaction;
        v0d pendingDiamond;
        boolean z2;
        float e;
        float e2;
        int i;
        if (!z || this.P == null || this.Q != f) {
            this.Q = f;
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            if (z && f == 0.0f && this.K > 0.0f && !isAttachedToWindow()) {
                return;
            }
            if (z) {
                float f2 = this.K;
                if (f2 != f) {
                    if (f == 0.0f && f2 > 0.0f && (wallettransaction = this.W) != null && !wallettransaction.failed && (pendingDiamond = getPendingDiamond()) != null) {
                        RectF a = m3d.a(pendingDiamond, this);
                        float centerX = a.centerX();
                        float centerY = a.centerY();
                        c3d c3dVar = this.N;
                        c3dVar.getClass();
                        float f3 = bm.p;
                        for (int i2 = 0; i2 < 56; i2++) {
                            int i3 = i2 % 10;
                            if (i3 <= 6) {
                                e = c3dVar.e(-0.3f, 0.3f) + 3.1415927f;
                                e2 = c3dVar.e(140.0f, 560.0f);
                            } else if (i3 <= 8) {
                                if (c3dVar.b.nextBoolean()) {
                                    i = 1;
                                } else {
                                    i = -1;
                                }
                                e = (c3dVar.e(0.5f, 1.4f) * i) + 3.1415927f;
                                e2 = c3dVar.e(60.0f, 240.0f);
                            } else {
                                e = c3dVar.e(0.0f, 6.2831855f);
                                e2 = c3dVar.e(40.0f, 160.0f);
                            }
                            c3dVar.a(centerX, centerY, e, e2 * f3, c3dVar.e(2.2f, 6.5f) * f3, c3dVar.e(0.8f, 1.4f), 2.4f);
                        }
                        if (!this.U && this.R) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.V = z2;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, f);
                    this.P = ofFloat;
                    ofFloat.setDuration(260L);
                    this.P.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    this.P.addUpdateListener(new whb(this, (byte) 14));
                    this.P.addListener(new tcb(this, (byte) 16));
                    this.P.start();
                    return;
                }
            }
            setPendingProgress(f);
        }
    }

    public final void c() {
        float f = (this.K * 0.035f) + 1.0f;
        setScaleX(((this.L * 0.012f) + 1.0f) * f);
        setScaleY((1.0f - (this.L * 0.04f)) * f);
        setTranslationY(bm.M(4.0f) * this.L);
        float f2 = this.L;
        a4d a4dVar = this.G;
        a4dVar.e = f2;
        a4dVar.a();
    }

    public final void d() {
        fya fyaVar = this.M;
        if (fyaVar != null) {
            fyaVar.d();
            this.M = null;
        }
        this.L = 0.0f;
        c();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        v0d pendingDiamond;
        super.dispatchDraw(canvas);
        if (this.V && isAttachedToWindow() && getWindowVisibility() == 0 && (getRootView() instanceof ViewGroup) && (pendingDiamond = getPendingDiamond()) != null && pendingDiamond.getWidth() > 0 && pendingDiamond.getHeight() > 0) {
            this.V = false;
            this.U = true;
            RectF a = m3d.a(pendingDiamond, (ViewGroup) getRootView());
            LaunchActivity.a0(a.centerX(), a.centerY(), 1.5f);
        }
        c3d c3dVar = this.N;
        c3dVar.c(canvas);
        if (c3dVar.d()) {
            postInvalidateOnAnimation();
        }
        float f = this.K;
        if (f > 0.0f) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            int i = nwb.Di;
            iwb iwbVar = this.b;
            int w0 = nwb.w0(i, iwbVar);
            Paint paint = this.H;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(nwb.w0(nwb.d6, iwbVar));
            float f2 = 255.0f * f;
            paint.setAlpha(Math.round(f2));
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(8.0f) * f, paint);
            paint.setColor(w0);
            paint.setAlpha(Math.round(f2));
            paint.setStrokeWidth(bm.M(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawCircle(bm.M(52.0f), bm.M(51.0f), bm.M(7.0f) * f, paint);
            e(canvas, ((float) (uptimeMillis % 1000)) * 0.36f, bm.M(4.6f) * f);
            e(canvas, (((float) (uptimeMillis % 6000)) * 0.06f) + 120.0f, bm.M(3.2f) * f);
            float f3 = ((float) (uptimeMillis % 1600)) / 1600.0f;
            float width = getWidth() * 0.5f;
            float i2 = nq1.i(width, 2.0f, getWidth(), f3, -width);
            float f4 = width / 2.0f;
            float f5 = i2 - f4;
            float f6 = i2 + f4;
            int i3 = 16777215 & w0;
            paint.setShader(new LinearGradient(f5, 0.0f, f6, 0.0f, new int[]{i3, w0, -7346433, i3}, new float[]{0.0f, 0.45f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setAlpha(Math.round(f * 150.0f * ((float) Math.sin(f3 * 3.141592653589793d))));
            paint.setStrokeWidth(bm.M(1.5f));
            canvas.drawRoundRect(bm.M(1.0f), bm.M(1.0f), getWidth() - bm.M(1.0f), getHeight() - bm.M(1.0f), bm.M(16.0f), bm.M(16.0f), paint);
            paint.setShader(null);
            if (isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.K > 0.0f && (view == this.e || view == this.d)) {
            int save = canvas.save();
            this.I.rewind();
            this.I.addCircle(bm.M(52.0f), bm.M(51.0f), bm.M(10.0f) * this.K, Path.Direction.CW);
            canvas.clipPath(this.I, Region.Op.DIFFERENCE);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restoreToCount(save);
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(Canvas canvas, float f, float f2) {
        double radians = Math.toRadians(f - 90.0f);
        canvas.drawLine(bm.M(52.0f), bm.M(51.0f), (((float) Math.cos(radians)) * f2) + bm.M(52.0f), (((float) Math.sin(radians)) * f2) + bm.M(51.0f), this.H);
    }

    public final void f(boolean z) {
        float f;
        this.T = z;
        a4d a4dVar = this.G;
        a4dVar.f = z;
        a4dVar.a();
        if (!this.S && !z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(!z, f);
    }

    public final void g(ValueAnimator valueAnimator) {
        setPendingProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public v0d getPendingDiamond() {
        return this.G.c;
    }

    public final void h(org.telegram.tgnet.tl.TL_wallet.walletTransaction r28, defpackage.wac r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xac.h(org.telegram.tgnet.tl.TL_wallet$walletTransaction, wac, boolean):void");
    }

    public final void i() {
        String M0;
        psb psbVar = this.r;
        removeCallbacks(psbVar);
        if (this.n) {
            int k = t85.c(this.a).k();
            if (k > 0) {
                M0 = kh6.a0(null, null, 2131742536, t85.a(k));
            } else {
                M0 = kh6.M0(2131742535, null);
            }
            this.x.setText(M0);
            if (k > 0 && isAttachedToWindow()) {
                postDelayed(psbVar, 1000L);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (!this.S && !this.T) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        b(true, f);
        if (this.n) {
            i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        d();
        this.N.a.clear();
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.P = null;
        }
        this.T = false;
        a4d a4dVar = this.G;
        a4dVar.f = false;
        a4dVar.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f0 && this.K < 1.0f) {
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.H;
            paint.setStyle(style);
            paint.setColor(nwb.j0.getColor());
            paint.setAlpha(Math.round((1.0f - this.K) * nwb.j0.getAlpha()));
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (kh6.a0) {
                i = bm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f, height, width - i, getHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.l0;
        LinearLayout linearLayout = this.a0;
        int i3 = 0;
        if (z && linearLayout.getVisibility() == 0) {
            a4d a4dVar = this.G;
            if (a4dVar.getVisibility() == 0) {
                a4dVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE), 0);
                i3 = -(bm.M(8.0f) + a4dVar.getMeasuredWidth());
            }
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int w0;
        int i = nwb.d6;
        iwb iwbVar = this.b;
        this.J.setColor(nwb.r1(this.K, nwb.w0(i, iwbVar)));
        this.h.setStroke(bm.M(2.0f), nwb.w0(i, iwbVar));
        int i2 = nwb.G6;
        this.s.setTextColor(nwb.w0(i2, iwbVar));
        this.w.setTextColor(nwb.w0(i2, iwbVar));
        int i3 = nwb.z6;
        this.x.setTextColor(nwb.w0(i3, iwbVar));
        if (this.g0 && !this.S) {
            w0 = nwb.w0(i3, iwbVar);
        } else if (this.h0) {
            w0 = nwb.w0(nwb.jk, iwbVar);
        } else {
            w0 = nwb.w0(i2, iwbVar);
        }
        this.G.a.setTextColor(w0);
        this.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        int w02 = nwb.w0(nwb.a7, iwbVar);
        LinearLayout linearLayout = this.a0;
        if (linearLayout.getBackground() instanceof ShapeDrawable) {
            ShapeDrawable shapeDrawable = (ShapeDrawable) linearLayout.getBackground();
            if (shapeDrawable.getPaint().getColor() != w02) {
                shapeDrawable.getPaint().setColor(w02);
                shapeDrawable.invalidateSelf();
            }
        } else {
            linearLayout.setBackground(nwb.b0(bm.M(10.0f), w02));
        }
        this.d0.setTextColor(nwb.w0(i2, iwbVar));
        if (!this.k0) {
            i2 = i3;
        }
        this.e0.setTextColor(nwb.w0(i2, iwbVar));
    }
}
