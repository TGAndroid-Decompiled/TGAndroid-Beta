package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public class w3c extends FrameLayout implements w6c {
    public static final int d0 = 0;
    public boolean H;
    public boolean I;
    public final z6c J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public pn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final q4b a;
    public Paint a0;
    public final q4b b;
    public boolean b0;
    public final kp c;
    public int c0;
    public final q4b d;
    public final yi9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    public w3c(int i, z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = z6cVar;
        this.n = i;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        if (z) {
            i2 = d7c.d5;
        } else {
            i2 = d7c.A6;
        }
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTextSize(16);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        q4bVar.setGravity(i3);
        q4bVar.setImportantForAccessibility(2);
        addView(q4bVar, eff.c(-1.0f, -2));
        q4b q4bVar2 = new q4b(context);
        this.b = q4bVar2;
        if (z) {
            i4 = d7c.j5;
        } else {
            i4 = d7c.s6;
        }
        f8c.W(q4bVar2, i4, z6cVar);
        q4bVar2.setTextSize(13);
        if (uo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        q4bVar2.setGravity(i5);
        q4bVar2.setImportantForAccessibility(2);
        addView(q4bVar2, eff.c(-1.0f, -2));
        kp kpVar = new kp(context, false, true, true);
        this.c = kpVar;
        if (z) {
            i6 = d7c.h5;
        } else {
            i6 = d7c.C6;
        }
        f8c.U(kpVar, i6, z6cVar);
        kpVar.setPadding(0, cn.M(18.0f), 0, cn.M(18.0f));
        kpVar.setTextSize(cn.M(16.0f));
        if (uo6.a0) {
            i7 = 3;
        } else {
            i7 = 5;
        }
        kpVar.setGravity(i7);
        kpVar.setImportantForAccessibility(2);
        kpVar.setTranslationY(cn.M(-2.0f));
        addView(kpVar);
        q4b q4bVar3 = new q4b(context);
        this.d = q4bVar3;
        Boolean bool = Boolean.FALSE;
        if (!q4bVar3.T) {
            q4bVar3.s0 = true;
            q4bVar3.u0 = bool;
            q4bVar3.m();
            q4bVar3.b();
        }
        q4bVar3.v0 = 18;
        q4bVar3.m();
        if (z) {
            i8 = d7c.h5;
        } else {
            i8 = d7c.C6;
        }
        f8c.W(q4bVar3, i8, z6cVar);
        if (uo6.a0) {
            i9 = 3;
        } else {
            i9 = 5;
        }
        q4bVar3.setGravity(i9);
        q4bVar3.setTextSize(16);
        q4bVar3.setImportantForAccessibility(2);
        q4bVar3.setVisibility(8);
        addView(q4bVar3);
        ?? imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (z) {
            i10 = d7c.D5;
        } else {
            i10 = d7c.g6;
        }
        f8c.s(imageView, i10, z6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView);
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        addView(imageView2);
        if (z2) {
            Switch r3 = new Switch(context, z6cVar);
            this.f = r3;
            int i11 = d7c.G6;
            int i12 = d7c.H6;
            int i13 = d7c.X5;
            r3.d(i11, i12, i13, i13);
            addView(this.f, eff.d(37, 20.0f, (uo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        co4 co4Var = new co4();
        co4Var.f = d7c.v0(null, d7c.uk, false);
        co4Var.n = false;
        spannableStringBuilder.setSpan(co4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        int i;
        q4b q4bVar = this.a;
        if (q4bVar.getTag() instanceof Integer) {
            i = ((Integer) q4bVar.getTag()).intValue();
        } else {
            i = d7c.A6;
        }
        z6c z6cVar = this.J;
        int u0 = d7c.u0(i, z6cVar);
        if (i != d7c.d5 && i != d7c.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            q4bVar.setTextColor(u0);
        }
        if (this.S) {
            yi9 yi9Var = this.e;
            if (yi9Var.getTag() instanceof Integer) {
                int intValue = ((Integer) yi9Var.getTag()).intValue();
                int u02 = d7c.u0(intValue, z6cVar);
                if (intValue != d7c.D5 && intValue != d7c.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || yi9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    yi9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(d7c.u0(d7c.s6, z6cVar)));
        int i2 = d7c.C6;
        this.c.setTextColor(e(d7c.u0(i2, z6cVar)));
        this.d.setTextColor(e(d7c.u0(i2, z6cVar)));
    }

    public final int c(boolean z) {
        if (this.W) {
            if (z) {
                return 52;
            }
            return 58;
        } else if (z) {
            return 65;
        } else {
            return 71;
        }
    }

    public final boolean d() {
        Switch r0 = this.f;
        if (r0 != null && r0.h) {
            return true;
        }
        return false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float f;
        float e;
        float f2;
        float e2;
        float f3 = 1.0f;
        if (this.M || this.O != 0.0f) {
            if (this.a0 == null) {
                Paint paint = new Paint(1);
                this.a0 = paint;
                paint.setColor(d7c.u0(d7c.I5, this.J));
            }
            boolean z = this.b0;
            float f4 = this.N;
            if (z) {
                f = f4 + 0.016f;
                this.N = f;
                if (f > 1.0f) {
                    this.N = 1.0f;
                    this.b0 = false;
                    f = 1.0f;
                }
            } else {
                f = f4 - 0.016f;
                this.N = f;
                if (f < 0.0f) {
                    this.N = 0.0f;
                    this.b0 = true;
                    f = 0.0f;
                }
            }
            int i = this.c0;
            if (i > 0) {
                this.c0 = i - 15;
            } else {
                boolean z2 = this.M;
                float f5 = this.O;
                if (z2) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.10666667f;
                        this.O = f6;
                        if (f6 > 1.0f) {
                            this.O = 1.0f;
                        }
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.10666667f;
                    this.O = f7;
                    if (f7 < 0.0f) {
                        this.O = 0.0f;
                    }
                }
            }
            this.a0.setAlpha((int) (((f * 0.4f) + 0.6f) * this.O * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = cn.P;
            rectF.set((getMeasuredWidth() - cn.M(21.0f)) - cn.M(this.L), measuredHeight - cn.M(3.0f), getMeasuredWidth() - cn.M(21.0f), cn.M(3.0f) + measuredHeight);
            if (uo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), this.a0);
            invalidate();
        }
        float f8 = 1.0f - this.O;
        pn pnVar = this.P;
        if (pnVar == null) {
            e = 1.0f;
        } else {
            e = 1.0f - pnVar.e();
        }
        float f9 = f8 * e;
        if (isEnabled()) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        this.c.setAlpha(f9 * f2);
        float f10 = 1.0f - this.O;
        pn pnVar2 = this.P;
        if (pnVar2 == null) {
            e2 = 1.0f;
        } else {
            e2 = 1.0f - pnVar2.e();
        }
        float f11 = f10 * e2;
        if (!isEnabled()) {
            f3 = 0.5f;
        }
        this.d.setAlpha(f11 * f3);
        super.dispatchDraw(canvas);
        pn pnVar3 = this.P;
        if (pnVar3 != null) {
            pnVar3.setBounds((getWidth() - this.P.s) - cn.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - cn.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        float f;
        boolean o;
        this.s = c(true);
        yi9 yi9Var = this.e;
        yi9Var.setVisibility(0);
        yi9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        if (uo6.a0) {
            f = 0.0f;
        } else {
            f = -3.0f;
        }
        yi9Var.setTranslationX(cn.M(f));
        yi9Var.setImageResource(i3);
        this.S = false;
        yi9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        z6c z6cVar = this.J;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        ni7 ni7Var = new ni7((byte) 1);
        ni7Var.b(i, i2);
        ni7Var.b = o;
        yi9Var.setBackground(ni7Var);
    }

    public final void g(int i, int i2) {
        z6c z6cVar = this.J;
        int u0 = d7c.u0(i2, z6cVar);
        q4b q4bVar = this.a;
        q4bVar.setTextColor(u0);
        q4bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(d7c.u0(i, z6cVar), PorterDuff.Mode.SRC_IN);
            yi9 yi9Var = this.e;
            yi9Var.setColorFilter(porterDuffColorFilter);
            yi9Var.setTag(Integer.valueOf(i));
            this.S = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        if (this.W) {
            return 16;
        }
        return 21;
    }

    public yi9 getImageView() {
        return this.e;
    }

    public q4b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public kp getValueTextView() {
        return this.c;
    }

    public final void h(int i, boolean z, boolean z2) {
        float f;
        this.M = z;
        this.L = i;
        if (!z2) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.O = f;
        }
        invalidate();
    }

    public final void i(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        super.setEnabled(z);
        Switch r5 = this.f;
        if (r5 != null) {
            r5.setEnabled(z);
        }
        ViewPropertyAnimator animate = this.a.animate();
        float f4 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        ViewPropertyAnimator animate2 = this.b.animate();
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.5f;
        }
        animate2.alpha(f2).start();
        ViewPropertyAnimator animate3 = this.c.animate();
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.5f;
        }
        animate3.alpha(f3).start();
        ViewPropertyAnimator animate4 = this.d.animate();
        if (z) {
            f4 = 1.0f;
        }
        animate4.alpha(f4).start();
    }

    public final void j(int i) {
        q4b q4bVar = this.a;
        if (i <= 0) {
            q4bVar.i(null);
            return;
        }
        q4bVar.i(new ud(i, this.J, getContext(), false));
        q4bVar.setDrawablePadding(cn.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        this.e.setVisibility(8);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        int i3;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(str, false);
        q4bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i4 = d7c.G6;
            int i5 = d7c.H6;
            int i6 = d7c.X5;
            r11.d(i4, i5, i6, i6);
            Switch r112 = this.f;
            if (uo6.a0) {
                i3 = 3;
            } else {
                i3 = 5;
            }
            addView(r112, eff.d(37, 20.0f, i3 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r113 = this.f;
        if (r113 != null) {
            r113.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(str, false);
        q4bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        yi9 yi9Var = this.e;
        yi9Var.setVisibility(0);
        yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
        yi9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        yi9 yi9Var = this.e;
        yi9Var.setImageResource(i);
        yi9Var.setVisibility(0);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        float f;
        if (this.r) {
            z6c z6cVar = this.J;
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (this.e.getVisibility() == 0) {
                if (this.H) {
                    i = 72;
                } else {
                    i = this.s;
                }
            } else {
                i = this.n;
            }
            int M = cn.M(i);
            if (uo6.a0) {
                f = 0.0f;
            } else {
                f = M;
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!uo6.a0) {
                M = 0;
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        q4b q4bVar = this.a;
        CharSequence text = q4bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        kp kpVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = kpVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(q4bVar.getText());
            if (!TextUtils.isEmpty(kpVar.getText())) {
                sb.append('\n');
                sb.append(kpVar.getText());
            }
            accessibilityNodeInfo.setContentDescription(sb);
        } else if (!TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(text);
        }
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredWidth2;
        int i5;
        int M;
        int measuredWidth3;
        float f;
        float f2;
        int measuredWidth4;
        int i6;
        int i7;
        int i8 = i4 - i2;
        int i9 = i3 - i;
        q4b q4bVar = this.d;
        int textHeight = q4bVar.getTextHeight();
        kp kpVar = this.c;
        int max = ((i8 - Math.max(textHeight, kpVar.getTextHeight())) / 2) + 1;
        if (uo6.a0) {
            measuredWidth = cn.M(this.n - 6);
        } else {
            measuredWidth = (i9 - kpVar.getMeasuredWidth()) - cn.M(this.n - 6);
        }
        if (this.I && !uo6.a0) {
            measuredWidth = (i9 - kpVar.getMeasuredWidth()) - cn.M(this.n);
        }
        kpVar.layout(measuredWidth, max, kpVar.getMeasuredWidth() + measuredWidth, kpVar.getMeasuredHeight() + max);
        if (uo6.a0) {
            measuredWidth2 = cn.M(this.n - 6);
        } else {
            measuredWidth2 = (i9 - q4bVar.getMeasuredWidth()) - cn.M(this.n - 6);
        }
        q4bVar.layout(measuredWidth2, max, q4bVar.getMeasuredWidth() + measuredWidth2, q4bVar.getMeasuredHeight() + max);
        boolean z2 = uo6.a0;
        yi9 yi9Var = this.e;
        q4b q4bVar2 = this.a;
        if (z2) {
            int measuredWidth5 = getMeasuredWidth() - q4bVar2.getMeasuredWidth();
            if (yi9Var.getVisibility() == 0) {
                i7 = this.s;
            } else {
                i7 = this.n;
            }
            M = measuredWidth5 - cn.M(i7);
        } else {
            if (yi9Var.getVisibility() == 0) {
                i5 = this.s;
            } else {
                i5 = this.n;
            }
            M = cn.M(i5);
        }
        q4b q4bVar3 = this.b;
        if (q4bVar3.getVisibility() == 0) {
            if (this.x > 50) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            float f3 = i6;
            int M2 = cn.M(1.0f) + k09.E(f3, (i8 - q4bVar2.getTextHeight()) - q4bVar3.getTextHeight(), 2);
            q4bVar2.layout(M, M2, q4bVar2.getMeasuredWidth() + M, q4bVar2.getMeasuredHeight() + M2);
            int M3 = cn.M(f3) + q4bVar2.getTextHeight() + M2;
            q4bVar3.layout(M, M3, q4bVar3.getMeasuredWidth() + M, q4bVar3.getMeasuredHeight() + M3);
        } else {
            int M4 = cn.M(1.0f) + ((i8 - q4bVar2.getTextHeight()) / 2);
            q4bVar2.layout(M, M4, q4bVar2.getMeasuredWidth() + M, q4bVar2.getMeasuredHeight() + M4);
        }
        if (yi9Var.getVisibility() == 0) {
            if (this.x > 50) {
                f2 = 0.0f;
            } else {
                f2 = 2.0f;
            }
            int M5 = cn.M(1.0f) + ((((i8 - yi9Var.getMeasuredHeight()) / 2) + cn.M(f2)) - yi9Var.getPaddingTop());
            if (!uo6.a0) {
                measuredWidth4 = cn.M(this.y);
            } else {
                measuredWidth4 = (i9 - yi9Var.getMeasuredWidth()) - cn.M(this.y);
            }
            yi9Var.layout(measuredWidth4, M5, yi9Var.getMeasuredWidth() + measuredWidth4, yi9Var.getMeasuredHeight() + M5);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M6 = cn.M(1.0f) + ((i8 - imageView.getMeasuredHeight()) / 2);
            if (this.w) {
                f = this.n - 6;
            } else {
                f = 23.0f;
            }
            int M7 = cn.M(f);
            if (!uo6.a0) {
                M7 = (i9 - imageView.getMeasuredWidth()) - M7;
            }
            imageView.layout(M7, M6, imageView.getMeasuredWidth() + M7, imageView.getMeasuredHeight() + M6);
        }
        Switch r9 = this.f;
        if (r9 != null && r9.getVisibility() == 0) {
            int measuredHeight = (i8 - this.f.getMeasuredHeight()) / 2;
            if (uo6.a0) {
                measuredWidth3 = cn.M(22.0f);
            } else {
                measuredWidth3 = (i9 - this.f.getMeasuredWidth()) - cn.M(22.0f);
            }
            Switch r10 = this.f;
            r10.layout(measuredWidth3, measuredHeight, r10.getMeasuredWidth() + measuredWidth3, this.f.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(this.x);
        int i9 = this.Q;
        kp kpVar = this.c;
        if (i9 != 0 && i9 != size && (charSequence = this.V) != null) {
            kpVar.c(TextUtils.ellipsize(charSequence, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        q4b q4bVar = this.b;
        q4b q4bVar2 = this.d;
        q4b q4bVar3 = this.a;
        if (z) {
            q4bVar3.measure(k09.g(b + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            q4bVar.measure(k09.g(this.n + 71, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            int M2 = (size - cn.M(this.n + 103)) - q4bVar3.getTextWidth();
            if (uo6.a0) {
                i7 = Integer.MIN_VALUE;
            } else {
                i7 = 1073741824;
            }
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(M2, i7), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            int M3 = (size - cn.M(this.n + 103)) - q4bVar3.getTextWidth();
            if (uo6.a0) {
                i8 = Integer.MIN_VALUE;
            } else {
                i8 = 1073741824;
            }
            q4bVar2.measure(View.MeasureSpec.makeMeasureSpec(M3, i8), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        } else {
            int M4 = size - cn.M(b);
            if (uo6.a0) {
                i3 = Integer.MIN_VALUE;
            } else {
                i3 = 1073741824;
            }
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(M4, i3), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            int M5 = size - cn.M(this.n);
            if (uo6.a0) {
                i4 = Integer.MIN_VALUE;
            } else {
                i4 = 1073741824;
            }
            q4bVar2.measure(View.MeasureSpec.makeMeasureSpec(M5, i4), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            if (kpVar.getVisibility() == 0) {
                i5 = kpVar.d();
            } else {
                i5 = 0;
            }
            if (q4bVar2.getVisibility() == 0) {
                i6 = q4bVar2.getTextWidth();
            } else {
                i6 = 0;
            }
            int max = Math.max(i5, i6);
            q4bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - cn.M(this.n + 71)) - max), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
            q4bVar.measure(View.MeasureSpec.makeMeasureSpec((size - cn.M(this.n + 71)) - max, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        }
        yi9 yi9Var = this.e;
        if (yi9Var.getVisibility() == 0) {
            yi9Var.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(37.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        yi9 yi9Var = this.e;
        yi9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof vi9) {
            yi9Var.setAnimation((vi9) drawable);
        } else {
            yi9Var.setImageDrawable(drawable);
        }
        yi9Var.setVisibility(0);
        kpVar.setVisibility(8);
        this.h.setVisibility(8);
        yi9Var.setPadding(0, cn.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        CharSequence ellipsize;
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = charSequence2;
        kp kpVar = this.c;
        if (charSequence2 == null) {
            ellipsize = null;
        } else {
            ellipsize = TextUtils.ellipsize(charSequence2, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        kpVar.c(ellipsize, z, true);
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(str, false);
        q4bVar.i(null);
        this.V = str2;
        kp kpVar = this.c;
        kpVar.c(TextUtils.ellipsize(str2, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.W = z;
    }

    @Override
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.y = i;
    }

    public void setNeedDivider(boolean z) {
        if (this.r != z) {
            this.r = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setOffsetFromImage(int i) {
        this.s = i;
    }

    public void setPrioritizeTitleOverValue(boolean z) {
        if (this.I != z) {
            this.I = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        q4b q4bVar = this.b;
        if (!isEmpty) {
            q4bVar.setVisibility(0);
            q4bVar.l(charSequence, false);
            return;
        }
        q4bVar.setVisibility(8);
    }

    public void setTextColor(int i) {
        this.R = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.P == null) {
            pn pnVar = new pn(cn.M(30.0f), this);
            this.P = pnVar;
            if (this.K) {
                pnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new gx8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new rs5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = charSequence2;
        kp kpVar = this.c;
        kpVar.c(charSequence2, false, true);
        yi9 yi9Var = this.e;
        yi9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof vi9) {
            yi9Var.setAnimation((vi9) drawable);
        } else {
            yi9Var.setImageDrawable(drawable);
        }
        yi9Var.setVisibility(0);
        kpVar.setVisibility(0);
        this.h.setVisibility(8);
        yi9Var.setPadding(0, cn.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        yi9 yi9Var = this.e;
        yi9Var.setVisibility(0);
        kp kpVar = this.c;
        if (charSequence2 != null) {
            float h = ss5.h(charSequence, q4bVar.getTextPaint());
            this.V = charSequence2;
            kpVar.c(TextUtils.ellipsize(charSequence2, kpVar.getPaint(), (int) Math.max(1.0f, cn.q.x - ((h + cn.M(this.s)) + cn.M(16.0f))), TextUtils.TruncateAt.END), z, true);
        } else {
            kpVar.c("", z, true);
        }
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        yi9Var.setTranslationX(0.0f);
        yi9Var.setTranslationY(0.0f);
        yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
        yi9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    @Override
    public final void updateColors() {
        z6c z6cVar = this.J;
        if (!this.R && !this.S) {
            try {
                int u0 = d7c.u0(d7c.s6, z6cVar);
                int u02 = d7c.u0(d7c.C6, z6cVar);
                int e = e(u0);
                int e2 = e(u02);
                if (e == u0 && e2 == u02) {
                    return;
                }
                this.b.setTextColor(e);
                this.c.setTextColor(e2);
                this.d.setTextColor(e2);
                return;
            } catch (Exception e3) {
                rk4.g(e3, true);
                return;
            }
        }
        try {
            a();
        } catch (Exception e4) {
            rk4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        q4b q4bVar = this.a;
        q4bVar.l(charSequence, false);
        q4bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        yi9 yi9Var = this.e;
        yi9Var.setVisibility(8);
        yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        kp kpVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        kpVar.c(ellipsize, z, true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            pn pnVar = new pn(cn.M(30.0f), this);
            this.P = pnVar;
            if (this.K) {
                pnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public w3c(Context context, z6c z6cVar) {
        this(20, z6cVar, context, false, false);
    }

    public w3c(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public w3c(Context context) {
        this(20, null, context, false, false);
    }
}
