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
public final class wp0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final k0c c;
    public final wja d;
    public final dxb e;
    public final dxb f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public wp0(Context context, int i, k0c k0cVar, wja wjaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = k0cVar;
        this.d = wjaVar;
        dxb dxbVar = new dxb(wi6.M0(2131753055, null), 14.0f, bm.o());
        this.e = dxbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dxbVar.a();
        dxb dxbVar2 = new dxb("", 13.0f, null);
        this.f = dxbVar2;
        dxbVar2.l(4);
        dxbVar2.a();
        this.g = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = o40.e(context, 2131230874);
        this.h = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        k0c k0cVar = this.c;
        if (p0c.g1(k0cVar)) {
            int u0 = p0c.u0(p0c.za, k0cVar);
            i = p0c.u0(p0c.Aa, k0cVar);
            i2 = u0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.l;
        Drawable drawable = this.h;
        Drawable drawable2 = this.g;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.l = i;
            int i4 = this.l;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.l, mode));
        }
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + bm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), bm.M(35.0f), bm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - bm.M(20.0f));
        int M = bm.M(15.0f);
        drawable2.setBounds(centerX, M, bm.M(40.0f) + centerX, bm.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, bm.M(70.0f));
        canvas.translate(0.0f, bm.M(14.0f));
        float centerX2 = rectF.centerX();
        dxb dxbVar = this.e;
        this.e.c(centerX2 - (dxbVar.j() / 2.0f), dxbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, dxbVar.h());
        canvas.translate(0.0f, bm.M(4.0f));
        float centerX3 = rectF.centerX();
        dxb dxbVar2 = this.f;
        this.f.c(centerX3 - (dxbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, dxbVar2.h());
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
