package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class wuc extends uk5 {
    public final byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public wuc(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.m1 = new d99[2];
        this.n1 = new int[2];
        q(true);
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.U = true;
        this.e = true;
        n(8.0f, 6.0f, 10.0f, 6.0f);
        this.v0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < 2; i3++) {
            d99[] d99VarArr = (d99[]) this.m1;
            if (i3 == 0) {
                i = 2131624289;
            } else {
                i = 2131624288;
            }
            d99VarArr[i3] = new d99(i, ul.M(24.0f), ul.M(24.0f));
            ((d99[]) this.m1)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new oi2(((d99[]) this.m1)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749046;
            }
            spannableStringBuilder.append((CharSequence) fg6.M0(i2, null));
        }
        u(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                irc ircVar = (irc) this.n1;
                paint.setShader(ircVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), ircVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (ircVar.e) {
                    paint.setShader(((Paint) ircVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
                }
                canvas.restore();
                return;
            default:
                super.c(canvas, f);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.l1) {
            case 0:
                ((irc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                d99[] d99VarArr = (d99[]) this.m1;
                if ((d99VarArr != null && (drawable == d99VarArr[0] || drawable == d99VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public wuc(Activity activity, int i, irc ircVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = ircVar;
        ircVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
