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
public final class x9f extends View {
    public final uo a;
    public final uo b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final sn h;
    public final int[] n;

    public x9f(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        h63 h63Var = h63.h;
        this.h = new sn(this, 0L, 300L, h63Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        uo uoVar = new uo(true, false, false);
        this.a = uoVar;
        uoVar.n(0.4f, 360L, h63Var);
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.u(-1);
        uoVar.w(nm.O(10.6f));
        uoVar.setCallback(this);
        uoVar.b = 17;
        uo uoVar2 = new uo(true, false, false);
        this.b = uoVar2;
        uoVar2.n(0.2f, 360L, h63Var);
        uoVar2.x(nm.r1("fonts/num.otf"));
        uoVar2.u(-1);
        uoVar2.w(nm.O(8.6f));
        uoVar2.setCallback(this);
        uoVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        uoVar2.a.setXfermode(new PorterDuffXfermode(mode));
        uoVar2.N = nm.q.x;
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
        uo uoVar = this.b;
        uo uoVar2 = this.a;
        if (z2) {
            uoVar2.t("GIF", true, true);
            uoVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            uoVar2.t(str, true, true);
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
                uoVar.t("", true, true);
            } else if (length == 6) {
                uoVar.t("2K", TextUtils.isEmpty(uoVar.i), true);
            } else if (length == 7) {
                uoVar.t("4K", TextUtils.isEmpty(uoVar.i), true);
            } else {
                uoVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(uoVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = emb.B(this.h.e(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(nm.O(1.33f));
        float O = nm.O(21.33f);
        float O2 = nm.O(6.0f);
        uo uoVar = this.a;
        float max = Math.max(O, uoVar.c() + O2);
        float O3 = nm.O(17.33f);
        RectF rectF = nm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, nm.O(4.0f), nm.O(4.0f), paint);
        Rect rect = nm.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        uoVar.setBounds(rect);
        uoVar.C = i;
        uoVar.draw(canvas);
        uo uoVar2 = this.b;
        float c = uoVar2.c() + (nm.O(2.0f) * uoVar2.i());
        float O4 = nm.O(8.33f);
        rect.set((int) ((nm.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - nm.O(14.0f)), (int) (nm.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - nm.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-nm.O(1.33f), -nm.O(1.33f));
        canvas.drawRoundRect(rectF, nm.O(1.66f), nm.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (uoVar2.i() * B));
        canvas.drawRoundRect(rectF, nm.O(1.66f), nm.O(1.66f), paint2);
        rect.offset((int) (-nm.O(1.33f)), 0);
        canvas.save();
        uoVar2.setBounds(rect);
        uoVar2.draw(canvas);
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
