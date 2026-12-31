package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class x05 extends sy0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final rua C1;
    public final fn2[] D1;
    public final fn2[] E1;
    public final bg0 k1;
    public final nxc l1;
    public final String m1;
    public final long n1;
    public final kl5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final k61 u1;
    public final xo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final tq9 y1;
    public wk z1;

    public x05(final int r30, final long r31, defpackage.rua r33, defpackage.nxc r34, final defpackage.wue r35, final android.content.Context r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x05.<init>(int, long, rua, nxc, wue, android.content.Context):void");
    }

    public final void A0(int i, boolean z) {
        if (this.A1 != i) {
            this.A1 = i;
            String G = rf6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new lj4(this, (byte) 24), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.B1 == 0 && this.z1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        k61 k61Var = this.u1;
        if (k61Var.h0 != z2) {
            k61Var.setEnabled(z2);
            k61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = k61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                qp8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            k61Var.setAlpha(f);
        }
    }

    public final void z0(wk wkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r16;
        int i;
        int i2;
        int i3;
        boolean z7;
        int i4;
        int i5;
        int i6;
        boolean z8;
        String E;
        fn2[] fn2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        wk wkVar2 = wkVar;
        xk xkVar = xk.a;
        xk xkVar2 = xk.b;
        wk wkVar3 = this.z1;
        int i8 = this.B1;
        this.B1 = 0;
        if (wkVar2 != null) {
            this.z1 = wkVar2;
        } else {
            wkVar2 = wk.j(0L, wkVar3.a);
            this.z1 = wkVar2;
            this.B1 |= 1;
        }
        long j = ((wk) ((e17[]) this.y1.b)[wkVar2.a.ordinal()].c).b;
        wk wkVar4 = this.z1;
        if (j < wkVar4.b) {
            this.B1 |= 4;
        }
        if (!wkVar4.l() && ((wk) ((e17[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        if (!z2 && wkVar3.a == this.z1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && wkVar3.b == this.z1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i8 == this.B1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z4) {
            ImageView imageView = this.x1;
            tq9 tq9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            kl5 kl5Var = this.o1;
            boolean z9 = false;
            if (kl5Var != null) {
                if (this.z1.a == xkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                kl5Var.a(i7, z3);
            }
            String s = nth.s(this.n1);
            xk xkVar3 = this.z1.a;
            if (xkVar3 == xkVar) {
                dd8.p(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((e17[]) tq9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (xkVar3 == xkVar2) {
                dd8.p(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wk) ((e17[]) tq9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.z1.a == xkVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.z1.a == xkVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.z1.a == xkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.z1.a == xkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.z1.a == xkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.z1.a == xkVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.z1.a == xkVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.z1.a == xkVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            bg0 bg0Var = this.k1;
            r16 = z9;
            if (bg0Var != null) {
                xk xkVar4 = this.z1.a;
                r16 = z9;
                if (bg0Var.e != xkVar4) {
                    bg0Var.e = xkVar4;
                    bg0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.z1.a == xkVar) {
                i = 2131749547;
            } else {
                i = 2131749539;
            }
            this.p1.setText(rf6.M0(i, null));
            tq9 tq9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            xk xkVar5 = this.z1.a;
            int i9 = this.B1;
            if ((i9 & 4) != 0) {
                if (xkVar5 == xkVar) {
                    i6 = 2131749545;
                } else {
                    i6 = 2131749537;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((wk) ((e17[]) tq9Var2.b)[xkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                dd8.p(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (xkVar5 == xkVar) {
                    i3 = 2131749544;
                } else {
                    i3 = 2131749536;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((wk) ((e17[]) tq9Var2.b)[xkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                dd8.p(null, null, i3, objArr2, textView2);
            } else {
                if (xkVar5 == xkVar) {
                    i2 = 2131749546;
                } else {
                    i2 = 2131749538;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                dd8.p(null, null, i2, objArr3, textView2);
            }
            if ((this.B1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = ave.k7;
            } else {
                i4 = ave.s6;
            }
            bwe.X(textView2, i4, this.K0);
            EditTextBoldCursor editTextBoldCursor2 = this.q1;
            if (z7) {
                i5 = ave.k7;
            } else {
                i5 = ave.A6;
            }
            bwe.X(editTextBoldCursor2, i5, this.K0);
        }
        if (z4 || z5 || z6) {
            wk wkVar5 = this.z1;
            if (wkVar5.a == xkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            k61 k61Var = this.u1;
            if (z8) {
                E = wkVar5.b();
            } else {
                E = rf6.E(wkVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = rf6.a0(null, null, 2131749581, objArr4);
            if (z8) {
                fn2VarArr = this.E1;
            } else {
                fn2VarArr = this.D1;
            }
            k61Var.i(n2b.B1(n2b.h1(z8, a0, fn2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xk xkVar6 = this.z1.a;
            int i10 = this.a;
            if (xkVar6 == xkVar2) {
                d = gg7.w1(i10).r4.k.i;
            } else {
                d = gg7.w1(i10).r4.K3.i * 1.0E-5d;
            }
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.z1.c() * d * 100.0d), r16));
            this.v1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.z1.b();
            this.q1.setText(b);
            this.q1.setSelection(b.length());
        }
    }
}
