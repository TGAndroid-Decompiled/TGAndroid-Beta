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
public abstract class zab extends FrameLayout implements oxb {
    public final Window a;
    public final xg0 b;
    public final xg0 c;
    public final cm1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final e09 h;
    public final ArrayList n;
    public bbb r;
    public final int s;

    public zab(Context context, int i, wg0 wg0Var, rxb rxbVar) {
        super(context);
        tza tzaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout i2 = ms9.i(context, 1);
        this.h = new e09(context, (byte) 12);
        cm1 cm1Var = new cm1(getContext(), rxbVar);
        this.d = cm1Var;
        ?? obj = new Object();
        TextView textView = cm1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final zab b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zab zabVar = this.b;
                switch (b) {
                    case 0:
                        zabVar.h(true);
                        return;
                    case 1:
                        zabVar.c();
                        return;
                    default:
                        zabVar.c.c(false);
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
                            tzaVar = xg0Var;
                        } else {
                            this.b = new xg0(getContext(), null);
                            xg0 xg0Var2 = new xg0(getContext(), null);
                            this.c = xg0Var2;
                            xg0Var2.u0.E = true;
                            tzaVar = xg0Var2;
                        }
                    } else {
                        xza xzaVar = new xza(getContext());
                        this.b = xzaVar;
                        xzaVar.u0.F = true;
                        ?? xzaVar2 = new xza(getContext());
                        xzaVar2.N1 = -1;
                        xzaVar2.O1 = new RectF();
                        xzaVar2.Q1 = bm.M(9.0f);
                        xzaVar2.R1 = bm.M(13.0f);
                        xzaVar2.S1 = new String[101];
                        xzaVar2.U1 = 1.0f;
                        xzaVar2.V1 = 0;
                        xzaVar2.W1 = -1;
                        xzaVar2.X1 = -1;
                        for (int i3 = 1; i3 <= 100; i3++) {
                            xzaVar2.S1[i3] = ds1.q(i3, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        xzaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        xzaVar2.i1 = true;
                        this.c = xzaVar2;
                        tzaVar = xzaVar2;
                    }
                } else {
                    xg0 xg0Var3 = new xg0(getContext(), null);
                    xg0Var3.x0 = true;
                    xg0Var3.y0 = true;
                    this.b = xg0Var3;
                    xg0 xg0Var4 = new xg0(getContext(), null);
                    this.c = xg0Var4;
                    xg0Var4.u0.E = true;
                    tzaVar = xg0Var4;
                }
            } else {
                this.b = new tza(getContext(), rxbVar);
                tza tzaVar2 = new tza(getContext(), rxbVar);
                this.c = tzaVar2;
                tzaVar2.u0.E = true;
                tzaVar = tzaVar2;
            }
        } else {
            this.b = new xg0(getContext(), rxbVar);
            xg0 xg0Var5 = new xg0(getContext(), rxbVar);
            this.c = xg0Var5;
            xg0Var5.u0.E = true;
            tzaVar = xg0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = wg0Var;
        tzaVar.a = wg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(tzaVar);
        frameLayout.addView(tzaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, x2f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, x2f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        xyb.X(textView2, vxb.m5, rxbVar);
        this.b.setDateSelectionListener(new jpa(this, (byte) 12));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final zab b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zab zabVar = this.b;
                switch (b) {
                    case 0:
                        zabVar.h(true);
                        return;
                    case 1:
                        zabVar.c();
                        return;
                    default:
                        zabVar.c.c(false);
                        return;
                }
            }
        });
        tzaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final zab b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zab zabVar = this.b;
                switch (b) {
                    case 0:
                        zabVar.h(true);
                        return;
                    case 1:
                        zabVar.c();
                        return;
                    default:
                        zabVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        tzaVar.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, x2f.c(52.0f, -1));
        i2.addView(frameLayout, x2f.c(-2.0f, -1));
        i2.addView(this.h, x2f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        gm1 gm1Var = xg0Var.h0;
        obj.b = gm1Var.l;
        obj.a = gm1Var.k;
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
            if (((zl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((zl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((zl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((zl1) this.r.d.d.get(i)).a[binarySearch];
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
                zab zabVar = zab.this;
                xg0 xg0Var3 = zabVar.b;
                float f6 = xg0Var3.G0;
                gm1 gm1Var2 = xg0Var3.h0;
                float f7 = gm1Var2.l;
                float f8 = gm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - xg0.l1;
                RectF rectF = xg0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                ycc yccVar = obj;
                yccVar.e = (height * (1.0f - f3)) + f10;
                yccVar.d = (xg0Var3.H0 * yccVar.c) - f9;
                yccVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0 xg0Var4 = zabVar.c;
                xg0Var4.invalidate();
                xg0Var4.q(yccVar);
                xg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new sb4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        am1 am1Var;
        ArrayList arrayList;
        int i;
        xg0 xg0Var = this.b;
        xg0Var.G();
        xg0Var.invalidate();
        xg0 xg0Var2 = this.c;
        xg0Var2.G();
        xg0Var2.invalidate();
        cm1 cm1Var = this.d;
        cm1Var.a();
        cm1Var.invalidate();
        bbb bbbVar = this.r;
        if (bbbVar != null && (am1Var = bbbVar.d) != null && (arrayList = am1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((zl1) this.r.d.d.get(i2)).g >= 0 && vxb.d1(((zl1) this.r.d.d.get(i2)).g)) {
                    i = vxb.v0(null, ((zl1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (hp2.h(vxb.v0(null, vxb.X5, false)) > 0.5d ? 1 : (hp2.h(vxb.v0(null, vxb.X5, false)) == 0.5d ? 0 : -1));
                    bbb bbbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((zl1) bbbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((zl1) bbbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    no4 no4Var = ((yab) arrayList2.get(i2)).a;
                    no4Var.getClass();
                    no4Var.r = vxb.v0(null, vxb.X5, false);
                    no4Var.w = -1;
                    no4Var.s = i;
                    no4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(vxb.v0(null, vxb.b6, false));
        this.f.setTextColor(vxb.v0(null, vxb.m5, false));
    }

    public final void e(bbb bbbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (bbbVar != null) {
            String str = bbbVar.j;
            cm1 cm1Var = this.d;
            cm1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            xg0 xg0Var = this.b;
            xg0Var.setLandscape(z2);
            ArrayList arrayList = xg0Var.d;
            gm1 gm1Var = xg0Var.h0;
            xg0 xg0Var2 = this.c;
            xg0Var2.setLandscape(z2);
            this.r = bbbVar;
            boolean z4 = bbbVar.l;
            ArrayList arrayList2 = this.n;
            e09 e09Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !bbbVar.a) {
                textView.setVisibility(8);
                d96 d96Var = xg0Var.u0;
                boolean z5 = bbbVar.n;
                d96Var.a = z5;
                cm1Var.c(!z5);
                if (bbbVar.d == null && bbbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(bbbVar);
                    xg0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (xg0Var.D(bbbVar.d) && bbbVar.h) {
                    gm1Var.k = 0.0f;
                    gm1Var.l = 1.0f;
                    gm1Var.a.A(true, false, false);
                }
                cm1Var.setUseWeekInterval(bbbVar.o);
                xg0Var.u0.setUseWeek(bbbVar.o);
                d96 d96Var2 = xg0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                d96Var2.G = z3;
                xg0Var2.u0.G = false;
                d96Var2.setEnabled(d96Var2.G);
                d96 d96Var3 = xg0Var2.u0;
                d96Var3.setEnabled(d96Var3.G);
                int size = arrayList.size();
                e09Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        cb6 cb6Var = (cb6) arrayList.get(i);
                        yab yabVar = new yab(this, i);
                        yabVar.b = cb6Var;
                        String str2 = cb6Var.a.d;
                        no4 no4Var = yabVar.a;
                        no4Var.setText(str2);
                        no4Var.a(cb6Var.n, false);
                        no4Var.setOnTouchListener(new Object());
                        no4Var.setOnClickListener(new gy8(yabVar, cb6Var, (byte) 25));
                        no4Var.setOnLongClickListener(new v0(yabVar, cb6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    xg0Var.t0 = Arrays.binarySearch(xg0Var.i0.a, j);
                    xg0Var.v0 = true;
                    xg0Var.u0.setVisibility(0);
                    xg0Var.w0 = 1.0f;
                    xg0Var.x((xg0Var.H0 * gm1Var.k) - xg0.l1);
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
                    ofFloat.addUpdateListener(new aaa(this, (byte) 20));
                    ofFloat.addListener(new xab(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = bbbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            e09Var.removeAllViews();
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
        am1 am1Var = this.r.e;
        xg0 xg0Var2 = this.c;
        if (!z || xg0Var2.getVisibility() != 0) {
            xg0Var2.J(am1Var, selectedDate);
        }
        xg0Var2.D(am1Var);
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
                    if (i3 < am1Var.d.size()) {
                        if (((zl1) am1Var.d.get(i3)).c.equals(((zl1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((yab) arrayList.get(i)).a.b;
                            ((cb6) arrayList2.get(i3)).n = z3;
                            cb6 cb6Var = (cb6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            cb6Var.o = f;
                            ((yab) arrayList.get(i)).a.c = true;
                            ((yab) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((yab) arrayList.get(i)).a.c = false;
                    ((yab) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((yab) arrayList.get(i4)).a.c = true;
                    ((yab) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
        cm1 cm1Var = this.d;
        if (!z) {
            xg0Var2.d();
            cm1Var.d(selectedDate, true);
        }
        xg0Var2.setHeader(cm1Var);
        xg0Var.setHeader(null);
        if (z) {
            xg0Var.setVisibility(4);
            xg0Var2.setVisibility(0);
            xg0Var.z0 = (byte) 0;
            xg0Var2.z0 = (byte) 0;
            xg0Var.K = false;
            xg0Var2.K = true;
            cm1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new xab(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        am1 am1Var;
        bbb bbbVar = this.r;
        if (bbbVar != null && (am1Var = bbbVar.d) != null && am1Var.a != null) {
            cm1 cm1Var = this.d;
            TextView textView = cm1Var.d;
            xg0 xg0Var = this.b;
            cm1Var.b(xg0Var.getStartDate(), xg0Var.getEndDate());
            TextView textView2 = cm1Var.a;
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
            xg0Var.setHeader(cm1Var);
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
                    yab yabVar = (yab) obj;
                    yabVar.a.setAlpha(1.0f);
                    yabVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new xab(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                yab yabVar2 = (yab) obj2;
                yabVar2.a.animate().alpha(1.0f).start();
                yabVar2.a.c = true;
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

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(bbb bbbVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
