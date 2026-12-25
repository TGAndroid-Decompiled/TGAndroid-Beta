package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
public final class xpb extends View implements n5c {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final ypb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final wpb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public xpb(ypb ypbVar, Context context) {
        super(context);
        this.O = ypbVar;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        this.r = r7;
        this.s = 0;
        this.H = new Path();
        this.I = true;
        this.M = false;
        wpb[] wpbVarArr = {new wpb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, cn.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (uo6.a0) {
                alignment = fjb.a();
            } else {
                Layout.Alignment[] alignmentArr = fjb.a;
                if (alignmentArr.length >= 5) {
                    alignment = alignmentArr[3];
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            return hyphenationFrequency.setAlignment(alignment).build();
        }
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public final void b(CharSequence charSequence, tpb tpbVar, tpb tpbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        wpb[] wpbVarArr = this.r;
        CharSequence charSequence2 = wpbVarArr[0].n;
        Pattern pattern = i57.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = i57.N(i57.e0(yuc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), i57.e0(yuc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            wpb wpbVar = wpbVarArr[0];
            if (wpbVar.o == tpbVar && wpbVar.p == tpbVar2) {
                wpbVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = false;
        if (z2) {
            if (wpbVarArr[1] == null) {
                wpbVarArr[1] = new wpb(this);
            }
            wpb wpbVar2 = wpbVarArr[1];
            wpb wpbVar3 = wpbVarArr[0];
            wpbVar2.g(wpbVar3.n, wpbVar3.o, wpbVar3.p);
            wpb wpbVar4 = wpbVarArr[1];
            wpb wpbVar5 = wpbVarArr[0];
            wpbVar4.q = wpbVar5.q;
            wpbVar4.r.f(true, wpbVar5.r.c);
            wpbVarArr[0].g(charSequence, tpbVar, tpbVar2);
            wpb wpbVar6 = wpbVarArr[0];
            wpbVar6.q = z;
            wpbVar6.r.f(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new nfa(this, (byte) 29));
            this.N.addListener(new rhb(this, (byte) 7));
            this.N.setDuration(180L);
            this.N.setInterpolator(k93.g);
            this.N.start();
            return;
        }
        wpbVarArr[0].g(charSequence, tpbVar, tpbVar2);
        wpbVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xpb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        wpb[] wpbVarArr = this.r;
        int i2 = 0;
        int i3 = wpbVarArr[0].l;
        wpb wpbVar = wpbVarArr[1];
        if (wpbVar != null) {
            i2 = wpbVar.l;
        }
        return cn.Y1(this.L, i3, i2) + i;
    }

    public Paint getPaint() {
        return this.c;
    }

    @Override
    public Layout getStaticTextLayout() {
        return this.r[0].e;
    }

    @Override
    public CharSequence getText() {
        return this.r[0].n;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        wpb wpbVar = this.r[0];
        xpb xpbVar = wpbVar.v;
        co.release(xpbVar, wpbVar.d);
        co.release(xpbVar, wpbVar.f);
        if (wpbVar.h == null) {
            return;
        }
        while (true) {
            upb[] upbVarArr = wpbVar.h;
            if (i < upbVarArr.length) {
                upb upbVar = upbVarArr[i];
                if (upbVar != null) {
                    co.release(xpbVar, upbVar.a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.w != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        wpb[] wpbVarArr = this.r;
        wpbVarArr[0].b(canvas2, 1.0f - this.L);
        wpb wpbVar = wpbVarArr[1];
        if (wpbVar != null) {
            wpbVar.b(canvas2, this.L);
        }
        if (this.w != null) {
            float scrollY = this.h + this.O.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - cn.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, cn.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - cn.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
            canvas2.save();
            canvas2.translate(this.n, scrollY);
            this.w.draw(canvas2);
            canvas2.restore();
        }
        canvas2.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = (i2 + i) << 16;
        this.J = cn.M(16.0f);
        this.K = cn.M(8.0f);
        int i4 = this.s;
        wpb[] wpbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            wpbVarArr[0].e(max);
            wpb wpbVar = wpbVarArr[1];
            if (wpbVar != null) {
                wpbVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = wpbVarArr[0].l;
        wpb wpbVar2 = wpbVarArr[1];
        if (wpbVar2 != null) {
            i5 = wpbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.Y1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xpb.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        if (z != isPressed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.O.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        wpb wpbVar;
        tpb tpbVar;
        tpb tpbVar2;
        tpb tpbVar3;
        tpb tpbVar4;
        wpb[] wpbVarArr = this.r;
        wpb wpbVar2 = wpbVarArr[0];
        if ((wpbVar2 != null && (wpbVar2.s == drawable || (((tpbVar3 = wpbVar2.o) != null && tpbVar3.j == drawable) || ((tpbVar4 = wpbVar2.p) != null && tpbVar4.j == drawable)))) || ((wpbVar = wpbVarArr[1]) != null && (wpbVar.s == drawable || (((tpbVar = wpbVar.o) != null && tpbVar.j == drawable) || ((tpbVar2 = wpbVar.p) != null && tpbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
