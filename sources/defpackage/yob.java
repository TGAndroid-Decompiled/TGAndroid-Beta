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
public final class yob extends View implements s4c {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final zob O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final xob[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public yob(zob zobVar, Context context) {
        super(context);
        this.O = zobVar;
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
        xob[] xobVarArr = {new xob(this), null};
        textPaint.setColor(-1);
        textPaint.linkColor = -1;
        textPaint.setTextSize(cm.M(15.0f));
        textPaint2.setColor(-1);
        textPaint2.setTypeface(cm.o());
        textPaint2.setTextSize(cm.M(16.0f));
        paint.setColor(-16777216);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, cm.M(16.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public static StaticLayout a(int i, TextPaint textPaint, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT >= 24) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setBreakStrategy(0).setHyphenationFrequency(0);
            if (on6.a0) {
                alignment = gib.a();
            } else {
                Layout.Alignment[] alignmentArr = gib.a;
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

    public final void b(CharSequence charSequence, uob uobVar, uob uobVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        xob[] xobVarArr = this.r;
        CharSequence charSequence2 = xobVarArr[0].n;
        Pattern pattern = l47.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = l47.M(l47.d0(ztc.w0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), l47.d0(ztc.w0).Y(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            xob xobVar = xobVarArr[0];
            if (xobVar.o == uobVar && xobVar.p == uobVar2) {
                xobVar.q = z;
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
            if (xobVarArr[1] == null) {
                xobVarArr[1] = new xob(this);
            }
            xob xobVar2 = xobVarArr[1];
            xob xobVar3 = xobVarArr[0];
            xobVar2.g(xobVar3.n, xobVar3.o, xobVar3.p);
            xob xobVar4 = xobVarArr[1];
            xob xobVar5 = xobVarArr[0];
            xobVar4.q = xobVar5.q;
            xobVar4.r.e(true, xobVar5.r.c);
            xobVarArr[0].g(charSequence, uobVar, uobVar2);
            xob xobVar6 = xobVarArr[0];
            xobVar6.q = z;
            xobVar6.r.e(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new vha(this, (byte) 27));
            this.N.addListener(new ckb(this, (byte) 5));
            this.N.setDuration(180L);
            this.N.setInterpolator(i83.g);
            this.N.start();
            return;
        }
        xobVarArr[0].g(charSequence, uobVar, uobVar2);
        xobVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yob.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        xob[] xobVarArr = this.r;
        int i2 = 0;
        int i3 = xobVarArr[0].l;
        xob xobVar = xobVarArr[1];
        if (xobVar != null) {
            i2 = xobVar.l;
        }
        return cm.X1(this.L, i3, i2) + i;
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
        xob xobVar = this.r[0];
        yob yobVar = xobVar.v;
        cn.release(yobVar, xobVar.d);
        cn.release(yobVar, xobVar.f);
        if (xobVar.h == null) {
            return;
        }
        while (true) {
            vob[] vobVarArr = xobVar.h;
            if (i < vobVarArr.length) {
                vob vobVar = vobVarArr[i];
                if (vobVar != null) {
                    cn.release(yobVar, vobVar.a);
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
        xob[] xobVarArr = this.r;
        xobVarArr[0].b(canvas2, 1.0f - this.L);
        xob xobVar = xobVarArr[1];
        if (xobVar != null) {
            xobVar.b(canvas2, this.L);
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
            canvas2.translate(this.n - cm.M(32.0f), scrollY);
            canvas2.drawRect(0.0f, 0.0f, cm.M(32.0f), this.w.getHeight() + this.K, paint);
            canvas2.restore();
            canvas2.drawRect(this.n - cm.M(16.0f), scrollY, getMeasuredWidth(), this.w.getHeight() + scrollY + this.K, paint2);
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
        this.J = cm.M(16.0f);
        this.K = cm.M(8.0f);
        int i4 = this.s;
        xob[] xobVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            xobVarArr[0].e(max);
            xob xobVar = xobVarArr[1];
            if (xobVar != null) {
                xobVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = xobVarArr[0].l;
        xob xobVar2 = xobVarArr[1];
        if (xobVar2 != null) {
            i5 = xobVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.X1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yob.onTouchEvent(android.view.MotionEvent):boolean");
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
        xob xobVar;
        uob uobVar;
        uob uobVar2;
        uob uobVar3;
        uob uobVar4;
        xob[] xobVarArr = this.r;
        xob xobVar2 = xobVarArr[0];
        if ((xobVar2 != null && (xobVar2.s == drawable || (((uobVar3 = xobVar2.o) != null && uobVar3.j == drawable) || ((uobVar4 = xobVar2.p) != null && uobVar4.j == drawable)))) || ((xobVar = xobVarArr[1]) != null && (xobVar.s == drawable || (((uobVar = xobVar.o) != null && uobVar.j == drawable) || ((uobVar2 = xobVar.p) != null && uobVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
