package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
public final class vz3 extends uz3 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final yz3 o;

    public vz3(yz3 yz3Var, int i, int i2, String str) {
        super(yz3Var);
        float f;
        this.o = yz3Var;
        this.a = i;
        Drawable mutate = yz3Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = yz3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = this.k.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.l = f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = bm.O(45.6f) + this.l;
        this.c = bm.O(36.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        RectF rectF = this.f;
        rectF.set(f, f2, this.b + f, this.c + f2);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        }
        Drawable drawable = this.i;
        int i = 0;
        my3 my3Var = drawable;
        if (drawable == null) {
            my3 f3 = qy3.f(null);
            this.i = f3;
            boolean B = ct8.B(f3);
            my3Var = f3;
            if (B) {
                f3.a = false;
                my3Var = f3;
            }
        }
        if (my3Var != null) {
            float M = bm.M(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + bm.M(18.0f)) - M), (int) (((this.c / 2.0f) + rectF.top) - M), (int) (rectF.left + bm.M(18.0f) + M), (int) ((this.c / 2.0f) + rectF.top + M));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = bm.P;
            rectF2.set(rectF.left + bm.M(18.55f), ((rectF.top + this.c) - bm.M(5.0f)) - bm.M(12.55f), rectF.left + bm.M(29.45f), rectF.left + bm.M(31.0f));
            canvas.drawRoundRect(rectF2, bm.M(6.0f), bm.M(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + bm.M(18.0f)), (int) (((rectF.top + this.c) - bm.M(5.0f)) - bm.M(12.0f)), (int) (rectF.left + bm.M(30.0f)), (int) ((rectF.top + this.c) - bm.M(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        float f4 = rectF.left;
        if (this.i != null) {
            i = 28;
        }
        ps9.m(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (f4 + bm.M(6 + i)) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    public vz3(yz3 yz3Var, CharSequence charSequence) {
        super(yz3Var);
        this.o = yz3Var;
        this.a = (byte) 5;
        TextPaint textPaint = yz3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = bm.O(12.0f) + this.l;
        this.c = bm.O(36.0f);
    }
}
