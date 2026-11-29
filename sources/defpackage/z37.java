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
public abstract class z37 extends FrameLayout implements kp7 {
    public final Rect E;
    private Path F;
    public Paint G;
    public Integer H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final z76 L;
    public qsa M;
    public boolean N;
    public float O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public final v37 S;
    public jm0 T;
    private final Path U;
    public final RectF V;
    public final wqb a;
    public final y37 b;
    public final ug2 c;
    public final s37 d;
    public final ax7 e;
    public final p37 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public l0 x;
    public w37 y;

    public z37(Context context, long j, long j2, e eVar, wqb wqbVar) {
        super(context);
        this.E = new Rect();
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = new z76(this, (byte) 25);
        this.N = false;
        this.O = 0.0f;
        this.P = false;
        this.S = new v37(this);
        this.U = new Path();
        this.V = new RectF();
        this.h = eVar;
        this.a = wqbVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(hm.L(126.0f), hm.q.y * 0.22f);
        y37 y37Var = new y37(this, context, wqbVar);
        this.b = y37Var;
        ug2 ug2Var = new ug2((byte) 3, this, false);
        this.c = ug2Var;
        ug2Var.i1(1);
        s37 s37Var = new s37(this);
        this.d = s37Var;
        s37Var.O = new t37(this);
        hd3 hd3Var = new hd3();
        hd3Var.c = (short) 150;
        hd3Var.e = (short) 150;
        hd3Var.f = (short) 150;
        hd3Var.g = (short) 150;
        hd3Var.d = (short) 150;
        hd3Var.o = r53.f;
        hd3Var.C = false;
        y37Var.setItemAnimator(hd3Var);
        y37Var.setClipToPadding(false);
        y37Var.setLayoutManager(ug2Var);
        p37 p37Var = new p37(context, j, j2, new u37(this, eVar), wqbVar, h());
        this.f = p37Var;
        ?? aa9Var = new aa9();
        aa9Var.d = null;
        aa9Var.f = false;
        zw7 zw7Var = new zw7(aa9Var, (byte) 0);
        aa9Var.c = p37Var;
        p37Var.B(zw7Var);
        this.e = aa9Var;
        y37Var.setAdapter(aa9Var);
        y37Var.setTranslationY(hm.L(6.0f));
        addView(y37Var, dve.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        int i;
        s37 s37Var;
        p37 p37Var;
        int height;
        y37 y37Var = this.b;
        if (y37Var != null && this.c != null) {
            boolean g = g();
            this.s = 0.0f;
            ax7 ax7Var = this.e;
            if (g) {
                if (ax7Var.f) {
                    height = ax7Var.e.getTop();
                } else {
                    height = getHeight();
                }
                float min = Math.min(Math.max(0.0f, y37Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
                this.n = 0.0f;
                this.r = min;
            } else {
                if (ax7Var.f) {
                    i = ax7Var.e.getBottom();
                } else {
                    i = 0;
                }
                this.n = Math.max(Math.max(0.0f, y37Var.getTranslationY() + i) - this.s, this.O * getHeight());
                this.r = getMeasuredHeight();
            }
            jm0 jm0Var = this.T;
            if (jm0Var != null) {
                jm0Var.setBounds(0, ((int) this.n) - hm.L(5.0f), getMeasuredWidth(), hm.L(5.0f) + ((int) this.r));
                this.U.rewind();
                Rect rect = this.T.S.m;
                RectF rectF = this.V;
                rectF.set(rect);
                if (y37Var != null && (s37Var = this.d) != null && y37Var.getLayoutManager() == s37Var && (p37Var = this.f) != null && p37Var.S != null) {
                    rectF.inset(hm.L(2.0f), hm.L(2.0f));
                    this.U.addRoundRect(rectF, hm.L(20.0f), hm.L(20.0f), Path.Direction.CW);
                } else {
                    this.U.addRoundRect(rectF, hm.L(22.0f), hm.L(22.0f), Path.Direction.CW);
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
        s37 s37Var;
        p37 p37Var;
        y37 y37Var = this.b;
        if (y37Var != null && this.c != null) {
            int i2 = 0;
            if (y37Var != null && (s37Var = this.d) != null && y37Var.getLayoutManager() == s37Var && (p37Var = this.f) != null && p37Var.S != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.T == null) {
                y37Var.setPadding(0, 0, 0, 0);
                return;
            }
            float f2 = 5.0f;
            if (z) {
                f = 7.0f;
            } else {
                f = 5.0f;
            }
            int L = hm.L(f);
            if (z) {
                i = hm.L(2.0f);
                f2 = 7.0f;
            } else {
                i = 0;
            }
            int L2 = hm.L(f2);
            if (z) {
                i2 = hm.L(2.0f);
            }
            y37Var.setPadding(L, i, L2, i2);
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
        if (i == op7.l4) {
            hm.d0(this.b, new bn0((byte) 18));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float min;
        int v0;
        int height;
        jm0 jm0Var = this.T;
        if (jm0Var != null) {
            jm0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.U);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        p37 p37Var = this.f;
        if ((p37Var.N() || p37Var.S != null) && ((p37Var.y0 || p37Var.B0 != null) && p37Var.I() == null && p37Var.V == null)) {
            i = 2;
        } else {
            i = 0;
        }
        this.s = hm.L(i + 2);
        canvas.save();
        float L = hm.L(6.0f);
        float f = this.n;
        ax7 ax7Var = this.e;
        y37 y37Var = this.b;
        Rect rect = this.E;
        if (g) {
            if (ax7Var.f) {
                height = ax7Var.e.getTop();
            } else {
                height = getHeight();
            }
            float min2 = Math.min(Math.max(0.0f, y37Var.getTranslationY() + height) + this.s, (1.0f - this.O) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(L, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (y37Var.getLayoutManager() == this.d) {
                this.s += hm.L(2.0f);
                L += hm.L(2.0f);
            }
            if (ax7Var.f) {
                i2 = ax7Var.e.getBottom();
            } else {
                i2 = 0;
            }
            float max = Math.max(0.0f, y37Var.getTranslationY() + i2) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.O * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(L, Math.abs(this.n));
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
            paint.setShadowLayer(hm.L(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.G;
        Integer num = this.H;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = brb.v0(brb.Je, this.a);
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
        RectF rectF = hm.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.G);
    }

    public final boolean g() {
        ia9 layoutManager = this.b.getLayoutManager();
        ug2 ug2Var = this.c;
        if (layoutManager == ug2Var && ug2Var.t) {
            return true;
        }
        return false;
    }

    public p37 getAdapter() {
        return this.f;
    }

    public v66 getCurrentLayoutManager() {
        ia9 layoutManager = this.b.getLayoutManager();
        ug2 ug2Var = this.c;
        if (layoutManager == ug2Var) {
            return ug2Var;
        }
        return this.d;
    }

    public y37 getListView() {
        return this.b;
    }

    public v66 getNeededLayoutManager() {
        p37 p37Var = this.f;
        if ((!p37Var.N() && p37Var.S == null) || (!p37Var.y0 && p37Var.B0 == null)) {
            return this.c;
        }
        return this.d;
    }

    public boolean h() {
        return this instanceof r78;
    }

    public final void o(boolean z) {
        long j;
        float computeVerticalScrollOffset;
        int i;
        if (z) {
            boolean g = g();
            if (!this.K) {
                this.J = true;
                y37 y37Var = this.b;
                ia9 layoutManager = y37Var.getLayoutManager();
                ug2 ug2Var = this.c;
                if (layoutManager == ug2Var) {
                    if (g) {
                        i = -100000;
                    } else {
                        i = 100000;
                    }
                    ug2Var.g1(0, i);
                }
                if (getVisibility() == 8) {
                    this.O = 1.0f;
                    if (g) {
                        computeVerticalScrollOffset = -(this.w + hm.L(12.0f));
                    } else {
                        computeVerticalScrollOffset = y37Var.computeVerticalScrollOffset() + this.w;
                    }
                    y37Var.setTranslationY(computeVerticalScrollOffset);
                }
            }
            setVisibility(0);
        } else {
            this.J = false;
        }
        this.K = z;
        z76 z76Var = this.L;
        hm.r(z76Var);
        qsa qsaVar = this.M;
        if (qsaVar != null) {
            qsaVar.d();
        }
        e eVar = this.h;
        if (eVar != null && eVar.getFragmentBeginToShow()) {
            j = 0;
        } else {
            j = 100;
        }
        hm.d3(z76Var, j);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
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

    public final void p(w37 w37Var) {
        this.y = w37Var;
        y37 listView = getListView();
        l0 l0Var = new l0(this, w37Var, (byte) 16);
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

    public void setBackgroundDrawable(jm0 jm0Var) {
        this.T = jm0Var;
        jm0Var.s(hm.L(22.0f));
        this.T.r(hm.L(5.0f));
        c();
    }

    public void setDialogId(long j) {
        p37 p37Var = this.f;
        if (p37Var.n != j) {
            p37Var.n = j;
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
            p37 p37Var = this.f;
            if (p37Var.M0 != z) {
                p37Var.M0 = z;
                int i = p37Var.N0;
                if (i > 0) {
                    p37Var.g(0);
                }
                if (i > 1) {
                    p37Var.g(i - 1);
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
