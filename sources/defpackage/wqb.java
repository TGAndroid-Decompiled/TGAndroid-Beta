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
public final class wqb extends View implements u6c {
    private Path H;
    public final boolean I;
    public int J;
    public int K;
    public float L;
    public boolean M;
    public ValueAnimator N;
    public final xqb O;
    public final PorterDuffColorFilter a;
    public boolean b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public float h;
    public float n;
    public final vqb[] r;
    public int s;
    public StaticLayout w;
    public float x;
    public boolean y;

    public wqb(xqb xqbVar, Context context) {
        super(context);
        this.O = xqbVar;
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
        vqb[] vqbVarArr = {new vqb(this), null};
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
            if (xo6.a0) {
                alignment = ekb.a();
            } else {
                Layout.Alignment[] alignmentArr = ekb.a;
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

    public final void b(CharSequence charSequence, sqb sqbVar, sqb sqbVar2, boolean z, boolean z2) {
        boolean z3;
        if (charSequence == null) {
            charSequence = "";
        }
        vqb[] vqbVarArr = this.r;
        CharSequence charSequence2 = vqbVarArr[0].n;
        Pattern pattern = x57.X1;
        if (charSequence2 == null || !TextUtils.equals(charSequence2, charSequence)) {
            z3 = false;
        } else {
            z3 = x57.N(x57.e0(hwc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence2)}, true, true), x57.e0(hwc.w0).Z(new CharSequence[]{new SpannableStringBuilder(charSequence)}, true, true));
        }
        if (z3) {
            vqb vqbVar = vqbVarArr[0];
            if (vqbVar.o == sqbVar && vqbVar.p == sqbVar2) {
                vqbVar.q = z;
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
            if (vqbVarArr[1] == null) {
                vqbVarArr[1] = new vqb(this);
            }
            vqb vqbVar2 = vqbVarArr[1];
            vqb vqbVar3 = vqbVarArr[0];
            vqbVar2.g(vqbVar3.n, vqbVar3.o, vqbVar3.p);
            vqb vqbVar4 = vqbVarArr[1];
            vqb vqbVar5 = vqbVarArr[0];
            vqbVar4.q = vqbVar5.q;
            vqbVar4.r.f(true, vqbVar5.r.c);
            vqbVarArr[0].g(charSequence, sqbVar, sqbVar2);
            vqb vqbVar6 = vqbVarArr[0];
            vqbVar6.q = z;
            vqbVar6.r.f(true, 0.0f);
            this.L = 1.0f;
            ValueAnimator valueAnimator2 = this.N;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.M = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L, 0.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new mia(this, (byte) 28));
            this.N.addListener(new qib(this, (byte) 7));
            this.N.setDuration(180L);
            this.N.setInterpolator(m93.g);
            this.N.start();
            return;
        }
        vqbVarArr[0].g(charSequence, sqbVar, sqbVar2);
        vqbVarArr[0].q = z;
        invalidate();
        this.L = 0.0f;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public float getAnimatedHeight() {
        int i = this.K << 1;
        vqb[] vqbVarArr = this.r;
        int i2 = 0;
        int i3 = vqbVarArr[0].l;
        vqb vqbVar = vqbVarArr[1];
        if (vqbVar != null) {
            i2 = vqbVar.l;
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
        vqb vqbVar = this.r[0];
        wqb wqbVar = vqbVar.v;
        co.release(wqbVar, vqbVar.d);
        co.release(wqbVar, vqbVar.f);
        if (vqbVar.h == null) {
            return;
        }
        while (true) {
            tqb[] tqbVarArr = vqbVar.h;
            if (i < tqbVarArr.length) {
                tqb tqbVar = tqbVarArr[i];
                if (tqbVar != null) {
                    co.release(wqbVar, tqbVar.a);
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
        vqb[] vqbVarArr = this.r;
        vqbVarArr[0].b(canvas2, 1.0f - this.L);
        vqb vqbVar = vqbVarArr[1];
        if (vqbVar != null) {
            vqbVar.b(canvas2, this.L);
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
        vqb[] vqbVarArr = this.r;
        int i5 = 0;
        if (i4 != i3) {
            this.s = i3;
            int max = Math.max(0, View.MeasureSpec.getSize(i) - (this.J << 1));
            vqbVarArr[0].e(max);
            vqb vqbVar = vqbVarArr[1];
            if (vqbVar != null) {
                vqbVar.e(max);
            }
        }
        int i6 = this.K << 1;
        int i7 = vqbVarArr[0].l;
        vqb vqbVar2 = vqbVarArr[1];
        if (vqbVar2 != null) {
            i5 = vqbVar2.l;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.Y1(this.L, i7, i5) + i6, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqb.onTouchEvent(android.view.MotionEvent):boolean");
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
        vqb vqbVar;
        sqb sqbVar;
        sqb sqbVar2;
        sqb sqbVar3;
        sqb sqbVar4;
        vqb[] vqbVarArr = this.r;
        vqb vqbVar2 = vqbVarArr[0];
        if ((vqbVar2 != null && (vqbVar2.s == drawable || (((sqbVar3 = vqbVar2.o) != null && sqbVar3.j == drawable) || ((sqbVar4 = vqbVar2.p) != null && sqbVar4.j == drawable)))) || ((vqbVar = vqbVarArr[1]) != null && (vqbVar.s == drawable || (((sqbVar = vqbVar.o) != null && sqbVar.j == drawable) || ((sqbVar2 = vqbVar.p) != null && sqbVar2.j == drawable))))) {
            return true;
        }
        return super.verifyDrawable(drawable);
    }
}
