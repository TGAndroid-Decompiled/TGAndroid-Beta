package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class vx8 extends tn9 {
    public final Context c;
    public final xx8 d;

    public vx8(xx8 xx8Var, Context context) {
        this.d = xx8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i;
        int b = vo9Var.b();
        xx8 xx8Var = this.d;
        if (b != xx8Var.m0 && b != xx8Var.y0 && b != xx8Var.z0) {
            if (xx8Var.M && b >= (i = xx8Var.r0) && b < xx8Var.H + i) {
                if (b - i < xx8Var.y) {
                    return false;
                }
            } else if (b != xx8Var.s0 && b != xx8Var.v0 && b != xx8Var.w0 && (xx8Var.R != 0 || b != xx8Var.x0)) {
                return false;
            }
            return true;
        }
        return !xx8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        xx8 xx8Var = this.d;
        if (i != xx8Var.l0 && i != xx8Var.q0 && i != xx8Var.u0) {
            if (i == xx8Var.p0) {
                return 1;
            }
            if (i != xx8Var.t0 && i != xx8Var.A0 && i != xx8Var.o0) {
                if (i == xx8Var.s0) {
                    return 3;
                }
                if (i == xx8Var.m0) {
                    return 4;
                }
                if (i == xx8Var.n0) {
                    return 7;
                }
                if (i != xx8Var.v0 && i != xx8Var.w0 && i != xx8Var.x0 && i != xx8Var.y0 && i != xx8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        xx8 xx8Var = this.d;
        byte b = xx8Var.R;
        boolean z = xx8Var.h0;
        int i6 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        w3c w3cVar = (w3c) view;
                        w3cVar.g(-1, d7c.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = d7c.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        f8c.x(w3cVar, drawable, i7, null, mode);
                        f8c.x(w3cVar, drawable2, d7c.e7, null, mode);
                        qr2 qr2Var = new qr2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743515;
                        } else {
                            i5 = 2131754464;
                        }
                        w3cVar.p(uo6.M0(i5, null), qr2Var, false);
                        return;
                    }
                    return;
                }
                m4c m4cVar = (m4c) view;
                m4cVar.setFixedSize(0);
                f8c.Z(m4cVar, context, 2131231239, d7c.V6);
                if (i == xx8Var.o0) {
                    m4cVar.setText(uo6.M0(2131754465, null));
                    return;
                } else if (i == xx8Var.A0) {
                    m4cVar.setFixedSize(12);
                    m4cVar.setText(null);
                    return;
                } else {
                    int i8 = xx8Var.n - xx8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743555;
                        } else {
                            i4 = 2131754462;
                        }
                        m4cVar.setText(uo6.M0(i4, null));
                        return;
                    } else if (z) {
                        m4cVar.setText(uo6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        m4cVar.setText(uo6.a0("AddAnOptionInfo", null, 2131754463, uo6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            a4c a4cVar = (a4c) view;
            a4cVar.setEnabled(!xx8Var.M);
            Switch checkBox = a4cVar.getCheckBox();
            if (!xx8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == xx8Var.y0) {
                a4cVar.f(uo6.M0(2131743540, null), xx8Var.L, true);
                a4cVar.e(null, true);
                return;
            } else if (i == xx8Var.z0) {
                a4cVar.f(uo6.M0(2131743539, null), xx8Var.N, false);
                a4cVar.e(null, true);
                return;
            } else if (i == xx8Var.v0) {
                String M0 = uo6.M0(2131746742, null);
                boolean z4 = xx8Var.K;
                if (xx8Var.w0 != -1 || xx8Var.x0 != -1) {
                    z3 = true;
                }
                a4cVar.f(M0, z4, z3);
                a4cVar.e(null, true);
                return;
            } else if (i == xx8Var.w0) {
                String M02 = uo6.M0(2131746730, null);
                boolean z5 = xx8Var.O;
                if (xx8Var.x0 != -1) {
                    z3 = true;
                }
                a4cVar.f(M02, z5, z3);
                a4cVar.e(null, true);
                return;
            } else if (i == xx8Var.x0) {
                a4cVar.f(uo6.M0(2131746728, null), xx8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                a4cVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        tr5 tr5Var = (tr5) view;
        if (i == xx8Var.l0) {
            if (z) {
                if (xx8Var.D0 != null) {
                    i3 = 2131743521;
                } else {
                    i3 = 2131743501;
                }
            } else {
                i3 = 2131746729;
            }
            tr5Var.setText(uo6.M0(i3, null));
        } else if (i == xx8Var.q0) {
            if (b == 1) {
                tr5Var.setText(uo6.M0(2131746011, null));
                return;
            }
            if (z) {
                i2 = 2131743519;
            } else {
                i2 = 2131754199;
            }
            tr5Var.setText(uo6.M0(i2, null));
        } else if (i == xx8Var.u0) {
            tr5Var.setText(uo6.M0(2131745051, null));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ux8 ux8Var;
        xx8 xx8Var = this.d;
        boolean z = xx8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    ux8 ux8Var2 = new ux8(this, context, z ? 1 : 0, new tw6(xx8Var, (byte) 27));
                                    f8c.h(d7c.X5, null, ux8Var2);
                                    ux8Var2.d(new h10(this, ux8Var2, (byte) 9));
                                    ux8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = ux8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new dh(this, ux8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(ux8Var2, (byte) 5));
                                    ux8Var = ux8Var2;
                                } else {
                                    tx8 tx8Var = new tx8(this, context, z ? 1 : 0);
                                    tx8Var.e();
                                    f8c.h(d7c.X5, null, tx8Var);
                                    tx8Var.d(new h10(this, tx8Var, (byte) 8));
                                    ux8Var = tx8Var;
                                }
                            } else {
                                View a4cVar = new a4c(context);
                                f8c.h(d7c.X5, null, a4cVar);
                                ux8Var = a4cVar;
                            }
                        } else {
                            sx8 sx8Var = new sx8(this, context, z ? 1 : 0);
                            sx8Var.e();
                            f8c.h(d7c.X5, null, sx8Var);
                            sx8Var.d(new h10(this, sx8Var, (byte) 7));
                            ux8Var = sx8Var;
                        }
                    } else {
                        View w3cVar = new w3c(context);
                        f8c.h(d7c.X5, null, w3cVar);
                        ux8Var = w3cVar;
                    }
                } else {
                    ux8Var = new m4c(context);
                }
            } else {
                ux8Var = new qua(context, (hd9) null);
            }
        } else {
            View tr5Var = new tr5(this.c, d7c.F6, 21, 15, false, null);
            f8c.h(d7c.X5, null, tr5Var);
            ux8Var = tr5Var;
        }
        return jz6.h(ux8Var, ux8Var, -1, -2);
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        xx8 xx8Var = this.d;
        boolean z2 = xx8Var.h0;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            ay8 ay8Var = (ay8) view;
            ay8Var.setTag(1);
            g10 g10Var = ay8Var.d;
            CharSequence charSequence2 = xx8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743500;
            } else {
                i3 = 2131746012;
            }
            ay8Var.o(charSequence, uo6.M0(i3, null), false);
            ay8Var.setTag(null);
            ay8Var.setEnabled(!xx8Var.M);
            g10Var.setEnabled(!xx8Var.M);
            int i5 = d7c.A6;
            if (!xx8Var.M) {
                f = 1.0f;
            }
            f8c.Y(g10Var, f8c.K(f, i5), xx8Var.getResourceProvider());
            xx8Var.B0(vo9Var.b(), view);
        } else if (i4 == 5) {
            int b = vo9Var.b();
            ay8 ay8Var2 = (ay8) view;
            ay8Var2.setTag(1);
            g10 g10Var2 = ay8Var2.d;
            int i6 = b - xx8Var.r0;
            if (xx8Var.M && i6 < xx8Var.y) {
                z = false;
            } else {
                z = true;
            }
            g10Var2.setEnabled(z);
            int i7 = d7c.A6;
            if (z) {
                f = 1.0f;
            }
            f8c.Y(g10Var2, f8c.K(f, i7), xx8Var.getResourceProvider());
            CharSequence charSequence3 = xx8Var.w[i6];
            if (z2) {
                i = 2131743502;
            } else {
                i = 2131747339;
            }
            ay8Var2.o(charSequence3, uo6.M0(i, null), true);
            ay8Var2.setTag(null);
            ImageView imageView = ay8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = ay8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!xx8Var.j0 && xx8Var.k0 == b) {
                EditTextBoldCursor textView = ay8Var2.getTextView();
                textView.requestFocus();
                cn.I3(textView);
                xx8Var.j0 = false;
                xx8Var.k0 = -1;
            }
            xx8Var.B0(b, view);
        } else if (i4 == 7) {
            ay8 ay8Var3 = (ay8) view;
            ay8Var3.setTag(1);
            CharSequence charSequence4 = xx8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            ay8Var3.o(charSequence, uo6.M0(2131754467, null), false);
            ay8Var3.setTag(null);
            xx8Var.B0(vo9Var.b(), view);
        }
    }

    @Override
    public final void z(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ay8) vo9Var.a).getTextView();
            if (textView.isFocused()) {
                xx8 xx8Var = this.d;
                if (xx8Var.g0) {
                    cyb cybVar = xx8Var.U;
                    if (cybVar != null) {
                        cybVar.f();
                    }
                    xx8Var.t0(true);
                }
                xx8Var.f0 = null;
                textView.clearFocus();
                cn.x1(textView);
            }
        }
    }
}
