package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.ActionBar.a;
public final class wt8 extends View {
    public final Paint a;
    public final hp b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final hp h;
    public String n;
    public boolean r;
    public final go s;
    public boolean w;
    public int x;

    public wt8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        d93 d93Var = d93.h;
        this.s = new go(this, 0L, 350L, d93Var);
        paint.setColor(2130706432);
        hp hpVar = new hp(false, true, true);
        this.b = hpVar;
        hpVar.n(0.3f, 320L, d93Var);
        hpVar.u(-1);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.setCallback(this);
        hpVar.t("0", true, true);
        Point point = an.q;
        hpVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setTypeface(an.o());
        c();
        hp hpVar2 = new hp(false, true, true);
        this.h = hpVar2;
        hpVar2.n(0.3f, 320L, d93Var);
        hpVar2.u(-1);
        hpVar2.w(an.M(14.0f));
        hpVar2.x(an.o());
        hpVar2.setCallback(this);
        hpVar2.t("0", true, true);
        hpVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        int i3;
        boolean z2;
        boolean z3 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (qo6.D0().B != null && !TextUtils.equals(this.n, qo6.D0().B.c)) {
            c();
        }
        if (qo6.a0) {
            i3 = max2;
        } else {
            i3 = max;
        }
        String format = String.format("%d", Integer.valueOf(i3));
        if (z && !this.w && !qo6.a0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.t(format, z2, true);
        if (!qo6.a0) {
            max = max2;
        }
        String format2 = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !qo6.a0) {
            z3 = true;
        }
        this.h.t(format2, z3, true);
        this.w = !z;
    }

    public final void c() {
        this.n = qo6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(qo6.M0(2131747394, null).replace("%1$d", "").replace("%2$d", ""), this.c, an.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() >= 1) {
            this.e = this.d.getLineWidth(0);
            this.f = this.d.getLineDescent(0);
            return;
        }
        this.e = 0.0f;
        this.f = 0.0f;
    }

    public final void d(boolean z, boolean z2) {
        float f;
        if (this.r != z) {
            this.r = z;
            if (!z) {
                this.w = true;
            }
            if (!z2) {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.s.f(true, f);
            }
            invalidate();
        }
    }

    @Override
    public final boolean isShown() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.s.f(false, f);
        if (f2 <= 0.0f) {
            return;
        }
        hp hpVar = this.b;
        float c = hpVar.c() + this.e;
        hp hpVar2 = this.h;
        float c2 = hpVar2.c() + c + an.M(18.0f);
        float f3 = ((1.0f - f2) * (-an.M(8.0f))) + this.x;
        RectF rectF = an.P;
        rectF.set((getWidth() - c2) / 2.0f, an.O(10.0f) + f3, (getWidth() + c2) / 2.0f, an.O(33.0f) + f3);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f2));
        canvas.drawRoundRect(rectF, an.O(12.0f), an.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + an.M(9.0f), f3 + an.M(9.5f));
        hpVar.setBounds(0, 0, (int) hpVar.c(), an.M(23.0f));
        int i = (int) (f2 * 255.0f);
        hpVar.C = i;
        hpVar.draw(canvas);
        canvas.translate(hpVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (an.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        hpVar2.setBounds(0, 0, (int) hpVar2.c(), an.M(23.0f));
        hpVar2.C = i;
        hpVar2.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + an.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(43.0f) + this.x, 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
