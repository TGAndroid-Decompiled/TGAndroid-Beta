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
public final class wdc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final syb c;
    public final TextView d;
    public final udc e;
    public final View f;
    public final View h;
    public final zdc n;

    public wdc(zdc zdcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = zdcVar;
        View view = new View(context);
        this.f = view;
        int i3 = eyb.b5;
        ayb aybVar = zdcVar.H0;
        String str = zdcVar.p1;
        gzb.h(i3, aybVar, view);
        addView(view, j3f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = eyb.d5;
        ayb aybVar2 = zdcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView, i4, aybVar2, mode);
        int i5 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i5, zdcVar.H0), 1, -1);
        czb M = gzb.M(i5);
        ayb aybVar3 = zdcVar.H0;
        imageView.setBackground(c0);
        gzb.j(imageView, c0, null, M, aybVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final wdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                wdc wdcVar = this.b;
                switch (b) {
                    case 0:
                        wdcVar.n.dismiss();
                        return;
                    default:
                        udc udcVar = wdcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wdcVar.getContext(), null);
                        Drawable mutate = wdcVar.getContext().getDrawable(2131232590).mutate();
                        int i6 = eyb.A8;
                        zdc zdcVar2 = wdcVar.n;
                        gzb.x(wdcVar, mutate, i6, zdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = jfc.O;
                        ArrayList arrayList = new ArrayList(ii6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            fi6 fi6Var = (fi6) arrayList.get(i7);
                            if (fi6Var == null || (((str2 = fi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(fi6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new y56(ii6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            fi6 fi6Var2 = (fi6) arrayList.get(i8);
                            if (!fi6Var2.f.equals(zdcVar2.p1) && "remote".equals(fi6Var2.d)) {
                                TextUtils.equals(zdcVar2.q1, fi6Var2.f);
                                Context context2 = wdcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, zdcVar2.H0, context2, z2, z);
                                c8Var.setText(zdc.A0(zdc.F0(fi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(zdcVar2.q1, fi6Var2.f));
                                c8Var.setOnClickListener(new ux4(wdcVar, runnableArr, fi6Var2, (byte) 25));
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
                        udcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (udcVar.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(zdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, j3f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        gzb.X(ny0Var, i4, zdcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(ii6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, j3f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        syb sybVar = new syb((byte) 20, context, this);
        this.c = sybVar;
        if (ii6.a0) {
            sybVar.setGravity(5);
        }
        sybVar.setPivotX(0.0f);
        sybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            gzb.X(textView, eyb.yj, zdcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(zdc.A0(zdc.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = jo4.k(context, 2131232708);
        int i6 = eyb.yj;
        gzb.s(k, i6, zdcVar.H0, mode);
        if (ii6.a0) {
            k.setScaleX(-1.0f);
        }
        udc udcVar = new udc(this, context);
        this.e = udcVar;
        if (ii6.a0) {
            udcVar.setGravity(5);
        }
        udcVar.b(0.25f, 350L, f73.h);
        gzb.U(udcVar, i6, zdcVar.H0);
        udcVar.setTextSize(bm.M(14.0f));
        udcVar.setText(zdc.A0(zdc.F0(zdcVar.q1, null, null, false)));
        udcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        udcVar.setOnClickListener(new View.OnClickListener(this) {
            public final wdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                wdc wdcVar = this.b;
                switch (b) {
                    case 0:
                        wdcVar.n.dismiss();
                        return;
                    default:
                        udc udcVar2 = wdcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wdcVar.getContext(), null);
                        Drawable mutate = wdcVar.getContext().getDrawable(2131232590).mutate();
                        int i62 = eyb.A8;
                        zdc zdcVar2 = wdcVar.n;
                        gzb.x(wdcVar, mutate, i62, zdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = jfc.O;
                        ArrayList arrayList = new ArrayList(ii6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            fi6 fi6Var = (fi6) arrayList.get(i7);
                            if (fi6Var == null || (((str2 = fi6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(fi6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new y56(ii6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            fi6 fi6Var2 = (fi6) arrayList.get(i8);
                            if (!fi6Var2.f.equals(zdcVar2.p1) && "remote".equals(fi6Var2.d)) {
                                TextUtils.equals(zdcVar2.q1, fi6Var2.f);
                                Context context2 = wdcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, zdcVar2.H0, context2, z2, z);
                                c8Var.setText(zdc.A0(zdc.F0(fi6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(zdcVar2.q1, fi6Var2.f));
                                c8Var.setOnClickListener(new ux4(wdcVar, runnableArr, fi6Var2, (byte) 25));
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
                        udcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (udcVar2.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(zdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = ii6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            sybVar.addView(udcVar, j3f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                sybVar.addView(k, j3f.t(-2, -2, 16, 0, 1, 0, 0));
                sybVar.addView(this.d, j3f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                sybVar.addView(textView2, j3f.t(-2, -2, 16, 0, 0, 4, 0));
                sybVar.addView(k, j3f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            sybVar.addView(udcVar, j3f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(sybVar, j3f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        gzb.h(eyb.P5, zdcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, j3f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = o4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = ii6.a0;
        syb sybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            sybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        sybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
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
