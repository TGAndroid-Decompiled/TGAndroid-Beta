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
public abstract class y57 extends FrameLayout implements zr7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final pc6 L;
    public mva M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final u57 S;
    public gm0 T;
    private final Path U;
    public final RectF V;
    public final rtb a;
    public final x57 b;
    public final eh2 c;
    public final r57 d;
    public final rz7 e;
    public final o57 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public v57 y;

    public y57(Context context, long j, long j2, e eVar, rtb rtbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new pc6(this, (byte) 24);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new u57(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = rtbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(ol.M(126.0f), ol.q.y * 0.22f);
        x57 x57Var = new x57(this, context, rtbVar);
        this.b = x57Var;
        eh2 eh2Var = new eh2((byte) 3, this, false);
        this.c = eh2Var;
        eh2Var.i1(1);
        r57 r57Var = new r57(this);
        this.d = r57Var;
        r57Var.O = new s57(this);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 150;
        yd3Var.f = (short) 150;
        yd3Var.g = (short) 150;
        yd3Var.d = (short) 150;
        yd3Var.o = j63.f;
        yd3Var.C = false;
        x57Var.setItemAnimator(yd3Var);
        x57Var.setClipToPadding(false);
        x57Var.setLayoutManager(eh2Var);
        o57 o57Var = new o57(context, j, j2, new t57(this, eVar), rtbVar, h());
        this.f = o57Var;
        ?? rc9Var = new rc9();
        rc9Var.d = null;
        rc9Var.f = false;
        qz7 qz7Var = new qz7(rc9Var, (byte) 0);
        rc9Var.c = o57Var;
        o57Var.B(qz7Var);
        this.e = rc9Var;
        x57Var.setAdapter(rc9Var);
        x57Var.setTranslationY(ol.M(6.0f));
        addView(x57Var, sye.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        r57 r57Var;
        o57 o57Var;
        int height;
        x57 x57Var = this.b;
        if (x57Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            rz7 rz7Var = this.e;
            if (g) {
                if (rz7Var.f) {
                    height = rz7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, x57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (rz7Var.f) {
                    i = rz7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, x57Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            gm0 gm0Var = this.T;
            if (gm0Var != null) {
                gm0Var.setBounds(0, ((int) this.n) - ol.M(5.0f), getMeasuredWidth(), ol.M(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (x57Var != null && (r57Var = this.d) != null && x57Var.getLayoutManager() == r57Var && (o57Var = this.f) != null && o57Var.S != null) {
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
        r57 r57Var;
        o57 o57Var;
        x57 x57Var = this.b;
        if (x57Var != null && this.c != null) {
            int i2 = 0;
            if (x57Var != null && (r57Var = this.d) != null && x57Var.getLayoutManager() == r57Var && (o57Var = this.f) != null && o57Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                x57Var.setPadding(0, 0, 0, 0);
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
            x57Var.setPadding(M, i, M2, i2);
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
        if (i == ds7.l4) {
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
        o57 o57Var = this.f;
        if ((o57Var.N() || o57Var.S != null) && ((o57Var.y0 || o57Var.B0 != null) && o57Var.I() == null && o57Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = ol.M(i + 2);
        canvas.save();
        float M = ol.M(6.0f);
        float f = this.n;
        rz7 rz7Var = this.e;
        x57 x57Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (rz7Var.f) {
                height = rz7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, x57Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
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
            if (x57Var.getLayoutManager() == this.d) {
                this.s += ol.M(2.0f);
                M += ol.M(2.0f);
            }
            if (rz7Var.f) {
                i2 = rz7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, x57Var.getTranslationY() + i2) - this.s;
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
            v0 = wtb.v0(wtb.Je, this.a);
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
        zc9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var && eh2Var.t) {
            return true;
        }
        return false;
    }

    public o57 getAdapter() {
        return this.f;
    }

    public u86 getCurrentLayoutManager() {
        zc9 layoutManager = this.b.getLayoutManager();
        eh2 eh2Var = this.c;
        if (layoutManager == eh2Var) {
            return eh2Var;
        }
        return this.d;
    }

    public x57 getListView() {
        return this.b;
    }

    public u86 getNeededLayoutManager() {
        o57 o57Var = this.f;
        if ((!o57Var.N() && o57Var.S == null) || (!o57Var.y0 && o57Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof ha8;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                x57 x57Var = this.b;
                zc9 layoutManager = x57Var.getLayoutManager();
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
                        computeVerticalScrollOffset = x57Var.computeVerticalScrollOffset() + this.w;
                    }
                    x57Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        pc6 pc6Var = this.L;
        ol.r(pc6Var);
        mva mvaVar = this.M;
        if (mvaVar != null) {
            mvaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        ol.e3(pc6Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.l4);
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

    public final void p(v57 v57Var) {
        this.y = v57Var;
        x57 listView = getListView();
        l0 l0Var = new l0(this, v57Var, (byte) 16);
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
        o57 o57Var = this.f;
        if (o57Var.n != j) {
            o57Var.n = j;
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
            o57 o57Var = this.f;
            if (o57Var.M0 != z) {
                o57Var.M0 = z;
                int i = o57Var.N0;
                if (i > 0) {
                    o57Var.g(0);
                }
                if (i > 1) {
                    o57Var.g(i - 1);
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
