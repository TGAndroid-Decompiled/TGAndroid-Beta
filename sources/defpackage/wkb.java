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
public abstract class wkb extends FrameLayout implements e8c {
    public final Window a;
    public final ji0 b;
    public final ji0 c;
    public final wn1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final p89 h;
    public final ArrayList n;
    public ykb r;
    public final int s;

    public wkb(Context context, int i, ii0 ii0Var, h8c h8cVar) {
        super(context);
        q9b q9bVar;
        this.n = new ArrayList();
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        LinearLayout j = dg9.j(context, 1);
        this.h = new p89(context, (byte) 11);
        wn1 wn1Var = new wn1(getContext(), h8cVar);
        this.d = wn1Var;
        ?? obj = new Object();
        TextView textView = wn1Var.d;
        textView.setOnTouchListener(obj);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final wkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wkb wkbVar = this.b;
                switch (b) {
                    case 0:
                        wkbVar.h(true);
                        return;
                    case 1:
                        wkbVar.c();
                        return;
                    default:
                        wkbVar.c.c(false);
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
                            q9bVar = ji0Var;
                        } else {
                            this.b = new ji0(getContext(), null);
                            ji0 ji0Var2 = new ji0(getContext(), null);
                            this.c = ji0Var2;
                            ji0Var2.x0.H = true;
                            q9bVar = ji0Var2;
                        }
                    } else {
                        u9b u9bVar = new u9b(getContext());
                        this.b = u9bVar;
                        u9bVar.x0.I = true;
                        ?? u9bVar2 = new u9b(getContext());
                        u9bVar2.Q1 = -1;
                        u9bVar2.R1 = new RectF();
                        u9bVar2.T1 = cn.M(9.0f);
                        u9bVar2.U1 = cn.M(13.0f);
                        u9bVar2.V1 = new String[101];
                        u9bVar2.X1 = 1.0f;
                        u9bVar2.Y1 = 0;
                        u9bVar2.Z1 = -1;
                        u9bVar2.a2 = -1;
                        for (int i2 = 1; i2 <= 100; i2++) {
                            u9bVar2.V1[i2] = ds1.o(i2, "%");
                        }
                        TextPaint textPaint = new TextPaint(1);
                        u9bVar2.S1 = textPaint;
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        textPaint.setColor(-1);
                        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
                        u9bVar2.l1 = true;
                        this.c = u9bVar2;
                        q9bVar = u9bVar2;
                    }
                } else {
                    ji0 ji0Var3 = new ji0(getContext(), null);
                    ji0Var3.A0 = true;
                    ji0Var3.B0 = true;
                    this.b = ji0Var3;
                    ji0 ji0Var4 = new ji0(getContext(), null);
                    this.c = ji0Var4;
                    ji0Var4.x0.H = true;
                    q9bVar = ji0Var4;
                }
            } else {
                this.b = new q9b(getContext(), h8cVar);
                q9b q9bVar2 = new q9b(getContext(), h8cVar);
                this.c = q9bVar2;
                q9bVar2.x0.H = true;
                q9bVar = q9bVar2;
            }
        } else {
            this.b = new ji0(getContext(), h8cVar);
            ji0 ji0Var5 = new ji0(getContext(), h8cVar);
            this.c = ji0Var5;
            ji0Var5.x0.H = true;
            q9bVar = ji0Var5;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = ii0Var;
        q9bVar.a = ii0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(q9bVar);
        frameLayout.addView(q9bVar.x0, -2, -2);
        frameLayout.addView(radialProgressView, mgf.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, mgf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        n9c.X(textView2, l8c.m5, h8cVar);
        this.b.setDateSelectionListener(new wka(this, (byte) 18));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new Object());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) {
            public final wkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wkb wkbVar = this.b;
                switch (b) {
                    case 0:
                        wkbVar.h(true);
                        return;
                    case 1:
                        wkbVar.c();
                        return;
                    default:
                        wkbVar.c.c(false);
                        return;
                }
            }
        });
        q9bVar.x0.setOnClickListener(new View.OnClickListener(this) {
            public final wkb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wkb wkbVar = this.b;
                switch (b) {
                    case 0:
                        wkbVar.h(true);
                        return;
                    case 1:
                        wkbVar.c();
                        return;
                    default:
                        wkbVar.c.c(false);
                        return;
                }
            }
        });
        this.b.setVisibility(0);
        q9bVar.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, mgf.c(52.0f, -1));
        j.addView(frameLayout, mgf.c(-2.0f, -1));
        j.addView(this.h, mgf.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        ao1 ao1Var = ji0Var.k0;
        obj.b = ao1Var.l;
        obj.a = ao1Var.k;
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
            if (((tn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((tn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((tn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((tn1) this.r.d.d.get(i)).a[binarySearch];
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
                wkb wkbVar = wkb.this;
                ji0 ji0Var3 = wkbVar.b;
                float f6 = ji0Var3.J0;
                ao1 ao1Var2 = ji0Var3.k0;
                float f7 = ao1Var2.l;
                float f8 = ao1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ji0.o1;
                RectF rectF = ji0Var3.L0;
                float f10 = rectF.top;
                float height = rectF.height();
                doc docVar = obj;
                docVar.e = (height * (1.0f - f3)) + f10;
                docVar.d = (ji0Var3.K0 * docVar.c) - f9;
                docVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0 ji0Var4 = wkbVar.c;
                ji0Var4.invalidate();
                ji0Var4.q(docVar);
                ji0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new mg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        un1 un1Var;
        ArrayList arrayList;
        int i;
        ji0 ji0Var = this.b;
        ji0Var.G();
        ji0Var.invalidate();
        ji0 ji0Var2 = this.c;
        ji0Var2.G();
        ji0Var2.invalidate();
        wn1 wn1Var = this.d;
        wn1Var.a();
        wn1Var.invalidate();
        ykb ykbVar = this.r;
        if (ykbVar != null && (un1Var = ykbVar.d) != null && (arrayList = un1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((tn1) this.r.d.d.get(i2)).g >= 0 && l8c.e1(((tn1) this.r.d.d.get(i2)).g)) {
                    i = l8c.v0(null, ((tn1) this.r.d.d.get(i2)).g, false);
                } else {
                    int i3 = (or2.h(l8c.v0(null, l8c.X5, false)) > 0.5d ? 1 : (or2.h(l8c.v0(null, l8c.X5, false)) == 0.5d ? 0 : -1));
                    ykb ykbVar2 = this.r;
                    if (i3 < 0) {
                        i = ((tn1) ykbVar2.d.d.get(i2)).i;
                    } else {
                        i = ((tn1) ykbVar2.d.d.get(i2)).h;
                    }
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ot4 ot4Var = ((vkb) arrayList2.get(i2)).a;
                    ot4Var.getClass();
                    ot4Var.r = l8c.v0(null, l8c.X5, false);
                    ot4Var.w = -1;
                    ot4Var.s = i;
                    ot4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(l8c.v0(null, l8c.b6, false));
        this.f.setTextColor(l8c.v0(null, l8c.m5, false));
    }

    public final void e(ykb ykbVar, boolean z) {
        boolean z2;
        boolean z3;
        if (ykbVar != null) {
            String str = ykbVar.j;
            wn1 wn1Var = this.d;
            wn1Var.setTitle(str);
            if (getContext().getResources().getConfiguration().orientation == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ji0 ji0Var = this.b;
            ji0Var.setLandscape(z2);
            ArrayList arrayList = ji0Var.d;
            ao1 ao1Var = ji0Var.k0;
            ji0 ji0Var2 = this.c;
            ji0Var2.setLandscape(z2);
            this.r = ykbVar;
            boolean z4 = ykbVar.l;
            ArrayList arrayList2 = this.n;
            p89 p89Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (!z4 && !ykbVar.a) {
                textView.setVisibility(8);
                vf6 vf6Var = ji0Var.x0;
                boolean z5 = ykbVar.n;
                vf6Var.a = z5;
                wn1Var.c(!z5);
                if (ykbVar.d == null && ykbVar.f != null) {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setVisibility(0);
                    b(ykbVar);
                    ji0Var.D(null);
                    return;
                }
                if (!z) {
                    radialProgressView.setVisibility(8);
                }
                if (ji0Var.D(ykbVar.d) && ykbVar.h) {
                    ao1Var.k = 0.0f;
                    ao1Var.l = 1.0f;
                    ao1Var.a.A(true, false, false);
                }
                wn1Var.setUseWeekInterval(ykbVar.o);
                ji0Var.x0.setUseWeek(ykbVar.o);
                vf6 vf6Var2 = ji0Var.x0;
                if (this.r.g == null && this.s != 4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                vf6Var2.J = z3;
                ji0Var2.x0.J = false;
                vf6Var2.setEnabled(vf6Var2.J);
                vf6 vf6Var3 = ji0Var2.x0;
                vf6Var3.setEnabled(vf6Var3.J);
                int size = arrayList.size();
                p89Var.removeAllViews();
                arrayList2.clear();
                if (size > 1) {
                    for (int i = 0; i < size; i++) {
                        uh6 uh6Var = (uh6) arrayList.get(i);
                        vkb vkbVar = new vkb(this, i);
                        vkbVar.b = uh6Var;
                        String str2 = uh6Var.a.d;
                        ot4 ot4Var = vkbVar.a;
                        ot4Var.setText(str2);
                        ot4Var.a(uh6Var.n, false);
                        ot4Var.setOnTouchListener(new Object());
                        ot4Var.setOnClickListener(new s69(vkbVar, uh6Var, (byte) 25));
                        ot4Var.setOnLongClickListener(new u0(vkbVar, uh6Var, (byte) 10));
                    }
                }
                long j = this.r.c;
                if (j > 0) {
                    ji0Var.w0 = Arrays.binarySearch(ji0Var.l0.a, j);
                    ji0Var.y0 = true;
                    ji0Var.x0.setVisibility(0);
                    ji0Var.z0 = 1.0f;
                    ji0Var.x((ji0Var.K0 * ao1Var.k) - ji0.o1);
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
                    ofFloat.addUpdateListener(new mia(this, (byte) 22));
                    ofFloat.addListener(new ukb(this, (byte) 2));
                    ofFloat.start();
                    return;
                }
                return;
            }
            radialProgressView.setVisibility(8);
            String str3 = ykbVar.b;
            if (str3 != null) {
                textView.setText(str3);
                if (textView.getVisibility() == 8) {
                    textView.setAlpha(0.0f);
                    textView.animate().alpha(1.0f);
                }
                textView.setVisibility(0);
            }
            p89Var.removeAllViews();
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
        un1 un1Var = this.r.e;
        ji0 ji0Var2 = this.c;
        if (!z || ji0Var2.getVisibility() != 0) {
            ji0Var2.J(un1Var, selectedDate);
        }
        ji0Var2.D(un1Var);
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
                    if (i3 < un1Var.d.size()) {
                        if (((tn1) un1Var.d.get(i3)).c.equals(((tn1) this.r.d.d.get(i)).c)) {
                            boolean z3 = ((vkb) arrayList.get(i)).a.b;
                            ((uh6) arrayList2.get(i3)).n = z3;
                            uh6 uh6Var = (uh6) arrayList2.get(i3);
                            if (z3) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            uh6Var.o = f;
                            ((vkb) arrayList.get(i)).a.c = true;
                            ((vkb) arrayList.get(i)).a.animate().alpha(1.0f).start();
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
                    ((vkb) arrayList.get(i)).a.c = false;
                    ((vkb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((vkb) arrayList.get(i4)).a.c = true;
                    ((vkb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
        wn1 wn1Var = this.d;
        if (!z) {
            ji0Var2.d();
            wn1Var.d(selectedDate, true);
        }
        ji0Var2.setHeader(wn1Var);
        ji0Var.setHeader(null);
        if (z) {
            ji0Var.setVisibility(4);
            ji0Var2.setVisibility(0);
            ji0Var.C0 = (byte) 0;
            ji0Var2.C0 = (byte) 0;
            ji0Var.N = false;
            ji0Var2.N = true;
            wn1Var.d(selectedDate, false);
            return;
        }
        ValueAnimator a = a(selectedDate, true);
        a.addListener(new ukb(this, (byte) 0));
        a.start();
    }

    public final void h(boolean z) {
        un1 un1Var;
        ykb ykbVar = this.r;
        if (ykbVar != null && (un1Var = ykbVar.d) != null && un1Var.a != null) {
            wn1 wn1Var = this.d;
            TextView textView = wn1Var.d;
            ji0 ji0Var = this.b;
            wn1Var.b(ji0Var.getStartDate(), ji0Var.getEndDate());
            TextView textView2 = wn1Var.a;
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
            ji0Var.setHeader(wn1Var);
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
                    vkb vkbVar = (vkb) obj;
                    vkbVar.a.setAlpha(1.0f);
                    vkbVar.a.c = true;
                }
                return;
            }
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new ukb(this, (byte) 1));
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                vkb vkbVar2 = (vkb) obj2;
                vkbVar2.a.animate().alpha(1.0f).start();
                vkbVar2.a.c = true;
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
            tk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(ykb ykbVar) {
    }
}
