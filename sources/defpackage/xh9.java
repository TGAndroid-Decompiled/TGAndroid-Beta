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
public final class xh9 extends rh9 implements tqb {
    public final ArrayList E;
    public vh9 F;
    public int G;
    public int H;
    public final pk7 I;
    public final int n;
    public final wqb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final mj9 x;
    public final TextView y;

    public xh9(int i, wqb wqbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new pk7(this, (byte) 17);
        this.n = i;
        this.r = wqbVar;
        f(hm.L(16.0f), hm.L(4.0f), hm.L(16.0f), hm.L(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, dve.e(-1, -1, 23));
        mj9 mj9Var = new mj9(2131232048, wqbVar, context);
        mj9Var.e = (byte) 19;
        mj9Var.updateColors();
        this.x = mj9Var;
        mj9Var.setSelected(true);
        mj9Var.setContentDescription(nd6.M0(2131754479, null));
        mj9Var.setOnClickListener(new View.OnClickListener(this) {
            public final xh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ml0 ml0Var;
                ml0 ml0Var2;
                byte b = r2;
                xh9 xh9Var = this.b;
                switch (b) {
                    case 0:
                        vh9 vh9Var = xh9Var.F;
                        if (vh9Var != null && (ml0Var = xh9Var.a) != null) {
                            hl9 hl9Var = ((zk9) vh9Var).a;
                            hl9Var.m3(false);
                            hl9Var.p3.R(new el9(hl9Var, ml0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        vh9 vh9Var2 = xh9Var.F;
                        if (vh9Var2 != null && (ml0Var2 = xh9Var.a) != null) {
                            hl9 hl9Var2 = ((zk9) vh9Var2).a;
                            hl9Var2.m3(false);
                            hl9Var2.p3.R(new el9(hl9Var2, ml0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(mj9Var, dve.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(nd6.M0(2131745707, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(hm.L(7.0f));
        textView.setPadding(hm.L(15.0f), 0, hm.L(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final xh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ml0 ml0Var;
                ml0 ml0Var2;
                byte b = r2;
                xh9 xh9Var = this.b;
                switch (b) {
                    case 0:
                        vh9 vh9Var = xh9Var.F;
                        if (vh9Var != null && (ml0Var = xh9Var.a) != null) {
                            hl9 hl9Var = ((zk9) vh9Var).a;
                            hl9Var.m3(false);
                            hl9Var.p3.R(new el9(hl9Var, ml0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        vh9 vh9Var2 = xh9Var.F;
                        if (vh9Var2 != null && (ml0Var2 = xh9Var.a) != null) {
                            hl9 hl9Var2 = ((zk9) vh9Var2).a;
                            hl9Var2.m3(false);
                            hl9Var2.p3.R(new el9(hl9Var2, ml0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, dve.e(-2, 38, 17));
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, wqbVar);
        int v = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.1f, v0));
        asb.X(textView, i2, wqbVar);
        textView.setBackground(brb.Z(v, brb.p1(0.16f, v0), hm.L(19.0f), hm.L(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232048).mutate();
        asb.x(this, mutate, i2, wqbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh9.i():void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int L;
        int L2;
        int i4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        if (size2 > 0 && size2 < 8) {
            i3 = hm.L(45.0f);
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
                int max2 = Math.max(0, max - (hm.L(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    uh9 uh9Var = (uh9) arrayList.get(i10);
                    uh9Var.getClass();
                    int max3 = Math.max(hm.L(34.0f), uh9Var.a.i());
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
                        uh9 uh9Var2 = (uh9) arrayList.get(i20);
                        uh9Var2.getClass();
                        i19 += i21 - Math.max(hm.L(34.0f), uh9Var2.a.f());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            uh9 uh9Var3 = (uh9) arrayList.get(i22);
                            uh9Var3.getClass();
                            iArr[i22] = Math.max(hm.L(34.0f), uh9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            uh9 uh9Var4 = (uh9) arrayList.get(i23);
                            uh9Var4.getClass();
                            int max4 = i25 - Math.max(hm.L(34.0f), uh9Var4.a.f());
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
                    uh9 uh9Var5 = (uh9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    wm9 wm9Var = uh9Var5.a;
                    wm9Var.e = Math.max(hm.L(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) uh9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = wm9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            uh9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            L = ((uh9) arrayList.get(0)).a.d();
            L2 = hm.L(8.0f);
        } else {
            L = hm.L(rha.S0 + 18);
            L2 = hm.L(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + L2 + L;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = brb.Fi;
        wqb wqbVar = this.r;
        int v0 = brb.v0(i, wqbVar);
        int i2 = brb.d6;
        int v02 = brb.v0(i2, wqbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            brb.F1(background, brb.v(v02, brb.p1(0.1f, v0)), false);
            brb.F1(background, brb.p1(0.16f, v0), true);
            textView.invalidate();
            pk7 pk7Var = this.I;
            removeCallbacks(pk7Var);
            postDelayed(pk7Var, 100L);
            try {
                if (getBackground() instanceof nj9) {
                    ((nj9) getBackground()).a(brb.v0(i2, wqbVar));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
