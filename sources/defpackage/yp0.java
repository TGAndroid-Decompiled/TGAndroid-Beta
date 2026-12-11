package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class yp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final ewb c;
    public final ysb d;
    public final ysb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public yp0(int i, ewb ewbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = ewbVar;
        ysb ysbVar = new ysb(jh6.M0(2131753055, null), 14.0f, am.o());
        this.d = ysbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar.a();
        ysb ysbVar2 = new ysb("", 13.0f, null);
        this.e = ysbVar2;
        ysbVar2.l(4);
        ysbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = j10.e(context, 2131230874);
        this.g = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        boolean d1;
        ewb ewbVar = this.c;
        if (jwb.i1(ewbVar)) {
            int w0 = jwb.w0(jwb.Fa, ewbVar);
            i = jwb.w0(jwb.Ga, ewbVar);
            i2 = w0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.k;
        Drawable drawable = this.g;
        Drawable drawable2 = this.f;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.k = i;
            int i4 = this.k;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.k, mode));
        }
        Paint V0 = jwb.V0("paintChatActionBackground", ewbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), V0);
        if (ewbVar != null) {
            d1 = ewbVar.h();
        } else {
            d1 = jwb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), jwb.V0("paintChatActionBackgroundDarken", ewbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + am.M(17.0f));
        canvas.drawCircle(rectF.centerX(), am.M(35.0f), am.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - am.M(20.0f));
        int M = am.M(15.0f);
        drawable2.setBounds(centerX, M, am.M(40.0f) + centerX, am.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, am.M(70.0f));
        canvas.translate(0.0f, am.M(14.0f));
        float centerX2 = rectF.centerX();
        ysb ysbVar = this.d;
        this.d.c(centerX2 - (ysbVar.j() / 2.0f), ysbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, ysbVar.h());
        canvas.translate(0.0f, am.M(4.0f));
        float centerX3 = rectF.centerX();
        ysb ysbVar2 = this.e;
        this.e.c(centerX3 - (ysbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, ysbVar2.h());
        canvas.translate(0.0f, am.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - am.M(10.0f)), 0, (int) (rectF.centerX() + am.M(10.0f)), am.M(20.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.set(rect);
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
