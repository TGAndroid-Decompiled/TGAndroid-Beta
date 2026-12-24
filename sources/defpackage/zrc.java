package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
public final class zrc extends View {
    public final io a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final gn h;
    public final int[] n;

    public zrc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        a73 a73Var = a73.h;
        this.h = new gn(this, 0L, 300L, a73Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        io ioVar = new io(true, false, false);
        this.a = ioVar;
        ioVar.n(0.4f, 360L, a73Var);
        ioVar.x(bm.r1("fonts/num.otf"));
        ioVar.u(-1);
        ioVar.w(bm.O(10.6f));
        ioVar.setCallback(this);
        ioVar.b = 17;
        io ioVar2 = new io(true, false, false);
        this.b = ioVar2;
        ioVar2.n(0.2f, 360L, a73Var);
        ioVar2.x(bm.r1("fonts/num.otf"));
        ioVar2.u(-1);
        ioVar2.w(bm.O(8.6f));
        ioVar2.setCallback(this);
        ioVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ioVar2.a.setXfermode(new PorterDuffXfermode(mode));
        ioVar2.N = bm.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        boolean z3;
        String str;
        if (z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f = z3;
        io ioVar = this.b;
        io ioVar2 = this.a;
        if (z2) {
            ioVar2.t("GIF", true, true);
            ioVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            ioVar2.t(str, true, true);
            int[] iArr = this.n;
            int length = iArr.length - 1;
            while (true) {
                if (length >= 0) {
                    if (i >= iArr[length]) {
                        break;
                    }
                    length--;
                } else {
                    length = -1;
                    break;
                }
            }
            if (length < 0) {
                ioVar.t("", true, true);
            } else if (length == 6) {
                ioVar.t("2K", TextUtils.isEmpty(ioVar.i), true);
            } else if (length == 7) {
                ioVar.t("4K", TextUtils.isEmpty(ioVar.i), true);
            } else {
                ioVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(ioVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = m0c.B(this.h.e(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(bm.O(1.33f));
        float O = bm.O(21.33f);
        float O2 = bm.O(6.0f);
        io ioVar = this.a;
        float max = Math.max(O, ioVar.c() + O2);
        float O3 = bm.O(17.33f);
        RectF rectF = bm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, bm.O(4.0f), bm.O(4.0f), paint);
        Rect rect = bm.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        ioVar.setBounds(rect);
        ioVar.C = i;
        ioVar.draw(canvas);
        io ioVar2 = this.b;
        float c = ioVar2.c() + (bm.O(2.0f) * ioVar2.i());
        float O4 = bm.O(8.33f);
        rect.set((int) ((bm.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - bm.O(14.0f)), (int) (bm.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - bm.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-bm.O(1.33f), -bm.O(1.33f));
        canvas.drawRoundRect(rectF, bm.O(1.66f), bm.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (ioVar2.i() * B));
        canvas.drawRoundRect(rectF, bm.O(1.66f), bm.O(1.66f), paint2);
        rect.offset((int) (-bm.O(1.33f)), 0);
        canvas.save();
        ioVar2.setBounds(rect);
        ioVar2.draw(canvas);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    public void setPhotoState(boolean z) {
        String str;
        this.f = false;
        if (z) {
            str = "HD";
        } else {
            str = "SD";
        }
        this.a.t(str, true, true);
        this.b.t("", false, true);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.a != drawable && this.b != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
