package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
public final class z0 extends FrameLayout {
    public final int a;
    public final wie b;
    public final w0 c;
    public final FrameLayout d;
    public int e;
    public boolean f;
    public int h;
    public final sn n;
    public int r;
    public final sn s;
    public q w;

    public z0(int i, int i2, wie wieVar, Context context, boolean z) {
        super(context);
        this.r = -1;
        this.a = i;
        this.b = wieVar;
        w0 w0Var = new w0(this, context, wieVar);
        this.c = w0Var;
        w0Var.setOrientation(i2);
        h63 h63Var = h63.h;
        this.n = new sn(w0Var, 0L, 320L, h63Var);
        this.s = new sn(w0Var, 0L, 320L, h63Var);
        if (z) {
            if (i2 == 0) {
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                this.d = horizontalScrollView;
                horizontalScrollView.setFillViewport(true);
            } else {
                ScrollView scrollView = new ScrollView(context);
                this.d = scrollView;
                scrollView.setFillViewport(true);
            }
            this.d.addView(w0Var);
            addView(this.d, nqh.e(-1, -1, 119));
            return;
        }
        this.d = null;
        addView(w0Var, nqh.e(-1, -1, 119));
    }

    public final void a(int i, String str, d8f d8fVar) {
        int i2;
        w0 w0Var = this.c;
        int childCount = w0Var.getChildCount();
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.c = this.e;
        y0Var.updateColors();
        int i3 = 0;
        y0Var.f = false;
        y0Var.h.setImageResource(i);
        y0Var.n.setText(str);
        y0Var.setOnClickListener(new v0(d8fVar, childCount, (byte) 0));
        if (w0Var.getOrientation() == 0) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        if (w0Var.getOrientation() != 1) {
            i3 = -1;
        }
        w0Var.addView(y0Var, nqh.p(i2, i3, 1.0f, 119));
    }

    public final void b(lpb lpbVar, d8f d8fVar) {
        int i;
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.e = lpbVar;
        y0Var.c = this.e;
        y0Var.updateColors();
        int i2 = 0;
        TextView textView = y0Var.n;
        cg0 cg0Var = y0Var.h;
        if (lpbVar == null) {
            y0Var.d = false;
            y0Var.updateColors();
            String M0 = ki6.M0(2131754972, null);
            y0Var.f = false;
            cg0Var.setImageResource(2131232822);
            textView.setText(M0);
        } else if (lpbVar instanceof t0) {
            y0Var.d = false;
            y0Var.updateColors();
            String M02 = ki6.M0(2131754970, null);
            y0Var.f = false;
            cg0Var.setImageResource(2131231588);
            textView.setText(M02);
        } else {
            y0Var.a(null, lpbVar.title, Long.valueOf(lpbVar.emoji_id));
        }
        y0Var.setOnClickListener(new s(d8fVar, lpbVar, (byte) 2));
        y0Var.setOnLongClickListener(new u0(this, y0Var, (byte) 0));
        w0 w0Var = this.c;
        if (w0Var.getOrientation() == 0) {
            i = 0;
        } else {
            i = -1;
        }
        if (w0Var.getOrientation() != 1) {
            i2 = -1;
        }
        w0Var.addView(y0Var, nqh.p(i, i2, 1.0f, 119));
    }

    public final void c(int i, boolean z) {
        float f;
        int i2 = this.h;
        if (i2 == i) {
            return;
        }
        this.h = i;
        sn snVar = this.n;
        sn snVar2 = this.s;
        if (i >= 0) {
            if (i2 < 0 && snVar2.c < 0.01f) {
                snVar.f(true, i);
            }
            this.r = i;
        }
        if (!z) {
            int i3 = this.h;
            if (i3 < 0) {
                i3 = this.r;
            }
            snVar.f(true, i3);
            if (this.h >= 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            snVar2.f(true, f);
        }
        w0 w0Var = this.c;
        if (i >= 0 && i < w0Var.getChildCount()) {
            View childAt = w0Var.getChildAt(i);
            if (childAt instanceof y0) {
                cg0 cg0Var = ((y0) childAt).h;
                if (cg0Var.getAnimatedEmojiDrawable() != null) {
                    tm tmVar = cg0Var.getAnimatedEmojiDrawable().k;
                    if (tmVar != null) {
                        tmVar.u0(false);
                    }
                } else {
                    cg0Var.getImageReceiver().u0(false);
                }
            }
        }
        w0Var.invalidate();
    }

    public final void d(lpb lpbVar, boolean z) {
        lpb lpbVar2;
        int i = 0;
        while (true) {
            w0 w0Var = this.c;
            if (i < w0Var.getChildCount()) {
                View childAt = w0Var.getChildAt(i);
                if ((childAt instanceof y0) && (lpbVar2 = ((y0) childAt).e) != null && lpbVar2 == lpbVar) {
                    c(i, z);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            Paint V0 = aje.V0(this.b);
            if (V0 == null) {
                V0 = aje.h0;
            }
            canvas.drawRect(nm.M(10.0f), getHeight() - 1, getWidth() - nm.M(10.0f), getHeight(), V0);
        }
    }

    public int getSelectedTab() {
        return this.h;
    }

    public lpb getSelectedTone() {
        int i = this.h;
        if (i >= 0) {
            w0 w0Var = this.c;
            if (i < w0Var.getChildCount()) {
                View childAt = w0Var.getChildAt(this.h);
                if (childAt instanceof y0) {
                    return ((y0) childAt).e;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setDivider(boolean z) {
        this.f = z;
    }

    @Override
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.c.setPadding(i, i2, i3, i4);
    }

    public void setRoundRadius(int i) {
        this.e = i;
    }
}
