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
public final class yeb extends View implements bub {
    private Path E;
    public final boolean F;
    public int G;
    public int H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public final zeb L;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final xeb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public yeb(zeb zebVar, Context context) {
        super(context);
        this.L = zebVar;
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
        this.E = new Path();
        this.F = true;
        this.J = false;
        xeb[] xebVarArr = {new xeb(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(ul.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(ul.o());
        textPaint2.setTextSize(ul.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, ul.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (fg6.a0) {
                alignment = d8b.a();
            } else {
                Layout.Alignment[] alignmentArr = d8b.a;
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

    public final void b(CharSequence charSequence, ueb uebVar, ueb uebVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        xeb[] xebVarArr = this.r;
        CharSequence charSequence2 = xebVarArr[0].n;
        Pattern pattern = yw6.U1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = yw6.M(yw6.d0(uic.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), yw6.d0(uic.t0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            xeb xebVar = xebVarArr[0];
            if (xebVar.o == uebVar && xebVar.p == uebVar2) {
                xebVar.q = z;
                invalidate();
                return;
            }
        }
        this.y = false;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.J = false;
        if (z2) {
            if (xebVarArr[1] == null) {
                xebVarArr[1] = new xeb(this);
            }
            xeb xebVar2 = xebVarArr[1];
            xeb xebVar3 = xebVarArr[0];
            xebVar2.g(xebVar3.n, xebVar3.o, xebVar3.p);
            xeb xebVar4 = xebVarArr[1];
            xeb xebVar5 = xebVarArr[0];
            xebVar4.q = xebVar5.q;
            xebVar4.r.e(true, xebVar5.r.c);
            xebVarArr[0].g(charSequence, uebVar, uebVar2);
            xeb xebVar6 = xebVarArr[0];
            xebVar6.q = z;
            xebVar6.r.e(true, 0.0f);
            this.I = 1.0f;
            ValueAnimator valueAnimator2 = this.K;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.J = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new dba(this, (byte) 23));
            this.K.addListener(new tcb(this, (byte) 2));
            this.K.setDuration(180L);
            this.K.setInterpolator(n63.g);
            this.K.start();
            return;
        }
        xebVarArr[0].g(charSequence, uebVar, uebVar2);
        xebVarArr[0].q = z;
        invalidate();
        this.I = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yeb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.H << 1;
        xeb[] xebVarArr = this.r;
        int i2 = 0;
        int i3 = xebVarArr[0].l;
        xeb xebVar = xebVarArr[1];
        if (xebVar != null) {
            i2 = xebVar.l;
        }
        return ul.W1(this.I, i3, i2) + i;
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
        xeb xebVar = this.r[0];
        yeb yebVar = xebVar.v;
        um.release(yebVar, xebVar.d);
        um.release(yebVar, xebVar.f);
        if (xebVar.h == null) {
            return;
        }
        while (true) {
            veb[] vebVarArr = xebVar.h;
            if (i < vebVarArr.length) {
                veb vebVar = vebVarArr[i];
                if (vebVar != null) {
                    um.release(yebVar, vebVar.a);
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
        xeb[] xebVarArr = this.r;
        xebVarArr[0].b(canvas2, 1.0f - this.I);
        xeb xebVar = xebVarArr[1];
        if (xebVar != null) {
            xebVar.b(canvas2, this.I);
        }
        if (this.w != null) {
            float scrollY = this.h + this.L.getScrollY();
            int i = (int) ((1.0f - Utilities.i(this.x / 0.5f, 1.0f, 0.0f)) * 255.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            Paint paint2 = this.e;
            paint2.setAlpha(i);
            this.d.setAlpha(i);
            canvas2.save();
            canvas2.translate(this.n - ul.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, ul.M(32.0f), this.w.getHeight() + this.H, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - ul.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.H, paint2);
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
        this.G = ul.M(16.0f);
        this.H = ul.M(8.0f);
        int i4 = this.s;
        xeb[] xebVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.G << 1));
            xebVarArr[0].e(max);
            xeb xebVar = xebVarArr[1];
            if (xebVar != null) {
                xebVar.e(max);
            }
        }
        int i6 = this.H << 1;
        int i7 = xebVarArr[0].l;
        xeb xebVar2 = xebVarArr[1];
        if (xebVar2 != null) {
            i5 = xebVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.W1(this.I, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yeb.onTouchEvent(android.view.MotionEvent):boolean");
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
            this.L.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        xeb xebVar;
        ueb uebVar;
        ueb uebVar2;
        ueb uebVar3;
        ueb uebVar4;
        xeb[] xebVarArr = this.r;
        xeb xebVar2 = xebVarArr[0];
        if ((xebVar2 != null && (xebVar2.s == drawable || (((uebVar3 = xebVar2.o) != null && uebVar3.j == drawable) || ((uebVar4 = xebVar2.p) != null && uebVar4.j == drawable)))) || ((xebVar = xebVarArr[1]) != null && (xebVar.s == drawable || (((uebVar = xebVar.o) != null && uebVar.j == drawable) || ((uebVar2 = xebVar.p) != null && uebVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
