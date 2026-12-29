package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class xc extends LinearLayout {
    public final wc a;
    public final ch9 b;
    public final vc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final vo h;
    public final sc n;
    public int r;
    public ad s;
    public final bd w;

    public xc(bd bdVar, Context context) {
        super(context);
        int i;
        int i2;
        boolean o;
        int i3;
        int i4;
        int i5;
        this.w = bdVar;
        this.r = -1;
        setOrientation(1);
        int i6 = yle.y8;
        ule uleVar = bdVar.d;
        int u0 = yle.u0(i6, uleVar);
        int q1 = yle.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView l = sh4.l(context, 2131232769);
        l.setScaleType(ImageView.ScaleType.CENTER);
        l.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        frameLayout.addView(l, euh.d(24, 24.0f, i | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        wc wcVar = new wc(context, (byte) 0);
        this.a = wcVar;
        wcVar.setTextSize(1, 16.0f);
        wcVar.setTextColor(u0);
        wcVar.setHintTextColor(q1);
        wcVar.setCursorColor(yle.u0(yle.xi, uleVar));
        wcVar.setCursorSize(nm.M(18.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setSingleLine();
        wcVar.setInputType(524289);
        wcVar.setImeOptions(268435459);
        wcVar.setHint(fj6.M0(2131754272, null));
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        wcVar.setGravity(i2 | 16);
        wcVar.setOnEditorActionListener(new s6(this, (byte) 1));
        wcVar.addTextChangedListener(new u(this, (byte) 3));
        frameLayout.addView(wcVar, euh.d(-1, -1.0f, 119, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, euh.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(yle.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, nm.M(0.5f))));
        ch9 ch9Var = new ch9(context, uleVar);
        this.b = ch9Var;
        ch9Var.setLayoutManager(new xb6());
        vc vcVar = new vc(bdVar, (byte) 0);
        this.c = vcVar;
        ch9Var.setAdapter(vcVar);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setOverScrollMode(2);
        ch9Var.setItemAnimator(null);
        ch9Var.setClipToPadding(false);
        ch9Var.setPadding(0, nm.M(2.0f), 0, nm.M(2.0f));
        ch9Var.setSelectorDrawableColor(yle.q1(0.06f, u0));
        ch9Var.setOnItemClickListener(new t(this, (byte) 3));
        ch9Var.l(new x(this, (byte) 2));
        addView(ch9Var, euh.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        if (o) {
            i3 = 1023410176;
        } else {
            i3 = 251658240;
        }
        view2.setBackgroundColor(i3);
        addView(view2, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(fj6.M0(2131754280, null));
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout2.addView(textView, euh.e(-2, -2, i4 | 16));
        vo voVar = new vo(context, false, true, true);
        this.h = voVar;
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(u0);
        if (fj6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        voVar.setGravity(i5);
        voVar.b(0.6f, 240L, i63.h);
        frameLayout2.addView(voVar, euh.e(120, 20, (fj6.a0 ? 3 : 5) | 16));
        linearLayout.addView(frameLayout2, euh.o(-1, 20));
        sc scVar = new sc(context, uleVar);
        this.n = scVar;
        scVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(scVar, euh.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, euh.o(-1, 84));
    }

    public final void a() {
        xb6 xb6Var;
        bd bdVar = this.w;
        if (!bdVar.N && !bdVar.M && (xb6Var = (xb6) this.b.getLayoutManager()) != null && xb6Var.M0() >= this.c.b() - 4) {
            bdVar.o(false);
        }
    }

    public final void b(int i, boolean z) {
        boolean z2;
        String M0;
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        boolean z3 = false;
        if (i > i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r = i;
        String str = nc.i[i];
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1289163222:
                if (str.equals("expert")) {
                    c = 0;
                    break;
                }
                break;
            case 3135580:
                if (str.equals("fast")) {
                    c = 1;
                    break;
                }
                break;
            case 111384492:
                if (str.equals("ultra")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                M0 = fj6.M0(2131754279, null);
                break;
            case 1:
                M0 = fj6.M0(2131754278, null);
                break;
            case 2:
                M0 = fj6.M0(2131754275, null);
                break;
            default:
                M0 = fj6.M0(2131754277, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z3 = true;
        }
        this.h.c(M0, z3, !z2);
    }

    public final void c() {
        boolean z;
        bd bdVar = this.w;
        ArrayList arrayList = bdVar.T;
        ArrayList arrayList2 = bdVar.V;
        arrayList2.clear();
        if (TextUtils.isEmpty(bdVar.K) && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList2.add(new yc(3, null, fj6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r7d r7dVar = (r7d) obj;
                r7d e = bd.e(r7dVar.id, bdVar.Q);
                if (e != null) {
                    r7dVar = e;
                }
                arrayList2.add(new yc(0, r7dVar, null));
            }
            arrayList2.add(new yc(3, null, fj6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = bdVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            r7d r7dVar2 = (r7d) obj2;
            if (!z || bd.e(r7dVar2.id, arrayList) == null) {
                arrayList2.add(new yc(0, r7dVar2, null));
                i2++;
            }
        }
        if (!bdVar.N && bdVar.M) {
            if (i2 == 0 && !z) {
                arrayList2.add(new yc(2, null, null));
            }
        } else {
            arrayList2.add(new yc(1, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        int i;
        float f;
        bd bdVar = this.w;
        y7d y7dVar = bdVar.y.d;
        boolean z2 = false;
        if (y7dVar != null && y7dVar.effort_supported) {
            i = 0;
        } else {
            i = 8;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = bdVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (TextUtils.equals(nc.i[i2], b)) {
                    break;
                }
                i2++;
            } else {
                i2 = 1;
                break;
            }
        }
        b(i2, z);
        sc scVar = this.n;
        if (!scVar.H && !scVar.I) {
            ValueAnimator valueAnimator = scVar.s;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                float f2 = i2;
                if (Math.abs(scVar.e - f2) >= 0.001f) {
                    if (z) {
                        scVar.a(i2);
                        return;
                    }
                    scVar.e = f2;
                    if (f2 > scVar.b - 1.5f) {
                        z2 = true;
                    }
                    scVar.r = z2;
                    if (z2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    scVar.n = f;
                    scVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        float f;
        float f2;
        int M;
        float f3 = 48.0f;
        int max = Math.max(1, nm.M(0.5f)) + nm.M(48.0f);
        bd bdVar = this.w;
        y7d y7dVar = bdVar.y.d;
        if (y7dVar != null && y7dVar.effort_supported) {
            max += nm.M(96.0f);
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            size = Integer.MAX_VALUE;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        int M2 = nm.M(4.0f);
        ArrayList arrayList = bdVar.V;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                yc ycVar = (yc) obj;
                r7d r7dVar = ycVar.b;
                if (r7dVar != null) {
                    int size3 = View.MeasureSpec.getSize(i);
                    ad adVar = this.s;
                    if (adVar == null) {
                        f2 = f3;
                        adVar = new ad(bdVar, getContext());
                        this.s = adVar;
                    } else {
                        f2 = f3;
                    }
                    String str = bdVar.P;
                    if (str == null) {
                        y7d y7dVar2 = bdVar.y.d;
                        if (y7dVar2 != null) {
                            str = y7dVar2.model;
                        } else {
                            str = null;
                        }
                    }
                    f = 55.0f;
                    adVar.a(r7dVar, TextUtils.equals(r7dVar.id, str));
                    this.s.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), 0);
                    M = this.s.getMeasuredHeight();
                } else {
                    f2 = f3;
                    f = 55.0f;
                    byte b = ycVar.a;
                    if (b != 2) {
                        if (b != 3) {
                            M = nm.M(55.0f);
                        } else {
                            M = nm.M(26.0f);
                        }
                    } else {
                        M = nm.M(f2);
                    }
                }
                M2 += M;
                if (M2 > nm.M(305.0f)) {
                    break;
                }
                f3 = f2;
            } else {
                f = 55.0f;
                break;
            }
        }
        if (!bdVar.M || bdVar.N) {
            M2 = nm.M(305.0f);
        }
        int max2 = Math.max(nm.M(f), Math.min(Math.min(M2, nm.M(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, 1073741824));
    }
}
