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
public final class vxc extends View {
    public final jo a;
    public final jo b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final hn h;
    public final int[] n;

    public vxc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        i83 i83Var = i83.h;
        this.h = new hn(this, 0L, 300L, i83Var);
        this.n = new int[]{144, 240, 360, 480, 720, 1080, 1440, 2160};
        jo joVar = new jo(true, false, false);
        this.a = joVar;
        joVar.n(0.4f, 360L, i83Var);
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.u(-1);
        joVar.w(cm.O(10.6f));
        joVar.setCallback(this);
        joVar.b = 17;
        jo joVar2 = new jo(true, false, false);
        this.b = joVar2;
        joVar2.n(0.2f, 360L, i83Var);
        joVar2.x(cm.q1("fonts/num.otf"));
        joVar2.u(-1);
        joVar2.w(cm.O(8.6f));
        joVar2.setCallback(this);
        joVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        joVar2.a.setXfermode(new PorterDuffXfermode(mode));
        joVar2.N = cm.q.x;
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
        jo joVar = this.b;
        jo joVar2 = this.a;
        if (z2) {
            joVar2.t("GIF", true, true);
            joVar.t("", true, true);
        } else {
            if (i >= 720) {
                str = "HD";
            } else {
                str = "SD";
            }
            joVar2.t(str, true, true);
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
                joVar.t("", true, true);
            } else if (length == 6) {
                joVar.t("2K", TextUtils.isEmpty(joVar.i), true);
            } else if (length == 7) {
                joVar.t("4K", TextUtils.isEmpty(joVar.i), true);
            } else {
                joVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(joVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float B = cyb.B(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(cm.O(1.33f));
        float O = cm.O(21.33f);
        float O2 = cm.O(6.0f);
        jo joVar = this.a;
        float max = Math.max(O, joVar.c() + O2);
        float O3 = cm.O(17.33f);
        RectF rectF = cm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, cm.O(4.0f), cm.O(4.0f), paint);
        Rect rect = cm.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        joVar.setBounds(rect);
        joVar.C = i;
        joVar.draw(canvas);
        jo joVar2 = this.b;
        float c = joVar2.c() + (cm.O(2.0f) * joVar2.i());
        float O4 = cm.O(8.33f);
        rect.set((int) ((cm.O(16.0f) + (getWidth() / 2.0f)) - c), (int) ((getHeight() / 2.0f) - cm.O(14.0f)), (int) (cm.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - cm.O(14.0f)) + O4));
        rectF.set(rect);
        rectF.inset(-cm.O(1.33f), -cm.O(1.33f));
        canvas.drawRoundRect(rectF, cm.O(1.66f), cm.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        rectF.set(rect);
        Paint paint2 = this.d;
        paint2.setAlpha((int) (joVar2.i() * B));
        canvas.drawRoundRect(rectF, cm.O(1.66f), cm.O(1.66f), paint2);
        rect.offset((int) (-cm.O(1.33f)), 0);
        canvas.save();
        joVar2.setBounds(rect);
        joVar2.draw(canvas);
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
