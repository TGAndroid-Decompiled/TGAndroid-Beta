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
public final class yp9 extends sp9 implements h0c {
    public final ArrayList E;
    public wp9 F;
    public int G;
    public int H;
    public final ke7 I;
    public final int n;
    public final k0c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final or9 x;
    public final TextView y;

    public yp9(int i, k0c k0cVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new ke7(this, (byte) 18);
        this.n = i;
        this.r = k0cVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, o6f.e(-1, -1, 23));
        or9 or9Var = new or9(2131232056, k0cVar, context);
        or9Var.e = (byte) 19;
        or9Var.updateColors();
        this.x = or9Var;
        or9Var.setSelected(true);
        or9Var.setContentDescription(wi6.M0(2131754479, null));
        or9Var.setOnClickListener(new View.OnClickListener(this) {
            public final yp9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b = r2;
                yp9 yp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9 wp9Var = yp9Var.F;
                        if (wp9Var != null && (vl0Var = yp9Var.a) != null) {
                            ht9 ht9Var = ((zs9) wp9Var).a;
                            ht9Var.s3(false);
                            ht9Var.p3.d0(new et9(ht9Var, vl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        wp9 wp9Var2 = yp9Var.F;
                        if (wp9Var2 != null && (vl0Var2 = yp9Var.a) != null) {
                            ht9 ht9Var2 = ((zs9) wp9Var2).a;
                            ht9Var2.s3(false);
                            ht9Var2.p3.d0(new et9(ht9Var2, vl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(or9Var, o6f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(wi6.M0(2131745601, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yp9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b = r2;
                yp9 yp9Var = this.b;
                switch (b) {
                    case 0:
                        wp9 wp9Var = yp9Var.F;
                        if (wp9Var != null && (vl0Var = yp9Var.a) != null) {
                            ht9 ht9Var = ((zs9) wp9Var).a;
                            ht9Var.s3(false);
                            ht9Var.p3.d0(new et9(ht9Var, vl0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        wp9 wp9Var2 = yp9Var.F;
                        if (wp9Var2 != null && (vl0Var2 = yp9Var.a) != null) {
                            ht9 ht9Var2 = ((zs9) wp9Var2).a;
                            ht9Var2.s3(false);
                            ht9Var2.p3.d0(new et9(ht9Var2, vl0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, o6f.e(-2, 38, 17));
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, k0cVar);
        int s = p0c.s(p0c.u0(p0c.X5, k0cVar), p0c.p1(0.1f, u0));
        r1c.X(textView, i2, k0cVar);
        textView.setBackground(p0c.X(s, p0c.p1(0.16f, u0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232056).mutate();
        r1c.x(this, mutate, i2, k0cVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp9.i():void");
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
            i3 = bm.M(45.0f);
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
                int max2 = Math.max(0, max - (bm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    vp9 vp9Var = (vp9) arrayList.get(i10);
                    vp9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), vp9Var.a.h());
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
                        vp9 vp9Var2 = (vp9) arrayList.get(i20);
                        vp9Var2.getClass();
                        i19 += i21 - Math.max(bm.M(34.0f), vp9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            vp9 vp9Var3 = (vp9) arrayList.get(i22);
                            vp9Var3.getClass();
                            iArr[i22] = Math.max(bm.M(34.0f), vp9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            vp9 vp9Var4 = (vp9) arrayList.get(i23);
                            vp9Var4.getClass();
                            int max4 = i25 - Math.max(bm.M(34.0f), vp9Var4.a.e());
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
                    vp9 vp9Var5 = (vp9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    xu9 xu9Var = vp9Var5.a;
                    xu9Var.e = Math.max(bm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) vp9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = xu9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            vp9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((vp9) arrayList.get(0)).a.c();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(hqa.T0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = p0c.xi;
        k0c k0cVar = this.r;
        int u0 = p0c.u0(i, k0cVar);
        int i2 = p0c.X5;
        int u02 = p0c.u0(i2, k0cVar);
        if (u0 != this.G || u02 != this.H) {
            this.G = u0;
            this.H = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            p0c.F1(background, p0c.s(u02, p0c.p1(0.1f, u0)), false);
            p0c.F1(background, p0c.p1(0.16f, u0), true);
            textView.invalidate();
            ke7 ke7Var = this.I;
            removeCallbacks(ke7Var);
            postDelayed(ke7Var, 100L);
            try {
                if (getBackground() instanceof pr9) {
                    ((pr9) getBackground()).a(p0c.u0(i2, k0cVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
