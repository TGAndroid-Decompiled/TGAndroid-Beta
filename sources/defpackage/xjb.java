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
public abstract class xjb extends FrameLayout implements w6c {
    public final Window a;
    public final ji0 b;
    public final ji0 c;
    public final un1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final s79 h;
    public final ArrayList n;
    public zjb r;
    public final int s;

    public xjb(Context context, int i, ii0 ii0Var, z6c z6cVar) {
        super(context);
        r8b r8bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = hd9.j(context, 1);
        this.h = new s79(context, (byte) 11);
        un1 un1Var = new un1(getContext(), z6cVar);
        this.d = un1Var;
        ?? obj = new Object();
        TextView textView = un1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final xjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xjb xjbVar = this.b;
                switch (b) {
                    case 0:
                        xjbVar.h(true);
                        return;
                    case 1:
                        xjbVar.c();
                        return;
                    default:
                        xjbVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new ji0(getContext(), null);
                            ji0 ji0Var = new ji0(getContext(), null);
                            this.c = ji0Var;
                            ji0Var.x0.H = true;
                            r8bVar = ji0Var;
                        } else {
                            this.b = new ji0(getContext(), null);
                            ji0 ji0Var2 = new ji0(getContext(), null);
                            this.c = ji0Var2;
                            ji0Var2.x0.H = true;
                            r8bVar = ji0Var2;
                        }
                    } else {
                        v8b v8bVar = new v8b(getContext());
                        this.b = v8bVar;
                        v8bVar.x0.I = true;
                        ?? v8bVar2 = new v8b(getContext());
                        v8bVar2.Q1 = -1;
                        v8bVar2.R1 = new RectF();
                        v8bVar2.T1 = cn.M(9.0f);
                        v8bVar2.U1 = cn.M(13.0f);
                        v8bVar2.V1 = new String[101];
                        v8bVar2.X1 = 1.0f;
                        v8bVar2.Y1 = 0;
                        v8bVar2.Z1 = -1;
                        v8bVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            v8bVar2.V1[i2] = bs1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        v8bVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        v8bVar2.l1 = true;
                        this.c = v8bVar2;
                        r8bVar = v8bVar2;
                    }
                } else {
                    ji0 ji0Var3 = new ji0(getContext(), null);
                    ji0Var3.A0 = true;
                    ji0Var3.B0 = true;
                    this.b = ji0Var3;
                    ji0 ji0Var4 = new ji0(getContext(), null);
                    this.c = ji0Var4;
                    ji0Var4.x0.H = true;
                    r8bVar = ji0Var4;
                }
            } else {
                this.b = new r8b(getContext(), z6cVar);
                r8b r8bVar2 = new r8b(getContext(), z6cVar);
                this.c = r8bVar2;
                r8bVar2.x0.H = true;
                r8bVar = r8bVar2;
            }
        } else {
            this.b = new ji0(getContext(), z6cVar);
            ji0 ji0Var5 = new ji0(getContext(), z6cVar);
            this.c = ji0Var5;
            ji0Var5.x0.H = true;
            r8bVar = ji0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = ii0Var;
        r8bVar.a = ii0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(r8bVar);
        frameLayout.addView(r8bVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, eff.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, eff.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        f8c.X(textView2, d7c.m5, z6cVar);
        this.b.setDateSelectionListener(new cka(this, (byte) 17));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final xjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xjb xjbVar = this.b;
                switch (b) {
                    case 0:
                        xjbVar.h(true);
                        return;
                    case 1:
                        xjbVar.c();
                        return;
                    default:
                        xjbVar.c.c(false);
                        return;
                }
            }
        });
        r8bVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final xjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xjb xjbVar = this.b;
                switch (b) {
                    case 0:
                        xjbVar.h(true);
                        return;
                    case 1:
                        xjbVar.c();
                        return;
                    default:
                        xjbVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        r8bVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, eff.c(52.0f, -1));
        j.addView(frameLayout, eff.c(-2.0f, -1));
        j.addView(this.h, eff.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            j.setClipChildren(false);
            j.setClipToPadding(false);
        }
        addView(j);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        ji0 ji0Var = this.b;
        ji0Var.N = false;
        ji0 ji0Var2 = this.c;
        ji0Var2.N = false;
        ji0Var.C0 = (byte) 2;
        ji0Var2.C0 = (byte) 1;
        final ?? obj = new Object();
        yn1 yn1Var = ji0Var.k0;
        obj.b = yn1Var.l;
        obj.a = yn1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        ji0Var2.setVisibility(0);
        ji0Var2.D0 = obj;
        ji0Var.D0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((rn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((rn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((rn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((rn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = ji0Var.x;
        final float f3 = (f - f2) / (ji0Var.w - f2);
        ji0Var.q(obj);
        ji0Var2.q(obj);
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
                xjb xjbVar = xjb.this;
                ji0 ji0Var3 = xjbVar.b;
                float f6 = ji0Var3.J0;
                yn1 yn1Var2 = ji0Var3.k0;
                float f7 = yn1Var2.l;
                float f8 = yn1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ji0.o1;
                RectF rectF = ji0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                vmc vmcVar = obj;
                vmcVar.e = (height * (1.0f - f3)) + f10;
                vmcVar.d = (ji0Var3.K0 * vmcVar.c) - f9;
                vmcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0 ji0Var4 = xjbVar.c;
                ji0Var4.invalidate();
                ji0Var4.q(vmcVar);
                ji0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new kg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        sn1 sn1Var;
        ArrayList arrayList;
        int i;
        ji0 ji0Var = this.b;
        ji0Var.G();
        ji0Var.invalidate();
        ji0 ji0Var2 = this.c;
        ji0Var2.G();
        ji0Var2.invalidate();
        un1 un1Var = this.d;
        un1Var.a();
        un1Var.invalidate();
        zjb zjbVar = this.r;
        if (zjbVar != null && (sn1Var = zjbVar.d) != null && (arrayList = sn1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((rn1) this.r.d.d.get(i2)).g >= 0 && d7c.e1(((rn1) this.r.d.d.get(i2)).g)) {
                    i = d7c.v0(null, ((rn1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (mr2.h(d7c.v0(null, d7c.X5, false)) > 0.5d ? 1 : (mr2.h(d7c.v0(null, d7c.X5, false)) == 0.5d ? 0 : -1));
                    zjb zjbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((rn1) zjbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((rn1) zjbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    mt4 mt4Var = ((wjb) arrayList2.get(i2)).a;
                    mt4Var.getClass();
                    mt4Var.r = d7c.v0(null, d7c.X5, false);
                    mt4Var.w = -1;
                    mt4Var.s = i;
                    mt4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(d7c.v0(null, d7c.b6, false));
        this.f.setTextColor(d7c.v0(null, d7c.m5, false));
    }

    public final void e(zjb zjbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (zjbVar != null) {
            String str = zjbVar.j;
            un1 un1Var = this.d;
            un1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ji0 ji0Var = this.b;
            ji0Var.setLandscape(z2);
            ArrayList arrayList = ji0Var.d;
            yn1 yn1Var = ji0Var.k0;
            ji0 ji0Var2 = this.c;
            ji0Var2.setLandscape(z2);
            this.r = zjbVar;
            boolean z4 = zjbVar.l;
            ArrayList arrayList2 = this.n;
            s79 s79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !zjbVar.a) {
                textView.setVisibility(8);
                sf6 sf6Var = ji0Var.x0;
                boolean z5 = zjbVar.n;
                sf6Var.a = z5;
                un1Var.c(!z5);
                if (zjbVar.d == null && zjbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(zjbVar);
                    ji0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (ji0Var.D(zjbVar.d) && zjbVar.h) {
                    yn1Var.k = 0.0f;
                    yn1Var.l = 1.0f;
                    yn1Var.a.A(true, false, false);
                }
                un1Var.setUseWeekInterval(zjbVar.o);
                ji0Var.x0.setUseWeek(zjbVar.o);
                sf6 sf6Var2 = ji0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sf6Var2.J = z3;
                ji0Var2.x0.J = false;
                sf6Var2.setEnabled(sf6Var2.J);
                sf6 sf6Var3 = ji0Var2.x0;
                sf6Var3.setEnabled(sf6Var3.J);
                int size = arrayList.size();
                s79Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        sh6 sh6Var = (sh6) arrayList.get(i);
                        wjb wjbVar = new wjb(this, i);
                        wjbVar.b = sh6Var;
                        String str2 = sh6Var.a.d;
                        mt4 mt4Var = wjbVar.a;
                        mt4Var.setText(str2);
                        mt4Var.a(sh6Var.n, false);
                        mt4Var.setOnTouchListener(new Object());
                        mt4Var.setOnClickListener(new t59(wjbVar, sh6Var, (byte) 25));
                        mt4Var.setOnLongClickListener(new u0(wjbVar, sh6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    ji0Var.w0 = Arrays.binarySearch(ji0Var.l0.a, j);
                    ji0Var.y0 = true;
                    ji0Var.x0.setVisibility(0);
                    ji0Var.z0 = 1.0f;
                    ji0Var.x((ji0Var.K0 * yn1Var.k) - ji0.o1);
                    try {
                        ji0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    ji0Var.invalidate();
                }
                d();
                if (z) {
                    ji0Var.C0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    ji0Var.D0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new nfa(this, (byte) 23));
                    ofFloat.addListener(new vjb(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = zjbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            s79Var.removeAllViews();
            arrayList2.clear();
            ji0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        ji0 ji0Var = this.b;
        long selectedDate = ji0Var.getSelectedDate();
        sn1 sn1Var = this.r.e;
        ji0 ji0Var2 = this.c;
        if (!z || ji0Var2.getVisibility() != 0) {
            ji0Var2.J(sn1Var, selectedDate);
        }
        ji0Var2.D(sn1Var);
        ArrayList arrayList2 = ji0Var2.d;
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
                    if (i3 < sn1Var.d.size()) {
                        if (((rn1) sn1Var.d.get(i3)).c.equals(((rn1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((wjb) arrayList.get(i)).a.b;
                            ((sh6) arrayList2.get(i3)).n = z3;
                            sh6 sh6Var = (sh6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            sh6Var.o = f;
                            ((wjb) arrayList.get(i)).a.c = true;
                            ((wjb) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((wjb) arrayList.get(i)).a.c = false;
                    ((wjb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((wjb) arrayList.get(i4)).a.c = true;
                    ((wjb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ji0Var.x0.setAlpha(0.0f);
        ji0Var.z0 = 0.0f;
        ji0Var.y0 = false;
        ji0Var.m1 = false;
        ji0Var2.G();
        un1 un1Var = this.d;
        if (!z) {
            ji0Var2.d();
            un1Var.d(selectedDate, true);
        }
        ji0Var2.setHeader(un1Var);
        ji0Var.setHeader(null);
        if (z) {
            ji0Var.setVisibility(4);
            ji0Var2.setVisibility(0);
            ji0Var.C0 = (byte) 0;
            ji0Var2.C0 = (byte) 0;
            ji0Var.N = false;
            ji0Var2.N = true;
            un1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new vjb(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        sn1 sn1Var;
        zjb zjbVar = this.r;
        if (zjbVar != null && (sn1Var = zjbVar.d) != null && sn1Var.a != null) {
            un1 un1Var = this.d;
            TextView textView = un1Var.d;
            ji0 ji0Var = this.b;
            un1Var.b(ji0Var.getStartDate(), ji0Var.getEndDate());
            TextView textView2 = un1Var.a;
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
                textView.setPivotY(cn.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            ji0Var.x0.f.setAlpha(1.0f);
            ji0 ji0Var2 = this.c;
            ji0Var2.setHeader(null);
            long selectedDate = ji0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            ji0Var.setVisibility(0);
            ji0Var2.d();
            ji0Var2.setHeader(null);
            ji0Var.setHeader(un1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                ji0Var2.setVisibility(4);
                ji0Var.N = true;
                ji0Var2.N = false;
                ji0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wjb wjbVar = (wjb) obj;
                    wjbVar.a.setAlpha(1.0f);
                    wjbVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new vjb(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                wjb wjbVar2 = (wjb) obj2;
                wjbVar2.a.animate().alpha(1.0f).start();
                wjbVar2.a.c = true;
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
            rk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(zjb zjbVar) {
    }
}
