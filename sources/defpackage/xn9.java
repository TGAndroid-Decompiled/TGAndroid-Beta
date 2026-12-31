package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
public final class xn9 extends View implements zse {
    public boolean H;
    public jj9 I;
    public final int a;
    public wue b;
    public z77 c;
    public trc d;
    public fp9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public ate w;
    public int x;
    public int y;

    public xn9(int i, wue wueVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = wueVar;
        ws7.i(this);
    }

    @Override
    public final void f(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new lp9((kte) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fp9 fp9Var = this.e;
        if (fp9Var != null) {
            fp9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fp9 fp9Var = this.e;
        if (fp9Var != null) {
            fp9Var.f(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        boolean z2;
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            if (this.e.t() > (getHeight() - this.h) - this.r) {
                z = true;
            } else {
                z = false;
            }
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            }
            canvas.translate(this.f, this.h);
            fp9 fp9Var = this.e;
            fp9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = fp9Var.w;
            if (fp9Var.D()) {
                i = ave.Sc;
            } else {
                i = ave.Rc;
            }
            textPaint.linkColor = ave.u0(i, fp9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            fp9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(0.0f, getHeight() - pm.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            ate ateVar = this.w;
            if (ateVar != null && ateVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    kte kteVar = (kte) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(kteVar.getX() + i2, kteVar.getY() + i3);
                    this.w.Y(canvas, this, i4);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        trc trcVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        int i4 = 0;
        if (i3 > 0 && (trcVar = this.d) != null) {
            fp9 fp9Var = this.e;
            if (fp9Var == null || fp9Var.K(trcVar, i3)) {
                fp9 fp9Var2 = this.e;
                if (fp9Var2 != null) {
                    fp9Var2.f(this);
                }
                fp9 fp9Var3 = new fp9(this.c, i3, (fp9) null);
                this.e = fp9Var3;
                fp9Var3.O = this.s;
                fp9Var3.D = this.b;
                fp9Var3.v = true;
                fp9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        fp9 fp9Var4 = this.e;
        if (fp9Var4 != null) {
            i4 = fp9Var4.t();
        }
        int i5 = i4 + this.h + this.r;
        int i6 = this.y;
        if (i6 > 0 && i5 > i6) {
            i5 = i6;
        }
        int i7 = this.x;
        if (i7 > 0 && i5 < i7) {
            i5 = i7;
        }
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                i5 = View.MeasureSpec.getSize(i2);
            }
        } else {
            i5 = Math.min(i5, View.MeasureSpec.getSize(i2));
        }
        setMeasuredDimension(size, i5);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.H) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if ((action == 1 || action == 2 || action == 3) && (runnable = this.I) != null) {
                    removeCallbacks(runnable);
                }
            } else {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                jj9 jj9Var = this.I;
                if (jj9Var == null) {
                    jj9Var = new jj9(this, (byte) 4);
                    this.I = jj9Var;
                }
                removeCallbacks(jj9Var);
                postDelayed(this.I, ViewConfiguration.getLongPressTimeout());
            }
        }
        if (this.e != null) {
            motionEvent.offsetLocation(-this.f, -this.h);
            boolean L = this.e.L(motionEvent);
            motionEvent.offsetLocation(this.f, this.h);
            if (L) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void set(trc trcVar) {
        if (this.d == trcVar) {
            return;
        }
        this.d = trcVar;
        z77 z77Var = this.c;
        if (z77Var == null) {
            fac facVar = new fac();
            facVar.out = true;
            z77 z77Var2 = new z77(this.a, facVar, false, false);
            this.c = z77Var2;
            z77Var = z77Var2;
        }
        z77Var.k.rich_message = trcVar;
        fp9 fp9Var = this.e;
        if (fp9Var != null) {
            fp9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.H = z;
    }

    public void setMaxHeight(int i) {
        this.y = i;
    }

    public void setMinHeight(int i) {
        this.x = i;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        if (this.f == i && this.h == i2 && this.n == i3 && this.r == i4) {
            return;
        }
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        requestLayout();
        invalidate();
    }

    public void setResourcesProvider(wue wueVar) {
        this.b = wueVar;
        fp9 fp9Var = this.e;
        if (fp9Var != null) {
            fp9Var.D = wueVar;
        }
    }

    public void setTextSelectionHelper(ate ateVar) {
        this.w = ateVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        fp9 fp9Var = this.e;
        if (fp9Var != null) {
            fp9Var.O = z;
        }
        invalidate();
    }
}
