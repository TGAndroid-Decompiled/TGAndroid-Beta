package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class ws0 extends FrameLayout implements jfd, vp5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public final int a;
    public final long b;
    public final k0c c;
    public final ss0 d;
    public final kfd e;
    public final jd f;
    public final wb h;
    public final FrameLayout n;
    public final l61 r;
    public final int s;
    public ffd w;
    public final Rect x;
    public int y;

    public ws0(Context context, int i, long j, k0c k0cVar, ss0 ss0Var) {
        super(context);
        this.x = new Rect();
        this.F = true;
        this.a = i;
        this.b = j;
        this.c = k0cVar;
        this.d = ss0Var;
        this.e = new kfd(this, bm.p);
        this.s = p0c.u0(p0c.X5, k0cVar);
        jd jdVar = new jd(context, ss0Var);
        this.f = jdVar;
        jdVar.setFillViewport(true);
        jdVar.setVerticalScrollBarEnabled(false);
        jdVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 2, context, this);
        this.h = wbVar;
        jdVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jdVar, o6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        l61 i2 = m0c.i(24, k0cVar, context, true);
        this.r = i2;
        i2.setOnClickListener(new k1(this, (byte) 23));
        frameLayout.addView(i2, o6f.d(-1, 48.0f, 119, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, o6f.e(-1, -2, 80));
        k();
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override
    public final void b(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    public final void c() {
        g();
        ffd ffdVar = this.w;
        if (ffdVar != null) {
            wed g = zed.g(ffdVar);
            if (g != null) {
                g.p = null;
            }
            ffd ffdVar2 = this.w;
            wed g2 = zed.g(ffdVar2);
            if (g2 != null && g2.o) {
                zed.i();
                g2.p = null;
                zed.a.remove(g2.a);
                ffdVar2.n();
                ffdVar2.f = null;
                ffdVar2.g = null;
                ffdVar2.d = null;
                zed.E();
            }
            this.w = null;
        }
        this.e.r();
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        wb wbVar = this.h;
        int left = wbVar.getLeft();
        jd jdVar = this.f;
        canvas.translate(left - jdVar.getScrollX(), wbVar.getTop() - jdVar.getScrollY());
        this.e.c(canvas, wbVar.getWidth());
        canvas.restore();
    }

    public final void f() {
        boolean o;
        String d;
        String str;
        if (!this.G && this.w != null && this.E && this.F && getWidth() > 0 && getHeight() > 0) {
            this.G = true;
            this.w.m(getWidth());
            h();
            ffd ffdVar = this.w;
            int[] iArr = rfd.a;
            k0c k0cVar = this.c;
            if (k0cVar != null) {
                o = k0cVar.a();
            } else {
                o = p0c.I.o();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (o) {
                    str = "dark";
                } else {
                    str = "light";
                }
                jSONObject.put("colorScheme", str);
                JSONObject u = by0.u(k0cVar, true);
                if (u != null) {
                    jSONObject.put("params", u);
                }
                JSONObject f = rfd.f();
                f.put("padding", "8px 16px");
                jSONObject.put("text", f);
                d = jSONObject.toString();
            } catch (Exception e) {
                zf4.g(e, true);
                d = rfd.d(o);
            }
            ffdVar.k(d);
            ffd ffdVar2 = this.w;
            kfd kfdVar = this.e;
            kfdVar.b(ffdVar2);
            kfdVar.q(true);
            wed g = zed.g(this.w);
            if (g != null) {
                g.p = this;
            }
            zed.u(this.w);
            wb wbVar = this.h;
            wbVar.requestLayout();
            wbVar.invalidate();
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            kfd kfdVar = this.e;
            kfdVar.q(false);
            kfdVar.r();
            ffd ffdVar = this.w;
            if (ffdVar != null) {
                zed.r(ffdVar);
            }
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    public final void h() {
        if (this.w != null && getHeight() > 0) {
            float f = bm.p;
            ffd ffdVar = this.w;
            Rect rect = this.x;
            float f2 = rect.top / f;
            float f3 = rect.bottom / f;
            float f4 = rect.left / f;
            float f5 = rect.right / f;
            float f6 = this.y / f;
            float M = bm.M(72.0f) / f;
            float height = getHeight() / f;
            synchronized (ffdVar) {
                String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(M), Float.valueOf(height));
                if (format.equals(ffdVar.w)) {
                    return;
                }
                ffdVar.w = format;
                ffdVar.x = true;
                bm.g3(new efd(ffdVar, (byte) 1));
            }
        }
    }

    @Override
    public final void i() {
        this.h.invalidate();
        this.d.a();
    }

    @Override
    public final void j() {
        this.h.requestLayout();
    }

    public final void k() {
        String M0;
        ss0 ss0Var = this.d;
        vs0 vs0Var = ss0Var.a;
        TLRPC.Dialog S0 = vs0Var.getMessagesController().S0(vs0Var.a);
        if (S0 != null && S0.top_message != 0 && !ss0Var.a.e0()) {
            vs0 vs0Var2 = ss0Var.a;
            TLRPC.User Z1 = vs0Var2.getMessagesController().Z1(Long.valueOf(vs0Var2.a));
            if (Z1 != null && Z1.bot_has_main_app) {
                M0 = wi6.M0(2131746300, null);
            } else {
                M0 = wi6.M0(2131752987, null);
            }
        } else {
            M0 = wi6.M0(2131744396, null);
        }
        this.r.i(M0, false, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = true;
        f();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E = false;
        g();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ffd ffdVar = this.w;
        if (ffdVar != null && this.G) {
            ffdVar.m(i);
            h();
        }
        bm.g3(new vz(this, (byte) 27));
    }

    public void setActive(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            f();
        } else {
            g();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        h();
    }

    public void setWidget(TL_bots.TL_botProfileWidget tL_botProfileWidget) {
        ffd ffdVar;
        ConcurrentHashMap concurrentHashMap = zed.a;
        if (tL_botProfileWidget != null && tL_botProfileWidget.payload != null) {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(tL_botProfileWidget.payload));
            sb.append("/");
            sb.append(tL_botProfileWidget.can_query ? 1 : 0);
            sb.append(tL_botProfileWidget.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = zed.a;
            wed wedVar = (wed) concurrentHashMap2.get(sb2);
            if (wedVar == null) {
                wed wedVar2 = new wed(sb2, i, j, tL_botProfileWidget);
                concurrentHashMap2.put(sb2, wedVar2);
                en7 a0 = en7.a0(wedVar2.b);
                a0.a.b(new c5d(a0, wedVar2, (byte) 25));
            } else {
                wedVar.s = tL_botProfileWidget.public_data_hash;
                zed.a(wedVar, zed.C(tL_botProfileWidget.chat_data), zed.C(tL_botProfileWidget.public_data));
            }
            ffdVar = zed.h(sb2);
        } else {
            ffdVar = null;
        }
        if (ffdVar == this.w) {
            return;
        }
        c();
        this.w = ffdVar;
        f();
    }

    @Override
    public final void d() {
    }

    @Override
    public void setCursor(String str) {
    }
}
