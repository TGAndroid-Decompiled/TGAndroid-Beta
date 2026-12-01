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
public final class ws8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public ws8(ppc ppcVar, Context context) {
        super(context);
        this.d = ppcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[ppcVar.e.length];
        tk7 tk7Var = ppcVar.S;
        tk7Var.setBounds(0, 0, 80, 80);
        tk7 tk7Var2 = ppcVar.T;
        tk7Var2.setBounds(0, 0, 80, 80);
        dp dpVar = ppcVar.Q;
        dpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dp dpVar2 = ppcVar.R;
        dpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        tk7Var.setAlpha(255);
        tk7Var2.setAlpha(255);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) dpVar.b).drawColor(0, mode);
        ((Canvas) dpVar2.b).drawColor(0, mode);
        tk7Var.draw((Canvas) dpVar.b);
        tk7Var2.draw((Canvas) dpVar2.b);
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
                ppc ppcVar = (ppc) frameLayout;
                ws8 ws8Var = ppcVar.c;
                ppcVar.Q.j(-getX(), -getY(), ppcVar.getWidth() - getX(), ppcVar.getHeight() - getY());
                ppcVar.R.j(-getX(), -getY(), ppcVar.getWidth() - getX(), ppcVar.getHeight() - getY());
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[ppcVar.w].setAlpha(255);
                float M = gl.M(8.0f) + ((int) ((1.0f - ppcVar.E) * (gl.M(26.0f) - gl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[ppcVar.w]);
                float f = ppcVar.s;
                if (f > 0.0f && (i = ppcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[ppcVar.w + 1]);
                }
                float f2 = ppcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (ppcVar.P) {
                    canvas.drawText(ue6.M0(2131742882, null), getWidth() / 2, (int) ((getHeight() / 2) - ((ws8Var.getPaint().ascent() + ws8Var.getPaint().descent()) / 2.0f)), ws8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                mrc mrcVar = (mrc) frameLayout;
                roc rocVar = (roc) obj;
                rocVar.d(((View) mrcVar.getParent()).getX() + mrcVar.getX() + ((View) getParent()).getX() + getX(), ((View) mrcVar.getParent()).getY() + mrcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), rocVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                ppc ppcVar = (ppc) this.d;
                dp dpVar = ppcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) dpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) ppcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) dpVar.a;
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

    public ws8(mrc mrcVar, Activity activity, roc rocVar) {
        super(activity);
        this.d = mrcVar;
        this.c = rocVar;
        this.b = new RectF();
        rocVar.a(this);
    }
}
