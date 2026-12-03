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
public abstract class y6b extends FrameLayout implements otb {
    public final Window a;
    public final mg0 b;
    public final mg0 c;
    public final rl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final rw8 h;
    public final ArrayList n;
    public a7b r;
    public final int s;

    public y6b(Context context, int i, lg0 lg0Var, rtb rtbVar) {
        super(context);
        wva wvaVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = cn9.j(context, 1);
        this.h = new rw8(context, (byte) 12);
        rl1 rl1Var = new rl1(getContext(), rtbVar);
        this.d = rl1Var;
        ?? obj = new Object();
        TextView textView = rl1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y6b y6bVar = this.b;
                switch (b) {
                    case 0:
                        y6bVar.h(true);
                        return;
                    case 1:
                        y6bVar.c();
                        return;
                    default:
                        y6bVar.c.c(false);
                        return;
                }
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            this.b = new mg0(getContext(), null);
                            mg0 mg0Var = new mg0(getContext(), null);
                            this.c = mg0Var;
                            mg0Var.u0.E = true;
                            wvaVar = mg0Var;
                        } else {
                            this.b = new mg0(getContext(), null);
                            mg0 mg0Var2 = new mg0(getContext(), null);
                            this.c = mg0Var2;
                            mg0Var2.u0.E = true;
                            wvaVar = mg0Var2;
                        }
                    } else {
                        awa awaVar = new awa(getContext());
                        this.b = awaVar;
                        awaVar.u0.F = true;
                        ?? awaVar2 = new awa(getContext());
                        awaVar2.N1 = -1;
                        awaVar2.O1 = new RectF();
                        awaVar2.Q1 = ol.M(9.0f);
                        awaVar2.R1 = ol.M(13.0f);
                        awaVar2.S1 = new String[101];
                        awaVar2.U1 = 1.0f;
                        awaVar2.V1 = 0;
                        awaVar2.W1 = -1;
                        awaVar2.X1 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            awaVar2.S1[i2] = cq1.n(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        awaVar2.P1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        awaVar2.i1 = true;
                        this.c = awaVar2;
                        wvaVar = awaVar2;
                    }
                } else {
                    mg0 mg0Var3 = new mg0(getContext(), null);
                    mg0Var3.x0 = true;
                    mg0Var3.y0 = true;
                    this.b = mg0Var3;
                    mg0 mg0Var4 = new mg0(getContext(), null);
                    this.c = mg0Var4;
                    mg0Var4.u0.E = true;
                    wvaVar = mg0Var4;
                }
            } else {
                this.b = new wva(getContext(), rtbVar);
                wva wvaVar2 = new wva(getContext(), rtbVar);
                this.c = wvaVar2;
                wvaVar2.u0.E = true;
                wvaVar = wvaVar2;
            }
        } else {
            this.b = new mg0(getContext(), rtbVar);
            mg0 mg0Var5 = new mg0(getContext(), rtbVar);
            this.c = mg0Var5;
            mg0Var5.u0.E = true;
            wvaVar = mg0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = lg0Var;
        wvaVar.a = lg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(wvaVar);
        frameLayout.addView(wvaVar.u0, -2, -2);
        frameLayout.addView(radialProgressView, sye.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, sye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        uub.X(textView2, wtb.s5, rtbVar);
        this.b.setDateSelectionListener(new woa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new Object());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y6b y6bVar = this.b;
                switch (b) {
                    case 0:
                        y6bVar.h(true);
                        return;
                    case 1:
                        y6bVar.c();
                        return;
                    default:
                        y6bVar.c.c(false);
                        return;
                }
            }
        });
        wvaVar.u0.setOnClickListener(new View.OnClickListener(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                y6b y6bVar = this.b;
                switch (b) {
                    case 0:
                        y6bVar.h(true);
                        return;
                    case 1:
                        y6bVar.c();
                        return;
                    default:
                        y6bVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        wvaVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, sye.c(52.0f, -1));
        j.addView(frameLayout, sye.c(-2.0f, -1));
        j.addView(this.h, sye.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        mg0 mg0Var = this.b;
        mg0Var.K = false;
        mg0 mg0Var2 = this.c;
        mg0Var2.K = false;
        mg0Var.z0 = (byte) 2;
        mg0Var2.z0 = (byte) 1;
        final ?? obj = new Object();
        vl1 vl1Var = mg0Var.h0;
        obj.b = vl1Var.l;
        obj.a = vl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        obj.c = this.r.d.b[binarySearch];
        mg0Var2.setVisibility(0);
        mg0Var2.A0 = obj;
        mg0Var.A0 = obj;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = ((float) j3) + ((float) (j2 - j3));
        float f2 = mg0Var.x;
        final float f3 = (f - f2) / (mg0Var.w - f2);
        mg0Var.q(obj);
        mg0Var2.q(obj);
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
                y6b y6bVar = y6b.this;
                mg0 mg0Var3 = y6bVar.b;
                float f6 = mg0Var3.G0;
                vl1 vl1Var2 = mg0Var3.h0;
                float f7 = vl1Var2.l;
                float f8 = vl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - mg0.l1;
                RectF rectF = mg0Var3.I0;
                float f10 = rectF.top;
                float height = rectF.height();
                w8c w8cVar = obj;
                w8cVar.e = (height * (1.0f - f3)) + f10;
                w8cVar.d = (mg0Var3.H0 * w8cVar.c) - f9;
                w8cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0 mg0Var4 = y6bVar.c;
                mg0Var4.invalidate();
                mg0Var4.q(w8cVar);
                mg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new xa4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        pl1 pl1Var;
        ArrayList arrayList;
        int i;
        mg0 mg0Var = this.b;
        mg0Var.G();
        mg0Var.invalidate();
        mg0 mg0Var2 = this.c;
        mg0Var2.G();
        mg0Var2.invalidate();
        rl1 rl1Var = this.d;
        rl1Var.a();
        rl1Var.invalidate();
        a7b a7bVar = this.r;
        if (a7bVar != null && (pl1Var = a7bVar.d) != null && (arrayList = pl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((ol1) this.r.d.d.get(i2)).g >= 0 && wtb.d1(((ol1) this.r.d.d.get(i2)).g)) {
                    i = wtb.w0(null, ((ol1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (lo2.h(wtb.w0(null, wtb.d6, false)) > 0.5d ? 1 : (lo2.h(wtb.w0(null, wtb.d6, false)) == 0.5d ? 0 : -1));
                    a7b a7bVar2 = this.r;
                    if (i3 < 0) {
                        i = ((ol1) a7bVar2.d.d.get(i2)).i;
                    } else {
                        i = ((ol1) a7bVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    jn4 jn4Var = ((x6b) arrayList2.get(i2)).a;
                    jn4Var.getClass();
                    jn4Var.r = wtb.w0(null, wtb.d6, false);
                    jn4Var.w = -1;
                    jn4Var.s = i;
                    jn4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(wtb.w0(null, wtb.h6, false));
        this.f.setTextColor(wtb.w0(null, wtb.s5, false));
    }

    public final void e(a7b a7bVar, boolean z) {
        boolean z2;
        boolean z3;
        if (a7bVar != null) {
            String str = a7bVar.j;
            rl1 rl1Var = this.d;
            rl1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            mg0 mg0Var = this.b;
            mg0Var.setLandscape(z2);
            ArrayList arrayList = mg0Var.d;
            vl1 vl1Var = mg0Var.h0;
            mg0 mg0Var2 = this.c;
            mg0Var2.setLandscape(z2);
            this.r = a7bVar;
            boolean z4 = a7bVar.l;
            ArrayList arrayList2 = this.n;
            rw8 rw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !a7bVar.a) {
                textView.setVisibility(8);
                m66 m66Var = mg0Var.u0;
                boolean z5 = a7bVar.n;
                m66Var.a = z5;
                rl1Var.c(!z5);
                if (a7bVar.d == null && a7bVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(a7bVar);
                    mg0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (mg0Var.D(a7bVar.d) && a7bVar.h) {
                    vl1Var.k = 0.0f;
                    vl1Var.l = 1.0f;
                    vl1Var.a.A(true, false, false);
                }
                rl1Var.setUseWeekInterval(a7bVar.o);
                mg0Var.u0.setUseWeek(a7bVar.o);
                m66 m66Var2 = mg0Var.u0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                m66Var2.G = z3;
                mg0Var2.u0.G = false;
                m66Var2.setEnabled(m66Var2.G);
                m66 m66Var3 = mg0Var2.u0;
                m66Var3.setEnabled(m66Var3.G);
                int size = arrayList.size();
                rw8Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        l86 l86Var = (l86) arrayList.get(i);
                        x6b x6bVar = new x6b(this, i);
                        x6bVar.b = l86Var;
                        String str2 = l86Var.a.d;
                        jn4 jn4Var = x6bVar.a;
                        jn4Var.setText(str2);
                        jn4Var.a(l86Var.n, false);
                        jn4Var.setOnTouchListener(new Object());
                        jn4Var.setOnClickListener(new v29(x6bVar, l86Var, (byte) 24));
                        jn4Var.setOnLongClickListener(new v0(x6bVar, l86Var, (byte) 8));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    mg0Var.t0 = Arrays.binarySearch(mg0Var.i0.a, j);
                    mg0Var.v0 = true;
                    mg0Var.u0.setVisibility(0);
                    mg0Var.w0 = 1.0f;
                    mg0Var.x((mg0Var.H0 * vl1Var.k) - mg0.l1);
                    try {
                        mg0Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    g(true);
                } else {
                    h(false);
                    mg0Var.invalidate();
                }
                d();
                if (z) {
                    mg0Var.z0 = (byte) 3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ?? obj = new Object();
                    mg0Var.A0 = obj;
                    obj.f = 0.0f;
                    ofFloat.addUpdateListener(new cja(this, (byte) 13));
                    ofFloat.addListener(new w6b(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = a7bVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            rw8Var.removeAllViews();
            arrayList2.clear();
            mg0Var.D(null);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        boolean z2;
        float f;
        mg0 mg0Var = this.b;
        long selectedDate = mg0Var.getSelectedDate();
        pl1 pl1Var = this.r.e;
        mg0 mg0Var2 = this.c;
        if (!z || mg0Var2.getVisibility() != 0) {
            mg0Var2.J(pl1Var, selectedDate);
        }
        mg0Var2.D(pl1Var);
        ArrayList arrayList2 = mg0Var2.d;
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
                    if (i3 < pl1Var.d.size()) {
                        if (((ol1) pl1Var.d.get(i3)).c.equals(((ol1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((x6b) arrayList.get(i)).a.b;
                            ((l86) arrayList2.get(i3)).n = z3;
                            l86 l86Var = (l86) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            l86Var.o = f;
                            ((x6b) arrayList.get(i)).a.c = true;
                            ((x6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((x6b) arrayList.get(i)).a.c = false;
                    ((x6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((x6b) arrayList.get(i4)).a.c = true;
                    ((x6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        mg0Var.u0.setAlpha(0.0f);
        mg0Var.w0 = 0.0f;
        mg0Var.v0 = false;
        mg0Var.j1 = false;
        mg0Var2.G();
        rl1 rl1Var = this.d;
        if (!z) {
            mg0Var2.d();
            rl1Var.d(selectedDate, true);
        }
        mg0Var2.setHeader(rl1Var);
        mg0Var.setHeader(null);
        if (z) {
            mg0Var.setVisibility(4);
            mg0Var2.setVisibility(0);
            mg0Var.z0 = (byte) 0;
            mg0Var2.z0 = (byte) 0;
            mg0Var.K = false;
            mg0Var2.K = true;
            rl1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new w6b(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        pl1 pl1Var;
        a7b a7bVar = this.r;
        if (a7bVar != null && (pl1Var = a7bVar.d) != null && pl1Var.a != null) {
            rl1 rl1Var = this.d;
            TextView textView = rl1Var.d;
            mg0 mg0Var = this.b;
            rl1Var.b(mg0Var.getStartDate(), mg0Var.getEndDate());
            TextView textView2 = rl1Var.a;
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
                textView.setPivotY(ol.M(40.0f));
                textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
            } else {
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                textView.setAlpha(0.0f);
            }
            mg0Var.u0.f.setAlpha(1.0f);
            mg0 mg0Var2 = this.c;
            mg0Var2.setHeader(null);
            long selectedDate = mg0Var.getSelectedDate();
            this.r.c = 0L;
            int i = 0;
            mg0Var.setVisibility(0);
            mg0Var2.d();
            mg0Var2.setHeader(null);
            mg0Var.setHeader(rl1Var);
            ArrayList arrayList = this.n;
            if (!z) {
                mg0Var2.setVisibility(4);
                mg0Var.K = true;
                mg0Var2.K = false;
                mg0Var.invalidate();
                Window window = this.a;
                if (window != null) {
                    window.clearFlags(16);
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    x6b x6bVar = (x6b) obj;
                    x6bVar.a.setAlpha(1.0f);
                    x6bVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new w6b(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                x6b x6bVar2 = (x6b) obj2;
                x6bVar2.a.animate().alpha(1.0f).start();
                x6bVar2.a.c = true;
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(a7b a7bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
