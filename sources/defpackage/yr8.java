package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class yr8 extends bh9 {
    public final Context c;
    public final as8 d;

    public yr8(as8 as8Var, Context context) {
        this.d = as8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i;
        int b = ci9Var.b();
        as8 as8Var = this.d;
        if (b != as8Var.m0 && b != as8Var.y0 && b != as8Var.z0) {
            if (as8Var.M && b >= (i = as8Var.r0) && b < as8Var.H + i) {
                if (b - i < as8Var.y) {
                    return false;
                }
            } else if (b != as8Var.s0 && b != as8Var.v0 && b != as8Var.w0 && (as8Var.R != 0 || b != as8Var.x0)) {
                return false;
            }
            return true;
        }
        return !as8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        as8 as8Var = this.d;
        if (i != as8Var.l0 && i != as8Var.q0 && i != as8Var.u0) {
            if (i == as8Var.p0) {
                return 1;
            }
            if (i != as8Var.t0 && i != as8Var.A0 && i != as8Var.o0) {
                if (i == as8Var.s0) {
                    return 3;
                }
                if (i == as8Var.m0) {
                    return 4;
                }
                if (i == as8Var.n0) {
                    return 7;
                }
                if (i != as8Var.v0 && i != as8Var.w0 && i != as8Var.x0 && i != as8Var.y0 && i != as8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        as8 as8Var = this.d;
        byte b = as8Var.R;
        boolean z = as8Var.h0;
        int i6 = ci9Var.f;
        View view = ci9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        pie pieVar = (pie) view;
                        pieVar.g(-1, yle.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = yle.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        ane.x(pieVar, drawable, i7, null, mode);
                        ane.x(pieVar, drawable2, yle.e7, null, mode);
                        wo2 wo2Var = new wo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743481;
                        } else {
                            i5 = 2131754464;
                        }
                        pieVar.p(fj6.M0(i5, null), wo2Var, false);
                        return;
                    }
                    return;
                }
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                ane.Z(fjeVar, context, 2131231239, yle.V6);
                if (i == as8Var.o0) {
                    fjeVar.setText(fj6.M0(2131754465, null));
                    return;
                } else if (i == as8Var.A0) {
                    fjeVar.setFixedSize(12);
                    fjeVar.setText(null);
                    return;
                } else {
                    int i8 = as8Var.n - as8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743521;
                        } else {
                            i4 = 2131754462;
                        }
                        fjeVar.setText(fj6.M0(i4, null));
                        return;
                    } else if (z) {
                        fjeVar.setText(fj6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        fjeVar.setText(fj6.a0("AddAnOptionInfo", null, 2131754463, fj6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            tie tieVar = (tie) view;
            tieVar.setEnabled(!as8Var.M);
            Switch checkBox = tieVar.getCheckBox();
            if (!as8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == as8Var.y0) {
                tieVar.f(fj6.M0(2131743506, null), as8Var.L, true);
                tieVar.e(null, true);
                return;
            } else if (i == as8Var.z0) {
                tieVar.f(fj6.M0(2131743505, null), as8Var.N, false);
                tieVar.e(null, true);
                return;
            } else if (i == as8Var.v0) {
                String M0 = fj6.M0(2131746709, null);
                boolean z4 = as8Var.K;
                if (as8Var.w0 != -1 || as8Var.x0 != -1) {
                    z3 = true;
                }
                tieVar.f(M0, z4, z3);
                tieVar.e(null, true);
                return;
            } else if (i == as8Var.w0) {
                String M02 = fj6.M0(2131746697, null);
                boolean z5 = as8Var.O;
                if (as8Var.x0 != -1) {
                    z3 = true;
                }
                tieVar.f(M02, z5, z3);
                tieVar.e(null, true);
                return;
            } else if (i == as8Var.x0) {
                tieVar.f(fj6.M0(2131746695, null), as8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                tieVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        bm5 bm5Var = (bm5) view;
        if (i == as8Var.l0) {
            if (z) {
                if (as8Var.D0 != null) {
                    i3 = 2131743487;
                } else {
                    i3 = 2131743467;
                }
            } else {
                i3 = 2131746696;
            }
            bm5Var.setText(fj6.M0(i3, null));
        } else if (i == as8Var.q0) {
            if (b == 1) {
                bm5Var.setText(fj6.M0(2131745978, null));
                return;
            }
            if (z) {
                i2 = 2131743485;
            } else {
                i2 = 2131754199;
            }
            bm5Var.setText(fj6.M0(i2, null));
        } else if (i == as8Var.u0) {
            bm5Var.setText(fj6.M0(2131745018, null));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        xr8 xr8Var;
        as8 as8Var = this.d;
        boolean z = as8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    xr8 xr8Var2 = new xr8(this, context, z ? 1 : 0, new cr6(as8Var, (byte) 27));
                                    ane.h(yle.X5, null, xr8Var2);
                                    xr8Var2.d(new q00(this, xr8Var2, (byte) 9));
                                    xr8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = xr8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new zg(this, xr8Var2, (byte) 3));
                                    textView.setOnKeyListener(new x6(xr8Var2, (byte) 5));
                                    xr8Var = xr8Var2;
                                } else {
                                    wr8 wr8Var = new wr8(this, context, z ? 1 : 0);
                                    wr8Var.e();
                                    ane.h(yle.X5, null, wr8Var);
                                    wr8Var.d(new q00(this, wr8Var, (byte) 8));
                                    xr8Var = wr8Var;
                                }
                            } else {
                                View tieVar = new tie(context);
                                ane.h(yle.X5, null, tieVar);
                                xr8Var = tieVar;
                            }
                        } else {
                            vr8 vr8Var = new vr8(this, context, z ? 1 : 0);
                            vr8Var.e();
                            ane.h(yle.X5, null, vr8Var);
                            vr8Var.d(new q00(this, vr8Var, (byte) 7));
                            xr8Var = vr8Var;
                        }
                    } else {
                        View pieVar = new pie(context);
                        ane.h(yle.X5, null, pieVar);
                        xr8Var = pieVar;
                    }
                } else {
                    xr8Var = new fje(context);
                }
            } else {
                xr8Var = new tma(context, (y69) null);
            }
        } else {
            View bm5Var = new bm5(this.c, yle.F6, 21, 15, false, null);
            ane.h(yle.X5, null, bm5Var);
            xr8Var = bm5Var;
        }
        return zt6.i(xr8Var, xr8Var, -1, -2);
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        as8 as8Var = this.d;
        boolean z2 = as8Var.h0;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            ds8 ds8Var = (ds8) view;
            ds8Var.setTag(1);
            p00 p00Var = ds8Var.d;
            CharSequence charSequence2 = as8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743466;
            } else {
                i3 = 2131745979;
            }
            ds8Var.o(charSequence, fj6.M0(i3, null), false);
            ds8Var.setTag(null);
            ds8Var.setEnabled(!as8Var.M);
            p00Var.setEnabled(!as8Var.M);
            int i5 = yle.A6;
            if (!as8Var.M) {
                f = 1.0f;
            }
            ane.Y(p00Var, ane.K(f, i5), as8Var.getResourceProvider());
            as8Var.B0(ci9Var.b(), view);
        } else if (i4 == 5) {
            int b = ci9Var.b();
            ds8 ds8Var2 = (ds8) view;
            ds8Var2.setTag(1);
            p00 p00Var2 = ds8Var2.d;
            int i6 = b - as8Var.r0;
            if (as8Var.M && i6 < as8Var.y) {
                z = false;
            } else {
                z = true;
            }
            p00Var2.setEnabled(z);
            int i7 = yle.A6;
            if (z) {
                f = 1.0f;
            }
            ane.Y(p00Var2, ane.K(f, i7), as8Var.getResourceProvider());
            CharSequence charSequence3 = as8Var.w[i6];
            if (z2) {
                i = 2131743468;
            } else {
                i = 2131747306;
            }
            ds8Var2.o(charSequence3, fj6.M0(i, null), true);
            ds8Var2.setTag(null);
            ImageView imageView = ds8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = ds8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!as8Var.j0 && as8Var.k0 == b) {
                EditTextBoldCursor textView = ds8Var2.getTextView();
                textView.requestFocus();
                nm.J3(textView);
                as8Var.j0 = false;
                as8Var.k0 = -1;
            }
            as8Var.B0(b, view);
        } else if (i4 == 7) {
            ds8 ds8Var3 = (ds8) view;
            ds8Var3.setTag(1);
            CharSequence charSequence4 = as8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            ds8Var3.o(charSequence, fj6.M0(2131754467, null), false);
            ds8Var3.setTag(null);
            as8Var.B0(ci9Var.b(), view);
        }
    }

    @Override
    public final void z(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ds8) ci9Var.a).getTextView();
            if (textView.isFocused()) {
                as8 as8Var = this.d;
                if (as8Var.g0) {
                    mpb mpbVar = as8Var.U;
                    if (mpbVar != null) {
                        mpbVar.f();
                    }
                    as8Var.u0(true);
                }
                as8Var.f0 = null;
                textView.clearFocus();
                nm.x1(textView);
            }
        }
    }
}
