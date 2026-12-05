package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class z76 extends View {
    public final LimitPreviewView E;
    Path a;
    public final CornerPathEffect b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public SpannableStringBuilder f;
    public final ArrayList h;
    public StaticLayout n;
    public boolean r;
    public float s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public z76(LimitPreviewView limitPreviewView, Context context) {
        super(context);
        this.E = limitPreviewView;
        this.a = new Path();
        this.b = new CornerPathEffect(pl.M(6.0f));
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.h = new ArrayList();
        Paint paint = new Paint();
        this.x = paint;
        Paint paint2 = new Paint();
        this.y = paint2;
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(22.0f));
        textPaint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
    }

    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i < arrayList.size()) {
                if (((y76) arrayList.get(i)).f != null) {
                    return;
                }
                i++;
            } else {
                arrayList.clear();
                this.r = false;
                invalidate();
                return;
            }
        }
    }

    public final void b() {
        int measuredHeight = getMeasuredHeight() - pl.M(8.0f);
        float measuredWidth = getMeasuredWidth() * this.s;
        float i = Utilities.i(pl.M(8.0f) + measuredWidth, getMeasuredWidth(), 0.0f);
        float f = 10.0f;
        float i2 = Utilities.i(pl.M(10.0f) + measuredWidth, getMeasuredWidth(), pl.M(24.0f));
        if (this.s >= 0.7f) {
            f = 24.0f;
        }
        float i3 = Utilities.i(measuredWidth - pl.M(f), getMeasuredWidth(), 0.0f);
        float i4 = Utilities.i(measuredWidth - pl.M(8.0f), getMeasuredWidth(), 0.0f);
        this.a.rewind();
        float f2 = measuredHeight;
        float f3 = f2 - (f2 / 2.0f);
        this.a.moveTo(i3, f3 - pl.M(2.0f));
        this.a.lineTo(i3, f2);
        this.a.lineTo(i4, f2);
        this.a.lineTo(measuredWidth, pl.M(8.0f) + measuredHeight);
        if (this.s < 0.7f) {
            this.a.lineTo(i, f2);
        }
        this.a.lineTo(i2, f2);
        this.a.lineTo(i2, f3 - pl.M(2.0f));
        this.a.close();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float globalXOffset;
        Paint e;
        float globalXOffset2;
        int measuredHeight = getMeasuredHeight() - pl.M(8.0f);
        LimitPreviewView limitPreviewView = this.E;
        Paint paint = limitPreviewView.L;
        if (limitPreviewView.K) {
            measuredHeight = getMeasuredHeight();
            qr8 d = qr8.d();
            int measuredWidth = limitPreviewView.getMeasuredWidth();
            int measuredHeight2 = limitPreviewView.getMeasuredHeight();
            globalXOffset2 = limitPreviewView.getGlobalXOffset();
            d.f(globalXOffset2 - getX(), -getTop(), measuredWidth, measuredHeight2);
            RectF rectF = pl.P;
            rectF.set(0.0f, pl.M(3.0f), getMeasuredWidth(), measuredHeight - pl.M(3.0f));
            float f = measuredHeight / 2.0f;
            qr8 d2 = qr8.d();
            Paint paint2 = d2.c;
            if (paint2 == null) {
                paint2 = new Paint(1);
                d2.c = paint2;
            }
            paint2.setColor(lvb.w0(null, lvb.Fi, false));
            canvas.drawRoundRect(rectF, f, f, d2.c);
        } else {
            if (this.w) {
                this.w = false;
                b();
            }
            qr8 d3 = qr8.d();
            int measuredWidth2 = limitPreviewView.getMeasuredWidth();
            int measuredHeight3 = limitPreviewView.getMeasuredHeight();
            globalXOffset = limitPreviewView.getGlobalXOffset();
            d3.f(globalXOffset - getX(), -getTop(), measuredWidth2, measuredHeight3);
            RectF rectF2 = pl.P;
            float f2 = measuredHeight;
            rectF2.set(0.0f, 0.0f, getMeasuredWidth(), f2);
            float f3 = f2 / 2.0f;
            boolean z = limitPreviewView.S;
            TextPaint textPaint = this.c;
            if (z) {
                e = paint;
            } else if (limitPreviewView.e()) {
                e = textPaint;
            } else {
                e = qr8.d().e();
            }
            canvas.drawRoundRect(rectF2, f3, f3, e);
            Paint e2 = qr8.d().e();
            CornerPathEffect cornerPathEffect = this.b;
            e2.setPathEffect(cornerPathEffect);
            if (limitPreviewView.e()) {
                textPaint.setPathEffect(cornerPathEffect);
            }
            Path path = this.a;
            if (!limitPreviewView.S) {
                if (limitPreviewView.e()) {
                    paint = textPaint;
                } else {
                    paint = qr8.d().e();
                }
            }
            canvas.drawPath(path, paint);
            qr8.d().e().setPathEffect(null);
            if (limitPreviewView.e()) {
                textPaint.setPathEffect(null);
            }
            if (limitPreviewView.e0) {
                invalidate();
            }
        }
        int i = measuredHeight;
        if (limitPreviewView.e()) {
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.x, 31);
        }
        float measuredWidth3 = (getMeasuredWidth() - this.e) / 2.0f;
        float height = (i - this.d.getHeight()) / 2.0f;
        if (!this.r) {
            if (this.d != null) {
                canvas.save();
                canvas.translate(measuredWidth3, height);
                this.d.draw(canvas);
                canvas.restore();
            }
        } else {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - pl.M(8.0f));
            if (this.n != null) {
                canvas.save();
                canvas.translate(measuredWidth3, height);
                this.n.draw(canvas);
                canvas.restore();
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.h;
                if (i2 >= arrayList.size()) {
                    break;
                }
                y76 y76Var = (y76) arrayList.get(i2);
                canvas.save();
                boolean z2 = y76Var.a;
                ArrayList arrayList2 = y76Var.b;
                if (z2) {
                    canvas.translate(y76Var.e + measuredWidth3, ((i * y76Var.c) + height) - ((1 - arrayList2.size()) * i));
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        canvas.translate(0.0f, -i);
                        ((StaticLayout) arrayList2.get(i3)).draw(canvas);
                    }
                } else {
                    boolean z3 = y76Var.d;
                    float f4 = y76Var.e;
                    float f5 = y76Var.c;
                    float f6 = f4 + measuredWidth3;
                    if (z3) {
                        canvas.translate(f6, (height - ((i * 10) * f5)) + ((10 - arrayList2.size()) * i));
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            canvas.translate(0.0f, i);
                            ((StaticLayout) arrayList2.get(i4)).draw(canvas);
                        }
                    } else {
                        canvas.translate(f6, (((i * 10) * f5) + height) - ((10 - arrayList2.size()) * i));
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            canvas.translate(0.0f, -i);
                            ((StaticLayout) arrayList2.get(i5)).draw(canvas);
                        }
                    }
                }
                canvas.restore();
                i2++;
            }
            canvas.restore();
        }
        if (limitPreviewView.e()) {
            canvas.restore();
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.y, 31);
            canvas.drawRect(pl.M(12.0f), pl.M(10.0f), getMeasuredWidth() - pl.M(12.0f), getMeasuredHeight() - pl.M(10.0f), ((jp0) ((bh0) limitPreviewView.f0).b).v0(getX(), getY()));
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = this.f;
        TextPaint textPaint = this.c;
        this.e = ok5.h(spannableStringBuilder, textPaint);
        this.d = new StaticLayout(this.f, textPaint, pl.M(12.0f) + ((int) this.e), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.e = 0.0f;
        int i3 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            float f = this.e;
            if (i3 < lineCount) {
                this.e = Math.max(f, this.d.getLineWidth(i3));
                i3++;
            } else {
                setMeasuredDimension((int) (f + getPaddingRight() + getPaddingLeft()), pl.M(8.0f) + pl.M(44.0f));
                b();
                return;
            }
        }
    }

    @Override
    public final void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
            invalidate();
        }
    }
}
