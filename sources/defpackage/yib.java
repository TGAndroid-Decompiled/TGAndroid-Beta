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
public abstract class yib extends FrameLayout implements c6c {
    public final Window a;
    public final ih0 b;
    public final ih0 c;
    public final ym1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final d79 h;
    public final ArrayList n;
    public ajb r;
    public final int s;

    public yib(Context context, int i, hh0 hh0Var, f6c f6cVar) {
        super(context);
        t7b t7bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout k = le9.k(context, 1);
        this.h = new d79(context, (byte) 11);
        ym1 ym1Var = new ym1(getContext(), f6cVar);
        this.d = ym1Var;
        ?? obj = new Object();
        TextView textView = ym1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yib yibVar = this.b;
                switch (b) {
                    case 0:
                        yibVar.h(true);
                        return;
                    case 1:
                        yibVar.c();
                        return;
                    default:
                        yibVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new ih0(getContext(), null);
                            ih0 ih0Var = new ih0(getContext(), null);
                            this.c = ih0Var;
                            ih0Var.x0.H = true;
                            t7bVar = ih0Var;
                        } else {
                            this.b = new ih0(getContext(), null);
                            ih0 ih0Var2 = new ih0(getContext(), null);
                            this.c = ih0Var2;
                            ih0Var2.x0.H = true;
                            t7bVar = ih0Var2;
                        }
                    } else {
                        x7b x7bVar = new x7b(getContext());
                        this.b = x7bVar;
                        x7bVar.x0.I = true;
                        ?? x7bVar2 = new x7b(getContext());
                        x7bVar2.Q1 = -1;
                        x7bVar2.R1 = new RectF();
                        x7bVar2.T1 = cm.M(9.0f);
                        x7bVar2.U1 = cm.M(13.0f);
                        x7bVar2.V1 = new String[101];
                        x7bVar2.X1 = 1.0f;
                        x7bVar2.Y1 = 0;
                        x7bVar2.Z1 = -1;
                        x7bVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            x7bVar2.V1[i2] = fr1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        x7bVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        x7bVar2.l1 = true;
                        this.c = x7bVar2;
                        t7bVar = x7bVar2;
                    }
                } else {
                    ih0 ih0Var3 = new ih0(getContext(), null);
                    ih0Var3.A0 = true;
                    ih0Var3.B0 = true;
                    this.b = ih0Var3;
                    ih0 ih0Var4 = new ih0(getContext(), null);
                    this.c = ih0Var4;
                    ih0Var4.x0.H = true;
                    t7bVar = ih0Var4;
                }
            } else {
                this.b = new t7b(getContext(), f6cVar);
                t7b t7bVar2 = new t7b(getContext(), f6cVar);
                this.c = t7bVar2;
                t7bVar2.x0.H = true;
                t7bVar = t7bVar2;
            }
        } else {
            this.b = new ih0(getContext(), f6cVar);
            ih0 ih0Var5 = new ih0(getContext(), f6cVar);
            this.c = ih0Var5;
            ih0Var5.x0.H = true;
            t7bVar = ih0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = hh0Var;
        t7bVar.a = hh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(t7bVar);
        frameLayout.addView(t7bVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, zdf.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, zdf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        m7c.X(textView2, j6c.m5, f6cVar);
        this.b.setDateSelectionListener(new uva(this, (byte) 14));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final yib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yib yibVar = this.b;
                switch (b) {
                    case 0:
                        yibVar.h(true);
                        return;
                    case 1:
                        yibVar.c();
                        return;
                    default:
                        yibVar.c.c(false);
                        return;
                }
            }
        });
        t7bVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final yib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yib yibVar = this.b;
                switch (b) {
                    case 0:
                        yibVar.h(true);
                        return;
                    case 1:
                        yibVar.c();
                        return;
                    default:
                        yibVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        t7bVar.setVisibility(4);
        this.b.setHeader(this.d);
        k.addView(this.d, zdf.c(52.0f, -1));
        k.addView(frameLayout, zdf.c(-2.0f, -1));
        k.addView(this.h, zdf.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            k.setClipChildren(false);
            k.setClipToPadding(false);
        }
        addView(k);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        ih0 ih0Var = this.b;
        ih0Var.N = false;
        ih0 ih0Var2 = this.c;
        ih0Var2.N = false;
        ih0Var.C0 = (byte) 2;
        ih0Var2.C0 = (byte) 1;
        final ?? obj = new Object();
        cn1 cn1Var = ih0Var.k0;
        obj.b = cn1Var.l;
        obj.a = cn1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        ih0Var2.setVisibility(0);
        ih0Var2.D0 = obj;
        ih0Var.D0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((vm1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((vm1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((vm1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((vm1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = ih0Var.x;
        final float f3 = (f - f2) / (ih0Var.w - f2);
        ih0Var.q(obj);
        ih0Var2.q(obj);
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
                yib yibVar = yib.this;
                ih0 ih0Var3 = yibVar.b;
                float f6 = ih0Var3.J0;
                cn1 cn1Var2 = ih0Var3.k0;
                float f7 = cn1Var2.l;
                float f8 = cn1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ih0.o1;
                RectF rectF = ih0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                zlc zlcVar = obj;
                zlcVar.e = (height * (1.0f - f3)) + f10;
                zlcVar.d = (ih0Var3.K0 * zlcVar.c) - f9;
                zlcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0 ih0Var4 = yibVar.c;
                ih0Var4.invalidate();
                ih0Var4.q(zlcVar);
                ih0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new if4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        wm1 wm1Var;
        ArrayList arrayList;
        int i;
        ih0 ih0Var = this.b;
        ih0Var.G();
        ih0Var.invalidate();
        ih0 ih0Var2 = this.c;
        ih0Var2.G();
        ih0Var2.invalidate();
        ym1 ym1Var = this.d;
        ym1Var.a();
        ym1Var.invalidate();
        ajb ajbVar = this.r;
        if (ajbVar != null && (wm1Var = ajbVar.d) != null && (arrayList = wm1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((vm1) this.r.d.d.get(i2)).g >= 0 && j6c.d1(((vm1) this.r.d.d.get(i2)).g)) {
                    i = j6c.v0(null, ((vm1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (lq2.h(j6c.v0(null, j6c.X5, false)) > 0.5d ? 1 : (lq2.h(j6c.v0(null, j6c.X5, false)) == 0.5d ? 0 : -1));
                    ajb ajbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((vm1) ajbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((vm1) ajbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    is4 is4Var = ((xib) arrayList2.get(i2)).a;
                    is4Var.getClass();
                    is4Var.r = j6c.v0(null, j6c.X5, false);
                    is4Var.w = -1;
                    is4Var.s = i;
                    is4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(j6c.v0(null, j6c.b6, false));
        this.f.setTextColor(j6c.v0(null, j6c.m5, false));
    }

    public final void e(ajb ajbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (ajbVar != null) {
            String str = ajbVar.j;
            ym1 ym1Var = this.d;
            ym1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ih0 ih0Var = this.b;
            ih0Var.setLandscape(z2);
            ArrayList arrayList = ih0Var.d;
            cn1 cn1Var = ih0Var.k0;
            ih0 ih0Var2 = this.c;
            ih0Var2.setLandscape(z2);
            this.r = ajbVar;
            boolean z4 = ajbVar.l;
            ArrayList arrayList2 = this.n;
            d79 d79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !ajbVar.a) {
                textView.setVisibility(8);
                me6 me6Var = ih0Var.x0;
                boolean z5 = ajbVar.n;
                me6Var.a = z5;
                ym1Var.c(!z5);
                if (ajbVar.d == null && ajbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(ajbVar);
                    ih0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (ih0Var.D(ajbVar.d) && ajbVar.h) {
                    cn1Var.k = 0.0f;
                    cn1Var.l = 1.0f;
                    cn1Var.a.A(true, false, false);
                }
                ym1Var.setUseWeekInterval(ajbVar.o);
                ih0Var.x0.setUseWeek(ajbVar.o);
                me6 me6Var2 = ih0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                me6Var2.J = z3;
                ih0Var2.x0.J = false;
                me6Var2.setEnabled(me6Var2.J);
                me6 me6Var3 = ih0Var2.x0;
                me6Var3.setEnabled(me6Var3.J);
                int size = arrayList.size();
                d79Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        lg6 lg6Var = (lg6) arrayList.get(i);
                        xib xibVar = new xib(this, i);
                        xibVar.b = lg6Var;
                        String str2 = lg6Var.a.d;
                        is4 is4Var = xibVar.a;
                        is4Var.setText(str2);
                        is4Var.a(lg6Var.n, false);
                        is4Var.setOnTouchListener(new Object());
                        is4Var.setOnClickListener(new g59(xibVar, lg6Var, (byte) 25));
                        is4Var.setOnLongClickListener(new u0(xibVar, lg6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    ih0Var.w0 = Arrays.binarySearch(ih0Var.l0.a, j);
                    ih0Var.y0 = true;
                    ih0Var.x0.setVisibility(0);
                    ih0Var.z0 = 1.0f;
                    ih0Var.x((ih0Var.K0 * cn1Var.k) - ih0.o1);
                    try {
                        ih0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    ih0Var.invalidate();
                }
                d();
                if (z) {
                    ih0Var.C0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    ih0Var.D0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new vha(this, (byte) 21));
                    ofFloat.addListener(new wib(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = ajbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            d79Var.removeAllViews();
            arrayList2.clear();
            ih0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        ih0 ih0Var = this.b;
        long selectedDate = ih0Var.getSelectedDate();
        wm1 wm1Var = this.r.e;
        ih0 ih0Var2 = this.c;
        if (!z || ih0Var2.getVisibility() != 0) {
            ih0Var2.J(wm1Var, selectedDate);
        }
        ih0Var2.D(wm1Var);
        ArrayList arrayList2 = ih0Var2.d;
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
                    if (i3 < wm1Var.d.size()) {
                        if (((vm1) wm1Var.d.get(i3)).c.equals(((vm1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((xib) arrayList.get(i)).a.b;
                            ((lg6) arrayList2.get(i3)).n = z3;
                            lg6 lg6Var = (lg6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            lg6Var.o = f;
                            ((xib) arrayList.get(i)).a.c = true;
                            ((xib) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((xib) arrayList.get(i)).a.c = false;
                    ((xib) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((xib) arrayList.get(i4)).a.c = true;
                    ((xib) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ih0Var.x0.setAlpha(0.0f);
        ih0Var.z0 = 0.0f;
        ih0Var.y0 = false;
        ih0Var.m1 = false;
        ih0Var2.G();
        ym1 ym1Var = this.d;
        if (!z) {
            ih0Var2.d();
            ym1Var.d(selectedDate, true);
        }
        ih0Var2.setHeader(ym1Var);
        ih0Var.setHeader(null);
        if (z) {
            ih0Var.setVisibility(4);
            ih0Var2.setVisibility(0);
            ih0Var.C0 = (byte) 0;
            ih0Var2.C0 = (byte) 0;
            ih0Var.N = false;
            ih0Var2.N = true;
            ym1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new wib(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        wm1 wm1Var;
        ajb ajbVar = this.r;
        if (ajbVar != null && (wm1Var = ajbVar.d) != null && wm1Var.a != null) {
            ym1 ym1Var = this.d;
            TextView textView = ym1Var.d;
            ih0 ih0Var = this.b;
            ym1Var.b(ih0Var.getStartDate(), ih0Var.getEndDate());
            TextView textView2 = ym1Var.a;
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
                textView.setPivotY(cm.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            ih0Var.x0.f.setAlpha(1.0f);
            ih0 ih0Var2 = this.c;
            ih0Var2.setHeader(null);
            long selectedDate = ih0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            ih0Var.setVisibility(0);
            ih0Var2.d();
            ih0Var2.setHeader(null);
            ih0Var.setHeader(ym1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                ih0Var2.setVisibility(4);
                ih0Var.N = true;
                ih0Var2.N = false;
                ih0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xib xibVar = (xib) obj;
                    xibVar.a.setAlpha(1.0f);
                    xibVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new wib(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                xib xibVar2 = (xib) obj2;
                xibVar2.a.animate().alpha(1.0f).start();
                xibVar2.a.c = true;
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
            pj4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(ajb ajbVar) {
    }
}
