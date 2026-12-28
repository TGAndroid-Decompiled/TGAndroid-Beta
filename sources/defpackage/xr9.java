package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xr9 extends View implements bhe {
    public boolean H;
    public vm9 I;
    public final int a;
    public wie b;
    public xa7 c;
    public ylc d;
    public ft9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public che w;
    public int x;
    public int y;

    public xr9(int i, wie wieVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = wieVar;
        yv7.i(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new kt9((mhe) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.f(this);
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
            ft9 ft9Var = this.e;
            ft9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            TextPaint textPaint = ft9Var.w;
            if (ft9Var.D()) {
                i = aje.Sc;
            } else {
                i = aje.Rc;
            }
            textPaint.linkColor = aje.u0(i, ft9Var.D);
            if (height > 0.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            ft9Var.h(canvas, null, z2, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(0.0f, getHeight() - nm.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            che cheVar = this.w;
            if (cheVar != null && cheVar.w()) {
                int i2 = this.f;
                int i3 = this.h;
                for (int i4 = 0; i4 < this.e.n.size(); i4++) {
                    mhe mheVar = (mhe) this.e.n.get(i4);
                    canvas.save();
                    canvas.translate(mheVar.getX() + i2, mheVar.getY() + i3);
                    this.w.Y(canvas, this, i4);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ylc ylcVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        int i4 = 0;
        if (i3 > 0 && (ylcVar = this.d) != null) {
            ft9 ft9Var = this.e;
            if (ft9Var == null || ft9Var.K(ylcVar, i3)) {
                ft9 ft9Var2 = this.e;
                if (ft9Var2 != null) {
                    ft9Var2.f(this);
                }
                ft9 ft9Var3 = new ft9(this.c, i3, (ft9) null);
                this.e = ft9Var3;
                ft9Var3.O = this.s;
                ft9Var3.D = this.b;
                ft9Var3.v = true;
                ft9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        } else {
            this.e = null;
        }
        ft9 ft9Var4 = this.e;
        if (ft9Var4 != null) {
            i4 = ft9Var4.t();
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
                vm9 vm9Var = this.I;
                if (vm9Var == null) {
                    vm9Var = new vm9(this, (byte) 5);
                    this.I = vm9Var;
                }
                removeCallbacks(vm9Var);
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

    public void set(ylc ylcVar) {
        if (this.d == ylcVar) {
            return;
        }
        this.d = ylcVar;
        xa7 xa7Var = this.c;
        if (xa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            xa7 xa7Var2 = new xa7(this.a, tL_message, false, false);
            this.c = xa7Var2;
            xa7Var = xa7Var2;
        }
        xa7Var.k.rich_message = ylcVar;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.f(this);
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

    public void setResourcesProvider(wie wieVar) {
        this.b = wieVar;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.D = wieVar;
        }
    }

    public void setTextSelectionHelper(che cheVar) {
        this.w = cheVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.O = z;
        }
        invalidate();
    }
}
