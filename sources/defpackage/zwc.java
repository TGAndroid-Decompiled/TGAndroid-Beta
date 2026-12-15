package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class zwc extends sm5 {
    public final byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public zwc(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.m1 = new ab9[2];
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
            ab9[] ab9VarArr = (ab9[]) this.m1;
            if (i3 == 0) {
                i = 2131624289;
            } else {
                i = 2131624288;
            }
            ab9VarArr[i3] = new ab9(i, bm.M(24.0f), bm.M(24.0f));
            ((ab9[]) this.m1)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ej2(((ab9[]) this.m1)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131749019;
            } else {
                i2 = 2131749020;
            }
            spannableStringBuilder.append((CharSequence) fi6.M0(i2, null));
        }
        u(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                ktc ktcVar = (ktc) this.n1;
                paint.setShader(ktcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), ktcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (ktcVar.e) {
                    paint.setShader(((Paint) ktcVar.d.a).getShader());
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
                ((ktc) this.n1).d(getX(), getY());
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
                ab9[] ab9VarArr = (ab9[]) this.m1;
                if ((ab9VarArr != null && (drawable == ab9VarArr[0] || drawable == ab9VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public zwc(Activity activity, int i, ktc ktcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = ktcVar;
        ktcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
