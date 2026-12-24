package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public abstract class zcb extends FrameLayout implements h0c {
    public final Window a;
    public final xg0 b;
    public final xg0 c;
    public final zl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final y19 h;
    public final ArrayList n;
    public bdb r;
    public final int s;

    public zcb(Context context, int i, wg0 wg0Var, k0c k0cVar) {
        super(context);
        v1b v1bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout i2 = nu9.i(context, 1);
        this.h = new y19(context, (byte) 11);
        zl1 zl1Var = new zl1(getContext(), k0cVar);
        this.d = zl1Var;
        ?? obj = new Object();
        TextView textView = zl1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final zcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zcb zcbVar = this.b;
                switch (b) {
                    case 0:
                        zcbVar.h(true);
                        return;
                    case 1:
                        zcbVar.c();
                        return;
                    default:
                        zcbVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new xg0(getContext(), null);
                            xg0 xg0Var = new xg0(getContext(), null);
                            this.c = xg0Var;
                            xg0Var.u0.E = true;
                            v1bVar = xg0Var;
                        } else {
                            this.b = new xg0(getContext(), null);
                            xg0 xg0Var2 = new xg0(getContext(), null);
                            this.c = xg0Var2;
                            xg0Var2.u0.E = true;
                            v1bVar = xg0Var2;
                        }
                    } else {
                        z1b z1bVar = new z1b(getContext());
                        this.b = z1bVar;
                        z1bVar.u0.F = true;
                        ?? z1bVar2 = new z1b(getContext());
                        z1bVar2.N1 = -1;
                        z1bVar2.O1 = new RectF();
                        z1bVar2.Q1 = bm.M(9.0f);
                        z1bVar2.R1 = bm.M(13.0f);
                        z1bVar2.S1 = new String[101];
                        z1bVar2.U1 = 1.0f;
                        z1bVar2.V1 = 0;
                        z1bVar2.W1 = -1;
                        z1bVar2.X1 = -1;
                        for (int i3 = 1; i3 <= 100; i3++) {
                            z1bVar2.S1[i3] = xr1.q(i3, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        z1bVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        z1bVar2.i1 = true;
                        this.c = z1bVar2;
                        v1bVar = z1bVar2;
                    }
                } else {
                    xg0 xg0Var3 = new xg0(getContext(), null);
                    xg0Var3.x0 = true;
                    xg0Var3.y0 = true;
                    this.b = xg0Var3;
                    xg0 xg0Var4 = new xg0(getContext(), null);
                    this.c = xg0Var4;
                    xg0Var4.u0.E = true;
                    v1bVar = xg0Var4;
                }
            } else {
                this.b = new v1b(getContext(), k0cVar);
                v1b v1bVar2 = new v1b(getContext(), k0cVar);
                this.c = v1bVar2;
                v1bVar2.u0.E = true;
                v1bVar = v1bVar2;
            }
        } else {
            this.b = new xg0(getContext(), k0cVar);
            xg0 xg0Var5 = new xg0(getContext(), k0cVar);
            this.c = xg0Var5;
            xg0Var5.u0.E = true;
            v1bVar = xg0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = wg0Var;
        v1bVar.a = wg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(v1bVar);
        frameLayout.addView(v1bVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, n6f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, n6f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        r1c.X(textView2, p0c.m5, k0cVar);
        this.b.setDateSelectionListener(new eea(this, (byte) 16));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final zcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zcb zcbVar = this.b;
                switch (b) {
                    case 0:
                        zcbVar.h(true);
                        return;
                    case 1:
                        zcbVar.c();
                        return;
                    default:
                        zcbVar.c.c(false);
                        return;
                }
            }
        });
        v1bVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final zcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zcb zcbVar = this.b;
                switch (b) {
                    case 0:
                        zcbVar.h(true);
                        return;
                    case 1:
                        zcbVar.c();
                        return;
                    default:
                        zcbVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        v1bVar.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, n6f.c(52.0f, -1));
        i2.addView(frameLayout, n6f.c(-2.0f, -1));
        i2.addView(this.h, n6f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
        }
        addView(i2);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        xg0 xg0Var = this.b;
        xg0Var.K = false;
        xg0 xg0Var2 = this.c;
        xg0Var2.K = false;
        xg0Var.z0 = (byte) 2;
        xg0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        dm1 dm1Var = xg0Var.h0;
        obj.b = dm1Var.l;
        obj.a = dm1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        xg0Var2.setVisibility(0);
        xg0Var2.A0 = obj;
        xg0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((wl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((wl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((wl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((wl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = xg0Var.x;
        final float f3 = (f - f2) / (xg0Var.w - f2);
        xg0Var.q(obj);
        xg0Var2.q(obj);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                zcb zcbVar = zcb.this;
                xg0 xg0Var3 = zcbVar.b;
                float f6 = xg0Var3.G0;
                dm1 dm1Var2 = xg0Var3.h0;
                float f7 = dm1Var2.l;
                float f8 = dm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - xg0.l1;
                RectF rectF = xg0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                yfc yfcVar = obj;
                yfcVar.e = (height * (1.0f - f3)) + f10;
                yfcVar.d = (xg0Var3.H0 * yfcVar.c) - f9;
                yfcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0 xg0Var4 = zcbVar.c;
                xg0Var4.invalidate();
                xg0Var4.q(yfcVar);
                xg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new sb4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        xl1 xl1Var;
        ArrayList arrayList;
        int i;
        xg0 xg0Var = this.b;
        xg0Var.G();
        xg0Var.invalidate();
        xg0 xg0Var2 = this.c;
        xg0Var2.G();
        xg0Var2.invalidate();
        zl1 zl1Var = this.d;
        zl1Var.a();
        zl1Var.invalidate();
        bdb bdbVar = this.r;
        if (bdbVar != null && (xl1Var = bdbVar.d) != null && (arrayList = xl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((wl1) this.r.d.d.get(i2)).g >= 0 && p0c.d1(((wl1) this.r.d.d.get(i2)).g)) {
                    i = p0c.v0(null, ((wl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (fp2.h(p0c.v0(null, p0c.X5, false)) > 0.5d ? 1 : (fp2.h(p0c.v0(null, p0c.X5, false)) == 0.5d ? 0 : -1));
                    bdb bdbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((wl1) bdbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((wl1) bdbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    oo4 oo4Var = ((ycb) arrayList2.get(i2)).a;
                    oo4Var.getClass();
                    oo4Var.r = p0c.v0(null, p0c.X5, false);
                    oo4Var.w = -1;
                    oo4Var.s = i;
                    oo4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(p0c.v0(null, p0c.b6, false));
        this.f.setTextColor(p0c.v0(null, p0c.m5, false));
    }

    public final void e(bdb bdbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (bdbVar != null) {
            String str = bdbVar.j;
            zl1 zl1Var = this.d;
            zl1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            xg0 xg0Var = this.b;
            xg0Var.setLandscape(z2);
            ArrayList arrayList = xg0Var.d;
            dm1 dm1Var = xg0Var.h0;
            xg0 xg0Var2 = this.c;
            xg0Var2.setLandscape(z2);
            this.r = bdbVar;
            boolean z4 = bdbVar.l;
            ArrayList arrayList2 = this.n;
            y19 y19Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !bdbVar.a) {
                textView.setVisibility(8);
                u96 u96Var = xg0Var.u0;
                boolean z5 = bdbVar.n;
                u96Var.a = z5;
                zl1Var.c(!z5);
                if (bdbVar.d == null && bdbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(bdbVar);
                    xg0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (xg0Var.D(bdbVar.d) && bdbVar.h) {
                    dm1Var.k = 0.0f;
                    dm1Var.l = 1.0f;
                    dm1Var.a.A(true, false, false);
                }
                zl1Var.setUseWeekInterval(bdbVar.o);
                xg0Var.u0.setUseWeek(bdbVar.o);
                u96 u96Var2 = xg0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                u96Var2.G = z3;
                xg0Var2.u0.G = false;
                u96Var2.setEnabled(u96Var2.G);
                u96 u96Var3 = xg0Var2.u0;
                u96Var3.setEnabled(u96Var3.G);
                int size = arrayList.size();
                y19Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        tb6 tb6Var = (tb6) arrayList.get(i);
                        ycb ycbVar = new ycb(this, i);
                        ycbVar.b = tb6Var;
                        String str2 = tb6Var.a.d;
                        oo4 oo4Var = ycbVar.a;
                        oo4Var.setText(str2);
                        oo4Var.a(tb6Var.n, false);
                        oo4Var.setOnTouchListener(new Object());
                        oo4Var.setOnClickListener(new b09(ycbVar, tb6Var, (byte) 25));
                        oo4Var.setOnLongClickListener(new v0(ycbVar, tb6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    xg0Var.t0 = Arrays.binarySearch(xg0Var.i0.a, j);
                    xg0Var.v0 = true;
                    xg0Var.u0.setVisibility(0);
                    xg0Var.w0 = 1.0f;
                    xg0Var.x((xg0Var.H0 * dm1Var.k) - xg0.l1);
                    try {
                        xg0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    xg0Var.invalidate();
                }
                d();
                if (z) {
                    xg0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    xg0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new bca(this, (byte) 20));
                    ofFloat.addListener(new xcb(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = bdbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            y19Var.removeAllViews();
            arrayList2.clear();
            xg0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        xg0 xg0Var = this.b;
        long selectedDate = xg0Var.getSelectedDate();
        xl1 xl1Var = this.r.e;
        xg0 xg0Var2 = this.c;
        if (!z || xg0Var2.getVisibility() != 0) {
            xg0Var2.J(xl1Var, selectedDate);
        }
        xg0Var2.D(xl1Var);
        ArrayList arrayList2 = xg0Var2.d;
        if (this.r.d.d.size() > 1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int size = this.r.d.d.size();
                arrayList = this.n;
                if (i >= size) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < xl1Var.d.size()) {
                        if (((wl1) xl1Var.d.get(i3)).c.equals(((wl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((ycb) arrayList.get(i)).a.b;
                            ((tb6) arrayList2.get(i3)).n = z3;
                            tb6 tb6Var = (tb6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            tb6Var.o = f;
                            ((ycb) arrayList.get(i)).a.c = true;
                            ((ycb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                            if (z3) {
                                i2++;
                            }
                            z2 = true;
                        } else {
                            i3++;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (!z2) {
                    ((ycb) arrayList.get(i)).a.c = false;
                    ((ycb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((ycb) arrayList.get(i4)).a.c = true;
                    ((ycb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        xg0Var.u0.setAlpha(0.0f);
        xg0Var.w0 = 0.0f;
        xg0Var.v0 = false;
        xg0Var.j1 = false;
        xg0Var2.G();
        zl1 zl1Var = this.d;
        if (!z) {
            xg0Var2.d();
            zl1Var.d(selectedDate, true);
        }
        xg0Var2.setHeader(zl1Var);
        xg0Var.setHeader(null);
        if (z) {
            xg0Var.setVisibility(4);
            xg0Var2.setVisibility(0);
            xg0Var.z0 = (byte) 0;
            xg0Var2.z0 = (byte) 0;
            xg0Var.K = false;
            xg0Var2.K = true;
            zl1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new xcb(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        xl1 xl1Var;
        bdb bdbVar = this.r;
        if (bdbVar != null && (xl1Var = bdbVar.d) != null && xl1Var.a != null) {
            zl1 zl1Var = this.d;
            TextView textView = zl1Var.d;
            xg0 xg0Var = this.b;
            zl1Var.b(xg0Var.getStartDate(), xg0Var.getEndDate());
            TextView textView2 = zl1Var.a;
            if (z) {
                textView2.setAlpha(0.0f);
                textView2.setScaleX(0.3f);
                textView2.setScaleY(0.3f);
                textView2.setPivotX(0.0f);
                textView2.setPivotY(0.0f);
                textView2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).start();
                textView.setAlpha(1.0f);
                textView.setTranslationX(0.0f);
                textView.setTranslationY(0.0f);
                textView.setScaleX(1.0f);
                textView.setScaleY(1.0f);
                textView.setPivotY(bm.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            xg0Var.u0.f.setAlpha(1.0f);
            xg0 xg0Var2 = this.c;
            xg0Var2.setHeader(null);
            long selectedDate = xg0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            xg0Var.setVisibility(0);
            xg0Var2.d();
            xg0Var2.setHeader(null);
            xg0Var.setHeader(zl1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                xg0Var2.setVisibility(4);
                xg0Var.K = true;
                xg0Var2.K = false;
                xg0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ycb ycbVar = (ycb) obj;
                    ycbVar.a.setAlpha(1.0f);
                    ycbVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new xcb(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                ycb ycbVar2 = (ycb) obj2;
                ycbVar2.a.animate().alpha(1.0f).start();
                ycbVar2.a.c = true;
            }
            a.start();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.b != null && this.c != null && this.d != null && this.e != null && this.f != null) {
                d();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(bdb bdbVar) {
    }
}
