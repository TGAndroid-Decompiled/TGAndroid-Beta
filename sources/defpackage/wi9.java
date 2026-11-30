package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class wi9 extends qi9 implements qrb {
    public final ArrayList E;
    public ui9 F;
    public int G;
    public int H;
    public final wk7 I;
    public final int n;
    public final trb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final jk9 x;
    public final TextView y;

    public wi9(int i, trb trbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new wk7(this, (byte) 17);
        this.n = i;
        this.r = trbVar;
        f(hl.M(16.0f), hl.M(4.0f), hl.M(16.0f), hl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, rwe.e(-1, -1, 23));
        jk9 jk9Var = new jk9(2131232050, trbVar, context);
        jk9Var.e = (byte) 19;
        jk9Var.updateColors();
        this.x = jk9Var;
        jk9Var.setSelected(true);
        jk9Var.setContentDescription(xd6.M0(2131754479, null));
        jk9Var.setOnClickListener(new View.OnClickListener(this) {
            public final wi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b = r2;
                wi9 wi9Var = this.b;
                switch (b) {
                    case 0:
                        ui9 ui9Var = wi9Var.F;
                        if (ui9Var != null && (mk0Var = wi9Var.a) != null) {
                            em9 em9Var = ((wl9) ui9Var).a;
                            em9Var.n3(false);
                            em9Var.p3.P(new bm9(em9Var, mk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        ui9 ui9Var2 = wi9Var.F;
                        if (ui9Var2 != null && (mk0Var2 = wi9Var.a) != null) {
                            em9 em9Var2 = ((wl9) ui9Var2).a;
                            em9Var2.n3(false);
                            em9Var2.p3.P(new bm9(em9Var2, mk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(jk9Var, rwe.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(xd6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(hl.M(7.0f));
        textView.setPadding(hl.M(15.0f), 0, hl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final wi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b = r2;
                wi9 wi9Var = this.b;
                switch (b) {
                    case 0:
                        ui9 ui9Var = wi9Var.F;
                        if (ui9Var != null && (mk0Var = wi9Var.a) != null) {
                            em9 em9Var = ((wl9) ui9Var).a;
                            em9Var.n3(false);
                            em9Var.p3.P(new bm9(em9Var, mk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        ui9 ui9Var2 = wi9Var.F;
                        if (ui9Var2 != null && (mk0Var2 = wi9Var.a) != null) {
                            em9 em9Var2 = ((wl9) ui9Var2).a;
                            em9Var2.n3(false);
                            em9Var2.p3.P(new bm9(em9Var2, mk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, rwe.e(-2, 38, 17));
        int i2 = xrb.Fi;
        int v0 = xrb.v0(i2, trbVar);
        int v = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.1f, v0));
        vsb.X(textView, i2, trbVar);
        textView.setBackground(xrb.Z(v, xrb.p1(0.16f, v0), hl.M(19.0f), hl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        vsb.x(this, mutate, i2, trbVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean g(View view, float f, float f2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        if (f >= i && f <= view.getWidth() + i) {
            int i2 = iArr[1];
            if (f2 >= i2 && f2 <= view.getHeight() + i2) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi9.i():void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        int M2;
        int i4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        if (size2 > 0 && size2 < 8) {
            i3 = hl.M(45.0f);
        } else {
            i3 = 0;
        }
        HorizontalScrollView horizontalScrollView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) horizontalScrollView.getLayoutParams();
        if (layoutParams.rightMargin != i3) {
            layoutParams.rightMargin = i3;
            horizontalScrollView.setLayoutParams(layoutParams);
        }
        if (size2 > 0) {
            int max = Math.max(0, ((size - getPaddingLeft()) - getPaddingRight()) - i3);
            int size3 = arrayList.size();
            if (size3 != 0) {
                int i8 = size3 - 1;
                int max2 = Math.max(0, max - (hl.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    ti9 ti9Var = (ti9) arrayList.get(i10);
                    ti9Var.getClass();
                    int max3 = Math.max(hl.M(34.0f), ti9Var.a.h());
                    iArr[i10] = max3;
                    i9 += max3;
                }
                if (i9 <= max2) {
                    boolean[] zArr = new boolean[size3];
                    int i11 = size3;
                    boolean z = true;
                    while (z && i11 > 0) {
                        int i12 = max2 / i11;
                        int i13 = i11;
                        boolean z2 = false;
                        for (int i14 = 0; i14 < size3; i14++) {
                            if (!zArr[i14] && (i7 = iArr[i14]) > i12) {
                                zArr[i14] = true;
                                max2 -= i7;
                                i13--;
                                z2 = true;
                            }
                        }
                        z = z2;
                        i11 = i13;
                    }
                    if (i11 > 0) {
                        int i15 = max2 / i11;
                        int i16 = max2 - (i11 * i15);
                        for (int i17 = 0; i17 < size3; i17++) {
                            if (!zArr[i17]) {
                                int i18 = i16 - 1;
                                if (i16 > 0) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                iArr[i17] = i6 + i15;
                                i16 = i18;
                            }
                        }
                    }
                } else {
                    int i19 = 0;
                    for (int i20 = 0; i20 < size3; i20++) {
                        int i21 = iArr[i20];
                        ti9 ti9Var2 = (ti9) arrayList.get(i20);
                        ti9Var2.getClass();
                        i19 += i21 - Math.max(hl.M(34.0f), ti9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            ti9 ti9Var3 = (ti9) arrayList.get(i22);
                            ti9Var3.getClass();
                            iArr[i22] = Math.max(hl.M(34.0f), ti9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            ti9 ti9Var4 = (ti9) arrayList.get(i23);
                            ti9Var4.getClass();
                            int max4 = i25 - Math.max(hl.M(34.0f), ti9Var4.a.e());
                            if (i23 == i8) {
                                i5 = min - i24;
                                i4 = min;
                            } else {
                                i4 = min;
                                i5 = (int) ((min * max4) / i19);
                            }
                            int min2 = Math.min(i5, max4);
                            iArr[i23] = iArr[i23] - min2;
                            i24 += min2;
                            i23++;
                            min = i4;
                        }
                    }
                }
                for (int i26 = 0; i26 < size3; i26++) {
                    ti9 ti9Var5 = (ti9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    tn9 tn9Var = ti9Var5.a;
                    tn9Var.e = Math.max(hl.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ti9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = tn9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            ti9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((ti9) arrayList.get(0)).a.c();
            M2 = hl.M(8.0f);
        } else {
            M = hl.M(qia.S0 + 18);
            M2 = hl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.r;
        int v0 = xrb.v0(i, trbVar);
        int i2 = xrb.d6;
        int v02 = xrb.v0(i2, trbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            xrb.F1(background, xrb.v(v02, xrb.p1(0.1f, v0)), false);
            xrb.F1(background, xrb.p1(0.16f, v0), true);
            textView.invalidate();
            wk7 wk7Var = this.I;
            removeCallbacks(wk7Var);
            postDelayed(wk7Var, 100L);
            try {
                if (getBackground() instanceof kk9) {
                    ((kk9) getBackground()).a(xrb.v0(i2, trbVar));
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
