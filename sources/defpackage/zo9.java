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
public final class zo9 extends to9 implements rle {
    public final ArrayList H;
    public xo9 I;
    public int J;
    public int K;
    public final hw6 L;
    public final int n;
    public final ule r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final mq9 x;
    public final TextView y;

    public zo9(int i, ule uleVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new hw6(this, (byte) 22);
        this.n = i;
        this.r = uleVar;
        f(nm.M(16.0f), nm.M(4.0f), nm.M(16.0f), nm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, euh.e(-1, -1, 23));
        mq9 mq9Var = new mq9(2131232057, uleVar, context);
        mq9Var.e = (byte) 19;
        mq9Var.updateColors();
        this.x = mq9Var;
        mq9Var.setSelected(true);
        mq9Var.setContentDescription(fj6.M0(2131754479, null));
        mq9Var.setOnClickListener(new View.OnClickListener(this) {
            public final zo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b = r2;
                zo9 zo9Var = this.b;
                switch (b) {
                    case 0:
                        xo9 xo9Var = zo9Var.I;
                        if (xo9Var != null && (nm0Var = zo9Var.a) != null) {
                            fs9 fs9Var = ((xr9) xo9Var).a;
                            fs9Var.t3(false);
                            fs9Var.s3.h0(new cs9(fs9Var, nm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        xo9 xo9Var2 = zo9Var.I;
                        if (xo9Var2 != null && (nm0Var2 = zo9Var.a) != null) {
                            fs9 fs9Var2 = ((xr9) xo9Var2).a;
                            fs9Var2.t3(false);
                            fs9Var2.s3.h0(new cs9(fs9Var2, nm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(mq9Var, euh.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(fj6.M0(2131745540, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(nm.M(7.0f));
        textView.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final zo9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b = r2;
                zo9 zo9Var = this.b;
                switch (b) {
                    case 0:
                        xo9 xo9Var = zo9Var.I;
                        if (xo9Var != null && (nm0Var = zo9Var.a) != null) {
                            fs9 fs9Var = ((xr9) xo9Var).a;
                            fs9Var.t3(false);
                            fs9Var.s3.h0(new cs9(fs9Var, nm0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        xo9 xo9Var2 = zo9Var.I;
                        if (xo9Var2 != null && (nm0Var2 = zo9Var.a) != null) {
                            fs9 fs9Var2 = ((xr9) xo9Var2).a;
                            fs9Var2.t3(false);
                            fs9Var2.s3.h0(new cs9(fs9Var2, nm0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, euh.e(-2, 38, 17));
        int i2 = yle.xi;
        int u0 = yle.u0(i2, uleVar);
        int s = yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.1f, u0));
        ane.X(textView, i2, uleVar);
        textView.setBackground(yle.X(s, yle.q1(0.16f, u0), nm.M(19.0f), nm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232057).mutate();
        ane.x(this, mutate, i2, uleVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(yle.X5));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo9.i():void");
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
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (size2 > 0 && size2 < 8) {
            i3 = nm.M(45.0f);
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
                int max2 = Math.max(0, max - (nm.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    wo9 wo9Var = (wo9) arrayList.get(i10);
                    wo9Var.getClass();
                    int max3 = Math.max(nm.M(34.0f), wo9Var.a.h());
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
                        wo9 wo9Var2 = (wo9) arrayList.get(i20);
                        wo9Var2.getClass();
                        i19 += i21 - Math.max(nm.M(34.0f), wo9Var2.a.e());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            wo9 wo9Var3 = (wo9) arrayList.get(i22);
                            wo9Var3.getClass();
                            iArr[i22] = Math.max(nm.M(34.0f), wo9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            wo9 wo9Var4 = (wo9) arrayList.get(i23);
                            wo9Var4.getClass();
                            int max4 = i25 - Math.max(nm.M(34.0f), wo9Var4.a.e());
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
                    wo9 wo9Var5 = (wo9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    ut9 ut9Var = wo9Var5.a;
                    ut9Var.e = Math.max(nm.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wo9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = ut9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            wo9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((wo9) arrayList.get(0)).a.c();
            M2 = nm.M(8.0f);
        } else {
            M = nm.M(apa.S0 + 18);
            M2 = nm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = yle.xi;
        ule uleVar = this.r;
        int u0 = yle.u0(i, uleVar);
        int i2 = yle.X5;
        int u02 = yle.u0(i2, uleVar);
        if (u0 != this.J || u02 != this.K) {
            this.J = u0;
            this.K = u02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            yle.G1(background, yle.s(u02, yle.q1(0.1f, u0)), false);
            yle.G1(background, yle.q1(0.16f, u0), true);
            textView.invalidate();
            hw6 hw6Var = this.L;
            removeCallbacks(hw6Var);
            postDelayed(hw6Var, 100L);
            try {
                if (getBackground() instanceof nq9) {
                    ((nq9) getBackground()).a(yle.u0(i2, uleVar));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
