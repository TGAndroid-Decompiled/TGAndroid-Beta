package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zw8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public zw8(suc sucVar, Context context) {
        super(context);
        this.d = sucVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[sucVar.e.length];
        yn7 yn7Var = sucVar.S;
        yn7Var.setBounds(0, 0, 80, 80);
        yn7 yn7Var2 = sucVar.T;
        yn7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = sucVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = sucVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        yn7Var.x = 255;
        yn7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) eqVar.b).drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        yn7Var.draw((Canvas) eqVar.b);
        yn7Var2.draw((Canvas) eqVar2.b);
        paint.setColor(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        FrameLayout frameLayout = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Paint paint = (Paint) obj2;
                suc sucVar = (suc) frameLayout;
                zw8 zw8Var = sucVar.c;
                sucVar.Q.j(-getX(), -getY(), sucVar.getWidth() - getX(), sucVar.getHeight() - getY());
                sucVar.R.j(-getX(), -getY(), sucVar.getWidth() - getX(), sucVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[sucVar.w].setAlpha(255);
                float M = bm.M(8.0f) + ((int) ((1.0f - sucVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[sucVar.w]);
                float f = sucVar.s;
                if (f > 0.0f && (i = sucVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[sucVar.w + 1]);
                }
                float f2 = sucVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (sucVar.P) {
                    canvas.drawText(ii6.M0(2131742794, null), getWidth() / 2, (int) ((getHeight() / 2) - ((zw8Var.getPaint().ascent() + zw8Var.getPaint().descent()) / 2.0f)), zw8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                qwc qwcVar = (qwc) frameLayout;
                utc utcVar = (utc) obj;
                utcVar.d(((View) qwcVar.getParent()).getX() + qwcVar.getX() + ((View) getParent()).getX() + getX(), ((View) qwcVar.getParent()).getY() + qwcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), utcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                suc sucVar = (suc) this.d;
                eq eqVar = sucVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) eqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) sucVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) eqVar.a;
                        }
                        i5++;
                    } else {
                        return;
                    }
                }
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    public zw8(qwc qwcVar, Activity activity, utc utcVar) {
        super(activity);
        this.d = qwcVar;
        this.c = utcVar;
        this.b = new RectF();
        utcVar.a(this);
    }
}
