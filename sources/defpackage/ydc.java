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
public final class ydc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final uyb c;
    public final TextView d;
    public final wdc e;
    public final View f;
    public final View h;
    public final bec n;

    public ydc(bec becVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = becVar;
        View view = new View(context);
        this.f = view;
        int i3 = gyb.b5;
        cyb cybVar = becVar.H0;
        String str = becVar.p1;
        izb.h(i3, cybVar, view);
        addView(view, l3f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = gyb.d5;
        cyb cybVar2 = becVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i4, cybVar2, mode);
        int i5 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i5, becVar.H0), 1, -1);
        ezb M = izb.M(i5);
        cyb cybVar3 = becVar.H0;
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ydc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ydc ydcVar = this.b;
                switch (b) {
                    case 0:
                        ydcVar.n.dismiss();
                        return;
                    default:
                        wdc wdcVar = ydcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ydcVar.getContext(), null);
                        Drawable mutate = ydcVar.getContext().getDrawable(2131232590).mutate();
                        int i6 = gyb.A8;
                        bec becVar2 = ydcVar.n;
                        izb.x(ydcVar, mutate, i6, becVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = lfc.O;
                        ArrayList arrayList = new ArrayList(ki6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            hi6 hi6Var = (hi6) arrayList.get(i7);
                            if (hi6Var == null || (((str2 = hi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hi6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new a66(ki6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i8);
                            if (!hi6Var2.f.equals(becVar2.p1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(becVar2.q1, hi6Var2.f);
                                Context context2 = ydcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, becVar2.H0, context2, z2, z);
                                c8Var.setText(bec.A0(bec.F0(hi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(becVar2.q1, hi6Var2.f));
                                c8Var.setOnClickListener(new wx4(ydcVar, runnableArr, hi6Var2, (byte) 25));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        wdcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (wdcVar.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(becVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, l3f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        izb.X(ny0Var, i4, becVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(ki6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, l3f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        uyb uybVar = new uyb((byte) 20, context, this);
        this.c = uybVar;
        if (ki6.a0) {
            uybVar.setGravity(5);
        }
        uybVar.setPivotX(0.0f);
        uybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            izb.X(textView, gyb.yj, becVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(bec.A0(bec.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = jo4.k(context, 2131232708);
        int i6 = gyb.yj;
        izb.s(k, i6, becVar.H0, mode);
        if (ki6.a0) {
            k.setScaleX(-1.0f);
        }
        wdc wdcVar = new wdc(this, context);
        this.e = wdcVar;
        if (ki6.a0) {
            wdcVar.setGravity(5);
        }
        wdcVar.b(0.25f, 350L, f73.h);
        izb.U(wdcVar, i6, becVar.H0);
        wdcVar.setTextSize(bm.M(14.0f));
        wdcVar.setText(bec.A0(bec.F0(becVar.q1, null, null, false)));
        wdcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        wdcVar.setOnClickListener(new View.OnClickListener(this) {
            public final ydc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ydc ydcVar = this.b;
                switch (b) {
                    case 0:
                        ydcVar.n.dismiss();
                        return;
                    default:
                        wdc wdcVar2 = ydcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ydcVar.getContext(), null);
                        Drawable mutate = ydcVar.getContext().getDrawable(2131232590).mutate();
                        int i62 = gyb.A8;
                        bec becVar2 = ydcVar.n;
                        izb.x(ydcVar, mutate, i62, becVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = lfc.O;
                        ArrayList arrayList = new ArrayList(ki6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            hi6 hi6Var = (hi6) arrayList.get(i7);
                            if (hi6Var == null || (((str2 = hi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(hi6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new a66(ki6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            hi6 hi6Var2 = (hi6) arrayList.get(i8);
                            if (!hi6Var2.f.equals(becVar2.p1) && "remote".equals(hi6Var2.d)) {
                                TextUtils.equals(becVar2.q1, hi6Var2.f);
                                Context context2 = ydcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, becVar2.H0, context2, z2, z);
                                c8Var.setText(bec.A0(bec.F0(hi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(becVar2.q1, hi6Var2.f));
                                c8Var.setOnClickListener(new wx4(ydcVar, runnableArr, hi6Var2, (byte) 25));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        wdcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (wdcVar2.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(becVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = ki6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            uybVar.addView(wdcVar, l3f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                uybVar.addView(k, l3f.t(-2, -2, 16, 0, 1, 0, 0));
                uybVar.addView(this.d, l3f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                uybVar.addView(textView2, l3f.t(-2, -2, 16, 0, 0, 4, 0));
                uybVar.addView(k, l3f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            uybVar.addView(wdcVar, l3f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(uybVar, l3f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        izb.h(gyb.P5, becVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, l3f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = q4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = ki6.a0;
        uyb uybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            uybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        uybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
        float U12 = bm.U1(0.0f, bm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = bm.U1(0.0f, bm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
