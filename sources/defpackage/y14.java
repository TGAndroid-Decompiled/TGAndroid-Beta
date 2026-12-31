package defpackage;
public final class y14 implements crf {
    public final boolean a;
    public final w34 b;

    public y14(w34 w34Var, boolean z) {
        this.b = w34Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        w34 w34Var = this.b;
        w14 w14Var = w34Var.h;
        boolean z2 = false;
        if (w14Var != null) {
            int currentItem = w14Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (w34Var.E1 != i2) {
                w34Var.E1 = i2;
                gg7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        w34Var.J(z, true);
        if (i == 2 && (this.a || w34Var.z0)) {
            z2 = true;
        }
        w34Var.O(z2, true);
        if (w34Var.x1.y()) {
            if (i == 0) {
                o14 o14Var = w34Var.c0;
                if (o14Var != null) {
                    o14Var.d.requestFocus();
                }
            } else if (i == 1) {
                o14 o14Var2 = w34Var.s0;
                if (o14Var2 != null) {
                    o14Var2.d.requestFocus();
                }
            } else {
                o14 o14Var3 = w34Var.K0;
                if (o14Var3 != null) {
                    o14Var3.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        o14 o14Var;
        o14 o14Var2;
        int i3;
        int i4;
        int i5;
        w34 w34Var = this.b;
        o14 o14Var3 = w34Var.K0;
        o14 o14Var4 = w34Var.s0;
        o14 o14Var5 = w34Var.c0;
        o2a o2aVar = w34Var.G0;
        q14 q14Var = w34Var.H0;
        j24 j24Var = w34Var.t0;
        q14 q14Var2 = w34Var.l0;
        n24 n24Var = w34Var.T;
        int i6 = 2;
        boolean z = true;
        if (w34Var.B0 != null && w34Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                n24Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                q14Var2.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                j24Var.setVisibility(i5);
                q14Var.setVisibility(8);
                if (o2aVar != null) {
                    o2aVar.setVisibility(8);
                }
            } else if (i == 1) {
                n24Var.setVisibility(8);
                q14Var2.setVisibility(0);
                j24Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                q14Var.setVisibility(i3);
                if (o2aVar != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    o2aVar.setVisibility(i7);
                }
            } else if (i == 2) {
                n24Var.setVisibility(8);
                q14Var2.setVisibility(8);
                j24Var.setVisibility(8);
                q14Var.setVisibility(0);
                if (o2aVar != null) {
                    o2aVar.setVisibility(0);
                }
            }
        }
        w34Var.getMeasuredWidth();
        w34Var.getPaddingLeft();
        w34Var.getPaddingRight();
        a34 a34Var = w34Var.x1;
        if (a34Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                a34Var.p(i6);
            } else if (i == 2) {
                a34Var.p(3);
            } else {
                a34Var.p(0);
            }
        }
        w34Var.K(true);
        int currentItem = w34Var.h.getCurrentItem();
        if (currentItem == 0) {
            o14Var = o14Var5;
        } else if (currentItem == 1) {
            o14Var = o14Var4;
        } else {
            o14Var = o14Var3;
        }
        String obj = o14Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                o14Var2 = o14Var5;
            } else if (i10 == 1) {
                o14Var2 = o14Var4;
            } else {
                o14Var2 = o14Var3;
            }
            if (o14Var2 != null) {
                k34 k34Var = o14Var2.d;
                if (o14Var2 != o14Var && k34Var != null && !k34Var.getText().toString().equals(obj)) {
                    k34Var.setText(obj);
                    k34Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w34Var.P(z);
        w34Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
