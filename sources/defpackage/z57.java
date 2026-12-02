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
public abstract class z57 extends FrameLayout implements as7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final qc6 L;
    public nva M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final v57 S;
    public gm0 T;
    private final Path U;
    public final RectF V;
    public final stb a;
    public final y57 b;
    public final eh2 c;
    public final s57 d;
    public final sz7 e;
    public final p57 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public w57 y;

    public z57(Context context, long j, long j2, e eVar, stb stbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new qc6(this, (byte) 24);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new v57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = stbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(ol.M(126.0f), ol.q.y * 0.22f);
        y57 y57Var = new y57(this, context, stbVar);
        this.b = y57Var;
        eh2 eh2Var = new eh2((byte) 3, this, false);
        this.c = eh2Var;
        eh2Var.i1(1);
        s57 s57Var = new s57(this);
        this.d = s57Var;
        s57Var.O = new t57(this);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 150;
        yd3Var.f = (short) 150;
        yd3Var.g = (short) 150;
        yd3Var.d = (short) 150;
        yd3Var.o = j63.f;
        yd3Var.C = false;
        y57Var.setItemAnimator(yd3Var);
        y57Var.setClipToPadding(false);
        y57Var.setLayoutManager(eh2Var);
        p57 p57Var = new p57(context, j, j2, new u57(this, eVar), stbVar, h());
        this.f = p57Var;
        ?? sc9Var = new sc9();
        sc9Var.d = null;
        sc9Var.f = false;
        rz7 rz7Var = new rz7(sc9Var, (byte) 0);
        sc9Var.c = p57Var;
        p57Var.B(rz7Var);
        this.e = sc9Var;
        y57Var.setAdapter(sc9Var);
        y57Var.setTranslationY(ol.M(6.0f));
        addView(y57Var, tye.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        s57 s57Var;
        p57 p57Var;
        int height;
        y57 y57Var = this.b;
        if (y57Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            sz7 sz7Var = this.e;
            if (g) {
                if (sz7Var.f) {
                    height = sz7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, y57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (sz7Var.f) {
                    i = sz7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, y57Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            gm0 gm0Var = this.T;
            if (gm0Var != null) {
                gm0Var.setBounds(0, ((int) this.n) - ol.M(5.0f), getMeasuredWidth(), ol.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (y57Var != null && (s57Var = this.d) != null && y57Var.getLayoutManager() == s57Var && (p57Var = this.f) != null && p57Var.S != null) {
                    rectF.inset(ol.M(2.0f), ol.M(2.0f));
                    this.U.addRoundRect(rectF, ol.M(20.0f), ol.M(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, ol.M(22.0f), ol.M(22.0f), Path.Direction.CW);
                }
                this.U.close();
                invalidate();
            }
        }
    }

    public final void c() {
        boolean z;
        float f;
        int i;
        s57 s57Var;
        p57 p57Var;
        y57 y57Var = this.b;
        if (y57Var != null && this.c != null) {
            int i2 = 0;
            if (y57Var != null && (s57Var = this.d) != null && y57Var.getLayoutManager() == s57Var && (p57Var = this.f) != null && p57Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                y57Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int M = ol.M(f);
            if (z) {
                i = ol.M(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int M2 = ol.M(f2);
            if (z) {
                i2 = ol.M(2.0f);
            }
            y57Var.setPadding(M, i, M2, i2);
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
        if (i == es7.l4) {
            ol.e0(this.b, new ym0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int v0;
        int height;
        gm0 gm0Var = this.T;
        if (gm0Var != null) {
            gm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        p57 p57Var = this.f;
        if ((p57Var.N() || p57Var.S != null) && ((p57Var.y0 || p57Var.B0 != null) && p57Var.I() == null && p57Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = ol.M(i + 2);
        canvas.save();
        float M = ol.M(6.0f);
        float f = this.n;
        sz7 sz7Var = this.e;
        y57 y57Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (sz7Var.f) {
                height = sz7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, y57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (y57Var.getLayoutManager() == this.d) {
                this.s += ol.M(2.0f);
                M += ol.M(2.0f);
            }
            if (sz7Var.f) {
                i2 = sz7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, y57Var.getTranslationY() + i2) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.O * getHeight());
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
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setShadowLayer(ol.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = xtb.v0(xtb.Je, this.a);
        }
        paint2.setColor(v0);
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
        RectF rectF = ol.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        ad9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var && eh2Var.t) {
            return true;
        }
        return false;
    }

    public p57 getAdapter() {
        return this.f;
    }

    public v86 getCurrentLayoutManager() {
        ad9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var) {
            return eh2Var;
        }
        return this.d;
    }

    public y57 getListView() {
        return this.b;
    }

    public v86 getNeededLayoutManager() {
        p57 p57Var = this.f;
        if ((!p57Var.N() && p57Var.S == null) || (!p57Var.y0 && p57Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof ia8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                y57 y57Var = this.b;
                ad9 layoutManager = y57Var.getLayoutManager();
                eh2 eh2Var = this.c;
                if (layoutManager == eh2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    eh2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + ol.M(12.0f));
                    } else {
                        computeVerticalScrollOffset = y57Var.computeVerticalScrollOffset() + this.w;
                    }
                    y57Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        qc6 qc6Var = this.L;
        ol.r(qc6Var);
        nva nvaVar = this.M;
        if (nvaVar != null) {
            nvaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        ol.e3(qc6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.l4);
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

    public final void p(w57 w57Var) {
        this.y = w57Var;
        y57 listView = getListView();
        l0 l0Var = new l0(this, w57Var, (byte) 16);
        this.x = l0Var;
        listView.setOnItemClickListener(l0Var);
        getListView().setOnTouchListener(new a7(this, (byte) 10));
    }

    @Override
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(gm0 gm0Var) {
        this.T = gm0Var;
        gm0Var.s(ol.M(22.0f));
        this.T.r(ol.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        p57 p57Var = this.f;
        if (p57Var.n != j) {
            p57Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.I = z;
    }

    public void setOverrideColor(int i) {
        this.H = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.J = true;
            this.c.j1(z);
            p57 p57Var = this.f;
            if (p57Var.M0 != z) {
                p57Var.M0 = z;
                int i = p57Var.N0;
                if (i > 0) {
                    p57Var.g(0);
                }
                if (i > 1) {
                    p57Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void m() {
    }

    public void n(boolean z) {
    }
}
