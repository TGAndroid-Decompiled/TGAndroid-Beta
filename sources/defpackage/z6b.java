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
public abstract class z6b extends FrameLayout implements ptb {
    public final Window a;
    public final ng0 b;
    public final ng0 c;
    public final sl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final sw8 h;
    public final ArrayList n;
    public b7b r;
    public final int s;

    public z6b(Context context, int i, mg0 mg0Var, stb stbVar) {
        super(context);
        xva xvaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout i2 = ep9.i(context, 1);
        this.h = new sw8(context, (byte) 12);
        sl1 sl1Var = new sl1(getContext(), stbVar);
        this.d = sl1Var;
        ?? obj = new Object();
        TextView textView = sl1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z6b z6bVar = this.b;
                switch (b) {
                    case 0:
                        z6bVar.h(true);
                        return;
                    case 1:
                        z6bVar.c();
                        return;
                    default:
                        z6bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new ng0(getContext(), null);
                            ng0 ng0Var = new ng0(getContext(), null);
                            this.c = ng0Var;
                            ng0Var.u0.E = true;
                            xvaVar = ng0Var;
                        } else {
                            this.b = new ng0(getContext(), null);
                            ng0 ng0Var2 = new ng0(getContext(), null);
                            this.c = ng0Var2;
                            ng0Var2.u0.E = true;
                            xvaVar = ng0Var2;
                        }
                    } else {
                        bwa bwaVar = new bwa(getContext());
                        this.b = bwaVar;
                        bwaVar.u0.F = true;
                        ?? bwaVar2 = new bwa(getContext());
                        bwaVar2.N1 = -1;
                        bwaVar2.O1 = new RectF();
                        bwaVar2.Q1 = pl.M(9.0f);
                        bwaVar2.R1 = pl.M(13.0f);
                        bwaVar2.S1 = new String[101];
                        bwaVar2.U1 = 1.0f;
                        bwaVar2.V1 = 0;
                        bwaVar2.W1 = -1;
                        bwaVar2.X1 = -1;
                        for (int i3 = 1; i3 <= 100; i3++) {
                            bwaVar2.S1[i3] = dq1.o(i3, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        bwaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        bwaVar2.i1 = true;
                        this.c = bwaVar2;
                        xvaVar = bwaVar2;
                    }
                } else {
                    ng0 ng0Var3 = new ng0(getContext(), null);
                    ng0Var3.x0 = true;
                    ng0Var3.y0 = true;
                    this.b = ng0Var3;
                    ng0 ng0Var4 = new ng0(getContext(), null);
                    this.c = ng0Var4;
                    ng0Var4.u0.E = true;
                    xvaVar = ng0Var4;
                }
            } else {
                this.b = new xva(getContext(), stbVar);
                xva xvaVar2 = new xva(getContext(), stbVar);
                this.c = xvaVar2;
                xvaVar2.u0.E = true;
                xvaVar = xvaVar2;
            }
        } else {
            this.b = new ng0(getContext(), stbVar);
            ng0 ng0Var5 = new ng0(getContext(), stbVar);
            this.c = ng0Var5;
            ng0Var5.u0.E = true;
            xvaVar = ng0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = mg0Var;
        xvaVar.a = mg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(xvaVar);
        frameLayout.addView(xvaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, sye.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, sye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        uub.X(textView2, wtb.s5, stbVar);
        this.b.setDateSelectionListener(new xoa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z6b z6bVar = this.b;
                switch (b) {
                    case 0:
                        z6bVar.h(true);
                        return;
                    case 1:
                        z6bVar.c();
                        return;
                    default:
                        z6bVar.c.c(false);
                        return;
                }
            }
        });
        xvaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z6b z6bVar = this.b;
                switch (b) {
                    case 0:
                        z6bVar.h(true);
                        return;
                    case 1:
                        z6bVar.c();
                        return;
                    default:
                        z6bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        xvaVar.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, sye.c(52.0f, -1));
        i2.addView(frameLayout, sye.c(-2.0f, -1));
        i2.addView(this.h, sye.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        ng0 ng0Var = this.b;
        ng0Var.K = false;
        ng0 ng0Var2 = this.c;
        ng0Var2.K = false;
        ng0Var.z0 = (byte) 2;
        ng0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        wl1 wl1Var = ng0Var.h0;
        obj.b = wl1Var.l;
        obj.a = wl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        ng0Var2.setVisibility(0);
        ng0Var2.A0 = obj;
        ng0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((pl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((pl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((pl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((pl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = ng0Var.x;
        final float f3 = (f - f2) / (ng0Var.w - f2);
        ng0Var.q(obj);
        ng0Var2.q(obj);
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
                z6b z6bVar = z6b.this;
                ng0 ng0Var3 = z6bVar.b;
                float f6 = ng0Var3.G0;
                wl1 wl1Var2 = ng0Var3.h0;
                float f7 = wl1Var2.l;
                float f8 = wl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ng0.l1;
                RectF rectF = ng0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                x8c x8cVar = obj;
                x8cVar.e = (height * (1.0f - f3)) + f10;
                x8cVar.d = (ng0Var3.H0 * x8cVar.c) - f9;
                x8cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ng0 ng0Var4 = z6bVar.c;
                ng0Var4.invalidate();
                ng0Var4.q(x8cVar);
                ng0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new ya4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        ql1 ql1Var;
        ArrayList arrayList;
        int i;
        ng0 ng0Var = this.b;
        ng0Var.G();
        ng0Var.invalidate();
        ng0 ng0Var2 = this.c;
        ng0Var2.G();
        ng0Var2.invalidate();
        sl1 sl1Var = this.d;
        sl1Var.a();
        sl1Var.invalidate();
        b7b b7bVar = this.r;
        if (b7bVar != null && (ql1Var = b7bVar.d) != null && (arrayList = ql1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((pl1) this.r.d.d.get(i2)).g >= 0 && wtb.d1(((pl1) this.r.d.d.get(i2)).g)) {
                    i = wtb.w0(null, ((pl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (mo2.h(wtb.w0(null, wtb.d6, false)) > 0.5d ? 1 : (mo2.h(wtb.w0(null, wtb.d6, false)) == 0.5d ? 0 : -1));
                    b7b b7bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((pl1) b7bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((pl1) b7bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ln4 ln4Var = ((y6b) arrayList2.get(i2)).a;
                    ln4Var.getClass();
                    ln4Var.r = wtb.w0(null, wtb.d6, false);
                    ln4Var.w = -1;
                    ln4Var.s = i;
                    ln4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(wtb.w0(null, wtb.h6, false));
        this.f.setTextColor(wtb.w0(null, wtb.s5, false));
    }

    public final void e(b7b b7bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (b7bVar != null) {
            String str = b7bVar.j;
            sl1 sl1Var = this.d;
            sl1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ng0 ng0Var = this.b;
            ng0Var.setLandscape(z2);
            ArrayList arrayList = ng0Var.d;
            wl1 wl1Var = ng0Var.h0;
            ng0 ng0Var2 = this.c;
            ng0Var2.setLandscape(z2);
            this.r = b7bVar;
            boolean z4 = b7bVar.l;
            ArrayList arrayList2 = this.n;
            sw8 sw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !b7bVar.a) {
                textView.setVisibility(8);
                o66 o66Var = ng0Var.u0;
                boolean z5 = b7bVar.n;
                o66Var.a = z5;
                sl1Var.c(!z5);
                if (b7bVar.d == null && b7bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(b7bVar);
                    ng0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (ng0Var.D(b7bVar.d) && b7bVar.h) {
                    wl1Var.k = 0.0f;
                    wl1Var.l = 1.0f;
                    wl1Var.a.A(true, false, false);
                }
                sl1Var.setUseWeekInterval(b7bVar.o);
                ng0Var.u0.setUseWeek(b7bVar.o);
                o66 o66Var2 = ng0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                o66Var2.G = z3;
                ng0Var2.u0.G = false;
                o66Var2.setEnabled(o66Var2.G);
                o66 o66Var3 = ng0Var2.u0;
                o66Var3.setEnabled(o66Var3.G);
                int size = arrayList.size();
                sw8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        n86 n86Var = (n86) arrayList.get(i);
                        y6b y6bVar = new y6b(this, i);
                        y6bVar.b = n86Var;
                        String str2 = n86Var.a.d;
                        ln4 ln4Var = y6bVar.a;
                        ln4Var.setText(str2);
                        ln4Var.a(n86Var.n, false);
                        ln4Var.setOnTouchListener(new Object());
                        ln4Var.setOnClickListener(new w29(y6bVar, n86Var, (byte) 24));
                        ln4Var.setOnLongClickListener(new v0(y6bVar, n86Var, (byte) 8));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    ng0Var.t0 = Arrays.binarySearch(ng0Var.i0.a, j);
                    ng0Var.v0 = true;
                    ng0Var.u0.setVisibility(0);
                    ng0Var.w0 = 1.0f;
                    ng0Var.x((ng0Var.H0 * wl1Var.k) - ng0.l1);
                    try {
                        ng0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    ng0Var.invalidate();
                }
                d();
                if (z) {
                    ng0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    ng0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new dja(this, (byte) 13));
                    ofFloat.addListener(new x6b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = b7bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            sw8Var.removeAllViews();
            arrayList2.clear();
            ng0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        ng0 ng0Var = this.b;
        long selectedDate = ng0Var.getSelectedDate();
        ql1 ql1Var = this.r.e;
        ng0 ng0Var2 = this.c;
        if (!z || ng0Var2.getVisibility() != 0) {
            ng0Var2.J(ql1Var, selectedDate);
        }
        ng0Var2.D(ql1Var);
        ArrayList arrayList2 = ng0Var2.d;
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
                    if (i3 < ql1Var.d.size()) {
                        if (((pl1) ql1Var.d.get(i3)).c.equals(((pl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((y6b) arrayList.get(i)).a.b;
                            ((n86) arrayList2.get(i3)).n = z3;
                            n86 n86Var = (n86) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            n86Var.o = f;
                            ((y6b) arrayList.get(i)).a.c = true;
                            ((y6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((y6b) arrayList.get(i)).a.c = false;
                    ((y6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((y6b) arrayList.get(i4)).a.c = true;
                    ((y6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ng0Var.u0.setAlpha(0.0f);
        ng0Var.w0 = 0.0f;
        ng0Var.v0 = false;
        ng0Var.j1 = false;
        ng0Var2.G();
        sl1 sl1Var = this.d;
        if (!z) {
            ng0Var2.d();
            sl1Var.d(selectedDate, true);
        }
        ng0Var2.setHeader(sl1Var);
        ng0Var.setHeader(null);
        if (z) {
            ng0Var.setVisibility(4);
            ng0Var2.setVisibility(0);
            ng0Var.z0 = (byte) 0;
            ng0Var2.z0 = (byte) 0;
            ng0Var.K = false;
            ng0Var2.K = true;
            sl1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new x6b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        ql1 ql1Var;
        b7b b7bVar = this.r;
        if (b7bVar != null && (ql1Var = b7bVar.d) != null && ql1Var.a != null) {
            sl1 sl1Var = this.d;
            TextView textView = sl1Var.d;
            ng0 ng0Var = this.b;
            sl1Var.b(ng0Var.getStartDate(), ng0Var.getEndDate());
            TextView textView2 = sl1Var.a;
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
                textView.setPivotY(pl.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            ng0Var.u0.f.setAlpha(1.0f);
            ng0 ng0Var2 = this.c;
            ng0Var2.setHeader(null);
            long selectedDate = ng0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            ng0Var.setVisibility(0);
            ng0Var2.d();
            ng0Var2.setHeader(null);
            ng0Var.setHeader(sl1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                ng0Var2.setVisibility(4);
                ng0Var.K = true;
                ng0Var2.K = false;
                ng0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    y6b y6bVar = (y6b) obj;
                    y6bVar.a.setAlpha(1.0f);
                    y6bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new x6b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                y6b y6bVar2 = (y6b) obj2;
                y6bVar2.a.animate().alpha(1.0f).start();
                y6bVar2.a.c = true;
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
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(b7b b7bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
