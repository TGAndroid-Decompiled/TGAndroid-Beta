package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class vy8 extends to9 {
    public final Context c;
    public final xy8 d;

    public vy8(xy8 xy8Var, Context context) {
        this.d = xy8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i;
        int b = vp9Var.b();
        xy8 xy8Var = this.d;
        if (b != xy8Var.m0 && b != xy8Var.y0 && b != xy8Var.z0) {
            if (xy8Var.M && b >= (i = xy8Var.r0) && b < xy8Var.H + i) {
                if (b - i < xy8Var.y) {
                    return false;
                }
            } else if (b != xy8Var.s0 && b != xy8Var.v0 && b != xy8Var.w0 && (xy8Var.R != 0 || b != xy8Var.x0)) {
                return false;
            }
            return true;
        }
        return !xy8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        xy8 xy8Var = this.d;
        if (i != xy8Var.l0 && i != xy8Var.q0 && i != xy8Var.u0) {
            if (i == xy8Var.p0) {
                return 1;
            }
            if (i != xy8Var.t0 && i != xy8Var.A0 && i != xy8Var.o0) {
                if (i == xy8Var.s0) {
                    return 3;
                }
                if (i == xy8Var.m0) {
                    return 4;
                }
                if (i == xy8Var.n0) {
                    return 7;
                }
                if (i != xy8Var.v0 && i != xy8Var.w0 && i != xy8Var.x0 && i != xy8Var.y0 && i != xy8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        xy8 xy8Var = this.d;
        byte b = xy8Var.R;
        boolean z = xy8Var.h0;
        int i6 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        c5c c5cVar = (c5c) view;
                        c5cVar.g(-1, l8c.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = l8c.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        n9c.x(c5cVar, drawable, i7, null, mode);
                        n9c.x(c5cVar, drawable2, l8c.e7, null, mode);
                        sr2 sr2Var = new sr2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743512;
                        } else {
                            i5 = 2131754464;
                        }
                        c5cVar.p(xo6.M0(i5, null), sr2Var, false);
                        return;
                    }
                    return;
                }
                s5c s5cVar = (s5c) view;
                s5cVar.setFixedSize(0);
                n9c.Z(s5cVar, context, 2131231239, l8c.V6);
                if (i == xy8Var.o0) {
                    s5cVar.setText(xo6.M0(2131754465, null));
                    return;
                } else if (i == xy8Var.A0) {
                    s5cVar.setFixedSize(12);
                    s5cVar.setText(null);
                    return;
                } else {
                    int i8 = xy8Var.n - xy8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743552;
                        } else {
                            i4 = 2131754462;
                        }
                        s5cVar.setText(xo6.M0(i4, null));
                        return;
                    } else if (z) {
                        s5cVar.setText(xo6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        s5cVar.setText(xo6.a0("AddAnOptionInfo", null, 2131754463, xo6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            g5c g5cVar = (g5c) view;
            g5cVar.setEnabled(!xy8Var.M);
            Switch checkBox = g5cVar.getCheckBox();
            if (!xy8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == xy8Var.y0) {
                g5cVar.f(xo6.M0(2131743537, null), xy8Var.L, true);
                g5cVar.e(null, true);
                return;
            } else if (i == xy8Var.z0) {
                g5cVar.f(xo6.M0(2131743536, null), xy8Var.N, false);
                g5cVar.e(null, true);
                return;
            } else if (i == xy8Var.v0) {
                String M0 = xo6.M0(2131746739, null);
                boolean z4 = xy8Var.K;
                if (xy8Var.w0 != -1 || xy8Var.x0 != -1) {
                    z3 = true;
                }
                g5cVar.f(M0, z4, z3);
                g5cVar.e(null, true);
                return;
            } else if (i == xy8Var.w0) {
                String M02 = xo6.M0(2131746727, null);
                boolean z5 = xy8Var.O;
                if (xy8Var.x0 != -1) {
                    z3 = true;
                }
                g5cVar.f(M02, z5, z3);
                g5cVar.e(null, true);
                return;
            } else if (i == xy8Var.x0) {
                g5cVar.f(xo6.M0(2131746725, null), xy8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                g5cVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        xr5 xr5Var = (xr5) view;
        if (i == xy8Var.l0) {
            if (z) {
                if (xy8Var.D0 != null) {
                    i3 = 2131743518;
                } else {
                    i3 = 2131743498;
                }
            } else {
                i3 = 2131746726;
            }
            xr5Var.setText(xo6.M0(i3, null));
        } else if (i == xy8Var.q0) {
            if (b == 1) {
                xr5Var.setText(xo6.M0(2131746008, null));
                return;
            }
            if (z) {
                i2 = 2131743516;
            } else {
                i2 = 2131754199;
            }
            xr5Var.setText(xo6.M0(i2, null));
        } else if (i == xy8Var.u0) {
            xr5Var.setText(xo6.M0(2131745048, null));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        uy8 uy8Var;
        xy8 xy8Var = this.d;
        boolean z = xy8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    uy8 uy8Var2 = new uy8(this, context, z ? 1 : 0, new jx6(xy8Var, (byte) 26));
                                    n9c.h(l8c.X5, null, uy8Var2);
                                    uy8Var2.d(new h10(this, uy8Var2, (byte) 9));
                                    uy8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = uy8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new dh(this, uy8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(uy8Var2, (byte) 5));
                                    uy8Var = uy8Var2;
                                } else {
                                    ty8 ty8Var = new ty8(this, context, z ? 1 : 0);
                                    ty8Var.e();
                                    n9c.h(l8c.X5, null, ty8Var);
                                    ty8Var.d(new h10(this, ty8Var, (byte) 8));
                                    uy8Var = ty8Var;
                                }
                            } else {
                                View g5cVar = new g5c(context);
                                n9c.h(l8c.X5, null, g5cVar);
                                uy8Var = g5cVar;
                            }
                        } else {
                            sy8 sy8Var = new sy8(this, context, z ? 1 : 0);
                            sy8Var.e();
                            n9c.h(l8c.X5, null, sy8Var);
                            sy8Var.d(new h10(this, sy8Var, (byte) 7));
                            uy8Var = sy8Var;
                        }
                    } else {
                        View c5cVar = new c5c(context);
                        n9c.h(l8c.X5, null, c5cVar);
                        uy8Var = c5cVar;
                    }
                } else {
                    uy8Var = new s5c(context);
                }
            } else {
                uy8Var = new qva(context, (dg9) null);
            }
        } else {
            View xr5Var = new xr5(this.c, l8c.F6, 21, 15, false, null);
            n9c.h(l8c.X5, null, xr5Var);
            uy8Var = xr5Var;
        }
        return yz6.g(uy8Var, uy8Var, -1, -2);
    }

    @Override
    public final void y(vp9 vp9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        xy8 xy8Var = this.d;
        boolean z2 = xy8Var.h0;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            az8 az8Var = (az8) view;
            az8Var.setTag(1);
            g10 g10Var = az8Var.d;
            CharSequence charSequence2 = xy8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743497;
            } else {
                i3 = 2131746009;
            }
            az8Var.o(charSequence, xo6.M0(i3, null), false);
            az8Var.setTag(null);
            az8Var.setEnabled(!xy8Var.M);
            g10Var.setEnabled(!xy8Var.M);
            int i5 = l8c.A6;
            if (!xy8Var.M) {
                f = 1.0f;
            }
            n9c.Y(g10Var, n9c.K(f, i5), xy8Var.getResourceProvider());
            xy8Var.B0(vp9Var.b(), view);
        } else if (i4 == 5) {
            int b = vp9Var.b();
            az8 az8Var2 = (az8) view;
            az8Var2.setTag(1);
            g10 g10Var2 = az8Var2.d;
            int i6 = b - xy8Var.r0;
            if (xy8Var.M && i6 < xy8Var.y) {
                z = false;
            } else {
                z = true;
            }
            g10Var2.setEnabled(z);
            int i7 = l8c.A6;
            if (z) {
                f = 1.0f;
            }
            n9c.Y(g10Var2, n9c.K(f, i7), xy8Var.getResourceProvider());
            CharSequence charSequence3 = xy8Var.w[i6];
            if (z2) {
                i = 2131743499;
            } else {
                i = 2131747336;
            }
            az8Var2.o(charSequence3, xo6.M0(i, null), true);
            az8Var2.setTag(null);
            ImageView imageView = az8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = az8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!xy8Var.j0 && xy8Var.k0 == b) {
                EditTextBoldCursor textView = az8Var2.getTextView();
                textView.requestFocus();
                cn.I3(textView);
                xy8Var.j0 = false;
                xy8Var.k0 = -1;
            }
            xy8Var.B0(b, view);
        } else if (i4 == 7) {
            az8 az8Var3 = (az8) view;
            az8Var3.setTag(1);
            CharSequence charSequence4 = xy8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            az8Var3.o(charSequence, xo6.M0(2131754467, null), false);
            az8Var3.setTag(null);
            xy8Var.B0(vp9Var.b(), view);
        }
    }

    @Override
    public final void z(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((az8) vp9Var.a).getTextView();
            if (textView.isFocused()) {
                xy8 xy8Var = this.d;
                if (xy8Var.g0) {
                    izb izbVar = xy8Var.U;
                    if (izbVar != null) {
                        izbVar.f();
                    }
                    xy8Var.t0(true);
                }
                xy8Var.f0 = null;
                textView.clearFocus();
                cn.x1(textView);
            }
        }
    }
}
