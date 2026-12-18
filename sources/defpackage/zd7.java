package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class zd7 extends FrameLayout implements r18 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final nd6 O;
    public j7b P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final vd7 V;
    public hn0 W;
    public final f6c a;
    private final Path a0;
    public final yd7 b;
    public final RectF b0;
    public final zi2 c;
    public final sd7 d;
    public final w98 e;
    public final pd7 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public wd7 y;

    public zd7(Context context, long j, long j2, e eVar, f6c f6cVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new nd6(this, (byte) 28);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new vd7(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = f6cVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(cm.M(126.0f), cm.q.y * 0.22f);
        yd7 yd7Var = new yd7(this, context, f6cVar);
        this.b = yd7Var;
        zi2 zi2Var = new zi2((byte) 3, this, false);
        this.c = zi2Var;
        zi2Var.i1(1);
        sd7 sd7Var = new sd7(this);
        this.d = sd7Var;
        sd7Var.O = new td7(this);
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 150;
        pg3Var.e = (short) 150;
        pg3Var.f = (short) 150;
        pg3Var.g = (short) 150;
        pg3Var.d = (short) 150;
        pg3Var.o = i83.f;
        pg3Var.C = false;
        yd7Var.setItemAnimator(pg3Var);
        yd7Var.setClipToPadding(false);
        yd7Var.setLayoutManager(zi2Var);
        pd7 pd7Var = new pd7(context, j, j2, new ud7(this, eVar), f6cVar, h());
        this.f = pd7Var;
        ?? gn9Var = new gn9();
        gn9Var.d = null;
        gn9Var.f = false;
        xg5 xg5Var = new xg5(gn9Var, (byte) 1);
        gn9Var.c = pd7Var;
        pd7Var.B(xg5Var);
        this.e = gn9Var;
        yd7Var.setAdapter(gn9Var);
        yd7Var.setTranslationY(cm.M(6.0f));
        addView(yd7Var, zdf.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        sd7 sd7Var;
        pd7 pd7Var;
        int height;
        yd7 yd7Var = this.b;
        if (yd7Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            w98 w98Var = this.e;
            if (g) {
                if (w98Var.f) {
                    height = w98Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, yd7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (w98Var.f) {
                    i = w98Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, yd7Var.getTranslationY() + i) - this.s, this.R * getHeight());
                this.r = getMeasuredHeight();
            }
            hn0 hn0Var = this.W;
            if (hn0Var != null) {
                hn0Var.setBounds(0, ((int) this.n) - cm.M(5.0f), getMeasuredWidth(), cm.M(5.0f) + ((int) this.r));
                this.a0.rewind();
                Rect rect = this.W.W.m;
                RectF rectF = this.b0;
                rectF.set(rect);
                if (yd7Var != null && (sd7Var = this.d) != null && yd7Var.getLayoutManager() == sd7Var && (pd7Var = this.f) != null && pd7Var.V != null) {
                    rectF.inset(cm.M(2.0f), cm.M(2.0f));
                    this.a0.addRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), Path.Direction.CW);
                } else {
                    this.a0.addRoundRect(rectF, cm.M(22.0f), cm.M(22.0f), Path.Direction.CW);
                }
                this.a0.close();
                invalidate();
            }
        }
    }

    public final void c() {
        boolean z;
        float f;
        int i;
        sd7 sd7Var;
        pd7 pd7Var;
        yd7 yd7Var = this.b;
        if (yd7Var != null && this.c != null) {
            int i2 = 0;
            if (yd7Var != null && (sd7Var = this.d) != null && yd7Var.getLayoutManager() == sd7Var && (pd7Var = this.f) != null && pd7Var.V != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.W == null) {
                yd7Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = cm.M(f);
            if (z) {
                i = cm.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = cm.M(f2);
            if (z) {
                i2 = cm.M(2.0f);
            }
            yd7Var.setPadding(M, i, M2, i2);
        }
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            cm.e0(this.b, new ao0((byte) 17));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int u0;
        int height;
        hn0 hn0Var = this.W;
        if (hn0Var != null) {
            hn0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        pd7 pd7Var = this.f;
        if ((pd7Var.N() || pd7Var.V != null) && ((pd7Var.B0 || pd7Var.E0 != null) && pd7Var.I() == null && pd7Var.Y == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = cm.M(i + 2);
        canvas.save();
        float M = cm.M(6.0f);
        float f = this.n;
        w98 w98Var = this.e;
        yd7 yd7Var = this.b;
        Rect rect = this.H;
        if (g) {
            if (w98Var.f) {
                height = w98Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, yd7Var.getTranslationY() + height) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(M, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (yd7Var.getLayoutManager() == this.d) {
                this.s += cm.M(2.0f);
                M += cm.M(2.0f);
            }
            if (w98Var.f) {
                i2 = w98Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, yd7Var.getTranslationY() + i2) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.R * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(M, Math.abs(this.n));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.bottom += (int) min;
            }
        }
        if (Math.abs(f - this.n) > 0.1f) {
            i();
        }
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setShadowLayer(cm.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = j6c.u0(j6c.De, this.a);
        }
        paint2.setColor(u0);
        f(canvas, rect, min);
        canvas.clipRect(rect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final float e() {
        if (getVisibility() == 0 && g()) {
            return this.r;
        }
        return 0.0f;
    }

    public void f(Canvas canvas, Rect rect, float f) {
        RectF rectF = cm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        nn9 layoutManager = this.b.getLayoutManager();
        zi2 zi2Var = this.c;
        if (layoutManager == zi2Var && zi2Var.t) {
            return true;
        }
        return false;
    }

    public pd7 getAdapter() {
        return this.f;
    }

    public ug6 getCurrentLayoutManager() {
        nn9 layoutManager = this.b.getLayoutManager();
        zi2 zi2Var = this.c;
        if (layoutManager == zi2Var) {
            return zi2Var;
        }
        return this.d;
    }

    public yd7 getListView() {
        return this.b;
    }

    public ug6 getNeededLayoutManager() {
        pd7 pd7Var = this.f;
        if ((!pd7Var.N() && pd7Var.V == null) || (!pd7Var.B0 && pd7Var.E0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof tk8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                yd7 yd7Var = this.b;
                nn9 layoutManager = yd7Var.getLayoutManager();
                zi2 zi2Var = this.c;
                if (layoutManager == zi2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    zi2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + cm.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = yd7Var.computeVerticalScrollOffset() + this.w;
                    }
                    yd7Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        nd6 nd6Var = this.O;
        cm.r(nd6Var);
        j7b j7bVar = this.P;
        if (j7bVar != null) {
            j7bVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        cm.g3(nd6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    public final void p(wd7 wd7Var) {
        this.y = wd7Var;
        yd7 listView = getListView();
        k0 k0Var = new k0(this, wd7Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 9));
    }

    @Override
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(hn0 hn0Var) {
        this.W = hn0Var;
        hn0Var.s(cm.M(22.0f));
        this.W.r(cm.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        pd7 pd7Var = this.f;
        if (pd7Var.n != j) {
            pd7Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.L = z;
    }

    public void setOverrideColor(int i) {
        this.K = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.M = true;
            this.c.j1(z);
            pd7 pd7Var = this.f;
            if (pd7Var.P0 != z) {
                pd7Var.P0 = z;
                int i = pd7Var.Q0;
                if (i > 0) {
                    pd7Var.g(0);
                }
                if (i > 1) {
                    pd7Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void m() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
