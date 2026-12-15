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
public final class vw8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public vw8(iuc iucVar, Context context) {
        super(context);
        this.d = iucVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[iucVar.e.length];
        un7 un7Var = iucVar.S;
        un7Var.setBounds(0, 0, 80, 80);
        un7 un7Var2 = iucVar.T;
        un7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = iucVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = iucVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        un7Var.x = 255;
        un7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) eqVar.b).drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        un7Var.draw((Canvas) eqVar.b);
        un7Var2.draw((Canvas) eqVar2.b);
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
                iuc iucVar = (iuc) frameLayout;
                vw8 vw8Var = iucVar.c;
                iucVar.Q.j(-getX(), -getY(), iucVar.getWidth() - getX(), iucVar.getHeight() - getY());
                iucVar.R.j(-getX(), -getY(), iucVar.getWidth() - getX(), iucVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[iucVar.w].setAlpha(255);
                float M = bm.M(8.0f) + ((int) ((1.0f - iucVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[iucVar.w]);
                float f = iucVar.s;
                if (f > 0.0f && (i = iucVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[iucVar.w + 1]);
                }
                float f2 = iucVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (iucVar.P) {
                    canvas.drawText(fi6.M0(2131742794, null), getWidth() / 2, (int) ((getHeight() / 2) - ((vw8Var.getPaint().ascent() + vw8Var.getPaint().descent()) / 2.0f)), vw8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                fwc fwcVar = (fwc) frameLayout;
                ktc ktcVar = (ktc) obj;
                ktcVar.d(((View) fwcVar.getParent()).getX() + fwcVar.getX() + ((View) getParent()).getX() + getX(), ((View) fwcVar.getParent()).getY() + fwcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), ktcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                iuc iucVar = (iuc) this.d;
                eq eqVar = iucVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) eqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) iucVar.R.a;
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

    public vw8(fwc fwcVar, Activity activity, ktc ktcVar) {
        super(activity);
        this.d = fwcVar;
        this.c = ktcVar;
        this.b = new RectF();
        ktcVar.a(this);
    }
}
