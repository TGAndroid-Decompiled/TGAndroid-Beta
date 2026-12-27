package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x7e extends FrameLayout {
    public final ImageView a;
    public final vz0 b;
    public final csd c;
    public final TextView d;
    public final v7e e;
    public final View f;
    public final View h;
    public final a8e n;

    public x7e(a8e a8eVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = a8eVar;
        View view = new View(context);
        this.f = view;
        int i3 = ord.b5;
        krd krdVar = a8eVar.K0;
        String str = a8eVar.s1;
        qsd.h(i3, krdVar, view);
        addView(view, tzg.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231249);
        int i4 = ord.d5;
        krd krdVar2 = a8eVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i4, krdVar2, mode);
        int i5 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i5, a8eVar.K0), 1, -1);
        msd M = qsd.M(i5);
        krd krdVar3 = a8eVar.K0;
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x7e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                x7e x7eVar = this.b;
                switch (b) {
                    case 0:
                        x7eVar.n.dismiss();
                        return;
                    default:
                        v7e v7eVar = x7eVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(x7eVar.getContext(), null);
                        Drawable mutate = x7eVar.getContext().getDrawable(2131232595).mutate();
                        int i6 = ord.A8;
                        a8e a8eVar2 = x7eVar.n;
                        qsd.x(x7eVar, mutate, i6, a8eVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = l9e.S;
                        ArrayList arrayList = new ArrayList(qo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            no6 no6Var = (no6) arrayList.get(i7);
                            if (no6Var == null || (((str2 = no6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(no6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new fc6(qo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            no6 no6Var2 = (no6) arrayList.get(i8);
                            if (!no6Var2.f.equals(a8eVar2.s1) && "remote".equals(no6Var2.d)) {
                                TextUtils.equals(a8eVar2.t1, no6Var2.f);
                                Context context2 = x7eVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, a8eVar2.K0, context2, z2, z);
                                c8Var.setText(a8e.B0(a8e.G0(no6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(a8eVar2.t1, no6Var2.f));
                                c8Var.setOnClickListener(new l75(x7eVar, runnableArr, no6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new gr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        v7eVar.getLocationInWindow(iArr);
                        Point point = an.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = an.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (v7eVar.getMeasuredHeight() + i9) - an.M(8.0f);
                        }
                        o8Var.showAtLocation(a8eVar2.b, 51, iArr[0] - an.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, tzg.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        vz0 vz0Var = new vz0((byte) 8, context, this);
        this.b = vz0Var;
        qsd.X(vz0Var, i4, a8eVar.K0);
        vz0Var.setTextSize(1, 20.0f);
        vz0Var.setTypeface(an.o());
        vz0Var.setText(qo6.M0(2131753720, null));
        vz0Var.setPivotX(0.0f);
        vz0Var.setPivotY(0.0f);
        addView(vz0Var, tzg.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        csd csdVar = new csd((byte) 21, context, this);
        this.c = csdVar;
        if (qo6.a0) {
            csdVar.setGravity(5);
        }
        csdVar.setPivotX(0.0f);
        csdVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            qsd.X(textView, ord.yj, a8eVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(a8e.B0(a8e.G0(str, null, null)));
            textView.setPadding(0, an.M(2.0f), 0, an.M(2.0f));
        }
        ImageView l = kl4.l(context, 2131232713);
        int i6 = ord.yj;
        qsd.s(l, i6, a8eVar.K0, mode);
        if (qo6.a0) {
            l.setScaleX(-1.0f);
        }
        v7e v7eVar = new v7e(this, context);
        this.e = v7eVar;
        if (qo6.a0) {
            v7eVar.setGravity(5);
        }
        v7eVar.b(0.25f, 350L, d93.h);
        qsd.U(v7eVar, i6, a8eVar.K0);
        v7eVar.setTextSize(an.M(14.0f));
        v7eVar.setText(a8e.B0(a8e.G0(a8eVar.t1, null, null)));
        v7eVar.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        v7eVar.setOnClickListener(new View.OnClickListener(this) {
            public final x7e b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                x7e x7eVar = this.b;
                switch (b) {
                    case 0:
                        x7eVar.n.dismiss();
                        return;
                    default:
                        v7e v7eVar2 = x7eVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(x7eVar.getContext(), null);
                        Drawable mutate = x7eVar.getContext().getDrawable(2131232595).mutate();
                        int i62 = ord.A8;
                        a8e a8eVar2 = x7eVar.n;
                        qsd.x(x7eVar, mutate, i62, a8eVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = l9e.S;
                        ArrayList arrayList = new ArrayList(qo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            no6 no6Var = (no6) arrayList.get(i7);
                            if (no6Var == null || (((str2 = no6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(no6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new fc6(qo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            no6 no6Var2 = (no6) arrayList.get(i8);
                            if (!no6Var2.f.equals(a8eVar2.s1) && "remote".equals(no6Var2.d)) {
                                TextUtils.equals(a8eVar2.t1, no6Var2.f);
                                Context context2 = x7eVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, a8eVar2.K0, context2, z2, z);
                                c8Var.setText(a8e.B0(a8e.G0(no6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(a8eVar2.t1, no6Var2.f));
                                c8Var.setOnClickListener(new l75(x7eVar, runnableArr, no6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new gr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        v7eVar2.getLocationInWindow(iArr);
                        Point point = an.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = an.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (v7eVar2.getMeasuredHeight() + i9) - an.M(8.0f);
                        }
                        o8Var.showAtLocation(a8eVar2.b, 51, iArr[0] - an.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = qo6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            csdVar.addView(v7eVar, tzg.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                csdVar.addView(l, tzg.t(-2, -2, 16, 0, 1, 0, 0));
                csdVar.addView(this.d, tzg.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                csdVar.addView(textView2, tzg.t(-2, -2, 16, 0, 0, 4, 0));
                csdVar.addView(l, tzg.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            csdVar.addView(v7eVar, tzg.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(csdVar, tzg.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        qsd.h(ord.P5, a8eVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, tzg.d(-1, an.i1() / an.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = x0h.a((f - an.m) / an.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = d93.g.getInterpolation(a);
        float V1 = an.V1(0.85f, 1.0f, interpolation);
        vz0 vz0Var = this.b;
        vz0Var.setScaleX(V1);
        vz0Var.setScaleY(an.V1(0.85f, 1.0f, interpolation));
        vz0Var.setTranslationY(an.V1(an.O(-12.0f), 0.0f, interpolation));
        boolean z = qo6.a0;
        csd csdVar = this.c;
        if (!z) {
            vz0Var.setTranslationX(an.V1(an.O(50.0f), 0.0f, interpolation));
            csdVar.setTranslationX(an.V1(an.O(50.0f), 0.0f, interpolation));
        }
        csdVar.setTranslationY(an.V1(an.O(-22.0f), 0.0f, interpolation));
        float V12 = an.V1(0.0f, an.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = an.V1(0.0f, an.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
