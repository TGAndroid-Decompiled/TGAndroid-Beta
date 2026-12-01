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
public final class wj9 extends qj9 implements ssb {
    public final ArrayList E;
    public uj9 F;
    public int G;
    public int H;
    public final f87 I;
    public final int n;
    public final vsb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final jl9 x;
    public final TextView y;

    public wj9(int i, vsb vsbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new f87(this, (byte) 19);
        this.n = i;
        this.r = vsbVar;
        f(gl.M(16.0f), gl.M(4.0f), gl.M(16.0f), gl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, rxe.e(-1, -1, 23));
        jl9 jl9Var = new jl9(2131232050, vsbVar, context);
        jl9Var.e = (byte) 19;
        jl9Var.updateColors();
        this.x = jl9Var;
        jl9Var.setSelected(true);
        jl9Var.setContentDescription(ue6.M0(2131754479, null));
        jl9Var.setOnClickListener(new View.OnClickListener(this) {
            public final wj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b = r2;
                wj9 wj9Var = this.b;
                switch (b) {
                    case 0:
                        uj9 uj9Var = wj9Var.F;
                        if (uj9Var != null && (xk0Var = wj9Var.a) != null) {
                            en9 en9Var = ((wm9) uj9Var).a;
                            en9Var.q3(false);
                            en9Var.p3.F(new bn9(en9Var, xk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        uj9 uj9Var2 = wj9Var.F;
                        if (uj9Var2 != null && (xk0Var2 = wj9Var.a) != null) {
                            en9 en9Var2 = ((wm9) uj9Var2).a;
                            en9Var2.q3(false);
                            en9Var2.p3.F(new bn9(en9Var2, xk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(jl9Var, rxe.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ue6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(gl.M(7.0f));
        textView.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final wj9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b = r2;
                wj9 wj9Var = this.b;
                switch (b) {
                    case 0:
                        uj9 uj9Var = wj9Var.F;
                        if (uj9Var != null && (xk0Var = wj9Var.a) != null) {
                            en9 en9Var = ((wm9) uj9Var).a;
                            en9Var.q3(false);
                            en9Var.p3.F(new bn9(en9Var, xk0Var, -1), view);
                            return;
                        }
                        return;
                    default:
                        uj9 uj9Var2 = wj9Var.F;
                        if (uj9Var2 != null && (xk0Var2 = wj9Var.a) != null) {
                            en9 en9Var2 = ((wm9) uj9Var2).a;
                            en9Var2.q3(false);
                            en9Var2.p3.F(new bn9(en9Var2, xk0Var2, -1), view);
                            return;
                        }
                        return;
                }
            }
        });
        addView(textView, rxe.e(-2, 38, 17));
        int i2 = zsb.Fi;
        int v0 = zsb.v0(i2, vsbVar);
        int v = zsb.v(zsb.v0(zsb.d6, vsbVar), zsb.p1(0.1f, v0));
        xtb.X(textView, i2, vsbVar);
        textView.setBackground(zsb.Z(v, zsb.p1(0.16f, v0), gl.M(19.0f), gl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(2131232050).mutate();
        xtb.x(this, mutate, i2, vsbVar, PorterDuff.Mode.SRC_IN);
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
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj9.i():void");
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
            i3 = gl.M(45.0f);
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
                int max2 = Math.max(0, max - (gl.M(7.0f) * i8));
                int[] iArr = new int[size3];
                int i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    tj9 tj9Var = (tj9) arrayList.get(i10);
                    tj9Var.getClass();
                    int max3 = Math.max(gl.M(34.0f), tj9Var.a.i());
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
                        tj9 tj9Var2 = (tj9) arrayList.get(i20);
                        tj9Var2.getClass();
                        i19 += i21 - Math.max(gl.M(34.0f), tj9Var2.a.f());
                    }
                    if (i19 <= 0) {
                        for (int i22 = 0; i22 < size3; i22++) {
                            tj9 tj9Var3 = (tj9) arrayList.get(i22);
                            tj9Var3.getClass();
                            iArr[i22] = Math.max(gl.M(34.0f), tj9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i9 - max2, i19);
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < size3) {
                            int i25 = iArr[i23];
                            tj9 tj9Var4 = (tj9) arrayList.get(i23);
                            tj9Var4.getClass();
                            int max4 = i25 - Math.max(gl.M(34.0f), tj9Var4.a.f());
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
                    tj9 tj9Var5 = (tj9) arrayList.get(i26);
                    int i27 = iArr[i26];
                    to9 to9Var = tj9Var5.a;
                    to9Var.e = Math.max(gl.M(34.0f), i27);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) tj9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i28 = layoutParams2.width;
                        int i29 = to9Var.e;
                        if (i28 != i29) {
                            layoutParams2.width = i29;
                            tj9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((tj9) arrayList.get(0)).a.d();
            M2 = gl.M(8.0f);
        } else {
            M = gl.M(sja.S0 + 18);
            M2 = gl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override
    public final void updateColors() {
        this.x.updateColors();
        int i = zsb.Fi;
        vsb vsbVar = this.r;
        int v0 = zsb.v0(i, vsbVar);
        int i2 = zsb.d6;
        int v02 = zsb.v0(i2, vsbVar);
        if (v0 != this.G || v02 != this.H) {
            this.G = v0;
            this.H = v02;
            TextView textView = this.y;
            Drawable background = textView.getBackground();
            zsb.F1(background, zsb.v(v02, zsb.p1(0.1f, v0)), false);
            zsb.F1(background, zsb.p1(0.16f, v0), true);
            textView.invalidate();
            f87 f87Var = this.I;
            removeCallbacks(f87Var);
            postDelayed(f87Var, 100L);
            try {
                if (getBackground() instanceof kl9) {
                    ((kl9) getBackground()).a(zsb.v0(i2, vsbVar));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
