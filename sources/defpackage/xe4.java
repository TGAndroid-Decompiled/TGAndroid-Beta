package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class xe4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public int d;
    public int e;
    public qnb[] f;
    public RectF[] h;
    public float n;
    public m58 r;
    public int s;

    public xe4(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = -1;
        this.e = -1;
        this.s = -1;
    }

    public final void a(float f, int i, int i2, Canvas canvas) {
        qnb[] qnbVarArr = this.f;
        int length = qnbVarArr.length;
        int i3 = 0;
        float f2 = f;
        while (i3 < length) {
            qnb qnbVar = qnbVarArr[i3];
            int i4 = i2;
            qnbVar.c(f2, i / 2.0f, 1.0f, i4, canvas);
            f2 += qnbVar.j() + hm.L(24.0f);
            i3++;
            i2 = i4;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.f == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f2 = 4.0f;
        int L = hm.L(4.0f) + mk9.y(24.0f, this.f.length, hm.L(4.0f));
        int i = 0;
        while (true) {
            qnb[] qnbVarArr = this.f;
            if (i >= qnbVarArr.length) {
                break;
            }
            L = (int) (qnbVarArr[i].j() + L);
            i++;
        }
        float L2 = (height - hm.L(36.0f)) / 2.0f;
        float L3 = (hm.L(36.0f) + height) / 2.0f;
        float f3 = (width - L) / 2.0f;
        float L4 = hm.L(16.0f) + f3;
        RectF rectF = hm.P;
        rectF.set(f3, L2, L + f3, L3);
        canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), this.a);
        float L5 = f3 + hm.L(16.0f);
        int i2 = 0;
        while (i2 < this.f.length) {
            this.h[i2].set(L5 - hm.L(16.0f), L2, this.f[i2].j() + L5 + hm.L(16.0f), L3);
            L5 += this.f[i2].j() + hm.L(24.0f);
            i2++;
            f2 = f2;
        }
        hm.L(f2);
        int j = Utilities.j((int) Math.floor(this.n), this.f.length - 1, 0);
        int j2 = Utilities.j((int) Math.ceil(this.n), this.f.length - 1, 0);
        float L6 = this.h[j].left + hm.L(f);
        float L7 = this.h[j2].left + hm.L(f);
        float f4 = this.n;
        float R1 = hm.R1(L6, L7, (float) (f4 - Math.floor(f4)));
        float L8 = this.h[j].right - hm.L(f);
        float L9 = this.h[j2].right - hm.L(f);
        float f5 = this.n;
        float R12 = hm.R1(L8, L9, (float) (f5 - Math.floor(f5)));
        RectF rectF2 = hm.P;
        rectF2.set(R1, (height - hm.L(28.0f)) / 2.0f, R12, (hm.L(28.0f) + height) / 2.0f);
        this.c.rewind();
        this.c.addRoundRect(rectF2, hm.L(15.0f), hm.L(15.0f), Path.Direction.CW);
        canvas.drawRoundRect(rectF2, hm.L(15.0f), hm.L(15.0f), this.b);
        a(L4, height, this.d, canvas);
        canvas.save();
        canvas.clipPath(this.c);
        a(L4, height, this.e, canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        is1 is1Var;
        int i = 0;
        if (this.f == null || this.h == null) {
            return false;
        }
        while (true) {
            RectF[] rectFArr = this.h;
            if (i < rectFArr.length) {
                if (rectFArr[i].contains(motionEvent.getX(), motionEvent.getY())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0 && i != this.s) {
            this.s = i;
            m58 m58Var = this.r;
            if (m58Var != null && (is1Var = m58Var.b.J) != null) {
                is1Var.F(i);
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.s = -1;
        }
        if (motionEvent.getAction() == 0 && i >= 0) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setBackgroundColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public void setSelected(float f) {
        if (Math.abs(f - this.n) > 0.001f) {
            invalidate();
        }
        this.n = f;
    }

    public void setSelectedColor(int i) {
        this.b.setColor(i);
        invalidate();
    }

    public void setSelectedTextColor(int i) {
        this.e = i;
        invalidate();
    }

    public void setTabs(CharSequence... charSequenceArr) {
        this.f = new qnb[charSequenceArr.length];
        this.h = new RectF[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.f[i] = new qnb(charSequenceArr[i], 14.0f, hm.o());
            this.h[i] = new RectF();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.d = i;
        invalidate();
    }
}
