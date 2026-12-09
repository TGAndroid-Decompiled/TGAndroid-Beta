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
public final class xp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final iwb c;
    public final dtb d;
    public final dtb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public xp0(int i, iwb iwbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = iwbVar;
        dtb dtbVar = new dtb(kh6.M0(2131753054, null), 14.0f, bm.o());
        this.d = dtbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar.a();
        dtb dtbVar2 = new dtb("", 13.0f, null);
        this.e = dtbVar2;
        dtbVar2.l(4);
        dtbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = k10.e(context, 2131230874);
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
        iwb iwbVar = this.c;
        if (nwb.i1(iwbVar)) {
            int w0 = nwb.w0(nwb.Fa, iwbVar);
            i = nwb.w0(nwb.Ga, iwbVar);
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
        Paint V0 = nwb.V0("paintChatActionBackground", iwbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), V0);
        if (iwbVar != null) {
            d1 = iwbVar.h();
        } else {
            d1 = nwb.d1();
        }
        if (d1) {
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), nwb.V0("paintChatActionBackgroundDarken", iwbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + bm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), bm.M(35.0f), bm.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - bm.M(20.0f));
        int M = bm.M(15.0f);
        drawable2.setBounds(centerX, M, bm.M(40.0f) + centerX, bm.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, bm.M(70.0f));
        canvas.translate(0.0f, bm.M(14.0f));
        float centerX2 = rectF.centerX();
        dtb dtbVar = this.d;
        this.d.c(centerX2 - (dtbVar.j() / 2.0f), dtbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, dtbVar.h());
        canvas.translate(0.0f, bm.M(4.0f));
        float centerX3 = rectF.centerX();
        dtb dtbVar2 = this.e;
        this.e.c(centerX3 - (dtbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, dtbVar2.h());
        canvas.translate(0.0f, bm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - bm.M(10.0f)), 0, (int) (rectF.centerX() + bm.M(10.0f)), bm.M(20.0f));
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
