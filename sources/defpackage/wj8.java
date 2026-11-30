package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class wj8 extends k99 {
    public final Context c;
    public final yj8 d;

    public wj8(yj8 yj8Var, Context context) {
        this.d = yj8Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i;
        int b = na9Var.b();
        yj8 yj8Var = this.d;
        if (b != yj8Var.j0 && b != yj8Var.v0 && b != yj8Var.w0) {
            if (yj8Var.J && b >= (i = yj8Var.o0) && b < yj8Var.E + i) {
                if (b - i < yj8Var.y) {
                    return false;
                }
            } else if (b != yj8Var.p0 && b != yj8Var.s0 && b != yj8Var.t0 && (yj8Var.O != 0 || b != yj8Var.u0)) {
                return false;
            }
            return true;
        }
        return !yj8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        yj8 yj8Var = this.d;
        if (i != yj8Var.i0 && i != yj8Var.n0 && i != yj8Var.r0) {
            if (i == yj8Var.m0) {
                return 1;
            }
            if (i != yj8Var.q0 && i != yj8Var.x0 && i != yj8Var.l0) {
                if (i == yj8Var.p0) {
                    return 3;
                }
                if (i == yj8Var.j0) {
                    return 4;
                }
                if (i == yj8Var.k0) {
                    return 7;
                }
                if (i != yj8Var.s0 && i != yj8Var.t0 && i != yj8Var.u0 && i != yj8Var.v0 && i != yj8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        yj8 yj8Var = this.d;
        byte b = yj8Var.O;
        boolean z = yj8Var.e0;
        int i6 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        hnb hnbVar = (hnb) view;
                        hnbVar.g(-1, pqb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232578);
                        Drawable drawable2 = context.getResources().getDrawable(2131232579);
                        int i7 = pqb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        nrb.x(hnbVar, drawable, i7, null, mode);
                        nrb.x(hnbVar, drawable2, pqb.k7, null, mode);
                        in2 in2Var = new in2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743713;
                        } else {
                            i5 = 2131754464;
                        }
                        hnbVar.p(sc6.M0(i5, null), in2Var, false);
                        return;
                    }
                    return;
                }
                xnb xnbVar = (xnb) view;
                xnbVar.setFixedSize(0);
                nrb.Z(xnbVar, context, 2131231236, pqb.b7);
                if (i == yj8Var.l0) {
                    xnbVar.setText(sc6.M0(2131754465, null));
                    return;
                } else if (i == yj8Var.x0) {
                    xnbVar.setFixedSize(12);
                    xnbVar.setText(null);
                    return;
                } else {
                    int i8 = yj8Var.n - yj8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743753;
                        } else {
                            i4 = 2131754462;
                        }
                        xnbVar.setText(sc6.M0(i4, null));
                        return;
                    } else if (z) {
                        xnbVar.setText(sc6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        xnbVar.setText(sc6.a0("AddAnOptionInfo", null, 2131754463, sc6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            lnb lnbVar = (lnb) view;
            lnbVar.setEnabled(!yj8Var.J);
            Switch checkBox = lnbVar.getCheckBox();
            if (!yj8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == yj8Var.v0) {
                lnbVar.f(sc6.M0(2131743738, null), yj8Var.I, true);
                lnbVar.e(null, true);
                return;
            } else if (i == yj8Var.w0) {
                lnbVar.f(sc6.M0(2131743737, null), yj8Var.K, false);
                lnbVar.e(null, true);
                return;
            } else if (i == yj8Var.s0) {
                String M0 = sc6.M0(2131746897, null);
                boolean z4 = yj8Var.H;
                if (yj8Var.t0 != -1 || yj8Var.u0 != -1) {
                    z3 = true;
                }
                lnbVar.f(M0, z4, z3);
                lnbVar.e(null, true);
                return;
            } else if (i == yj8Var.t0) {
                String M02 = sc6.M0(2131746885, null);
                boolean z5 = yj8Var.L;
                if (yj8Var.u0 != -1) {
                    z3 = true;
                }
                lnbVar.f(M02, z5, z3);
                lnbVar.e(null, true);
                return;
            } else if (i == yj8Var.u0) {
                lnbVar.f(sc6.M0(2131746883, null), yj8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                lnbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        kg5 kg5Var = (kg5) view;
        if (i == yj8Var.i0) {
            if (z) {
                if (yj8Var.A0 != null) {
                    i3 = 2131743719;
                } else {
                    i3 = 2131743699;
                }
            } else {
                i3 = 2131746884;
            }
            kg5Var.setText(sc6.M0(i3, null));
        } else if (i == yj8Var.n0) {
            if (b == 1) {
                kg5Var.setText(sc6.M0(2131746166, null));
                return;
            }
            if (z) {
                i2 = 2131743717;
            } else {
                i2 = 2131754231;
            }
            kg5Var.setText(sc6.M0(i2, null));
        } else if (i == yj8Var.r0) {
            kg5Var.setText(sc6.M0(2131745215, null));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        vj8 vj8Var;
        yj8 yj8Var = this.d;
        boolean z = yj8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    vj8 vj8Var2 = new vj8(this, context, z ? 1 : 0, new ls7(yj8Var, (byte) 20));
                                    nrb.h(pqb.d6, null, vj8Var2);
                                    vj8Var2.c(new qy(this, vj8Var2, (byte) 9));
                                    vj8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = vj8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new gf(this, vj8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(vj8Var2, (byte) 5));
                                    vj8Var = vj8Var2;
                                } else {
                                    uj8 uj8Var = new uj8(this, context, z ? 1 : 0);
                                    uj8Var.e();
                                    nrb.h(pqb.d6, null, uj8Var);
                                    uj8Var.c(new qy(this, uj8Var, (byte) 8));
                                    vj8Var = uj8Var;
                                }
                            } else {
                                View lnbVar = new lnb(context);
                                nrb.h(pqb.d6, null, lnbVar);
                                vj8Var = lnbVar;
                            }
                        } else {
                            tj8 tj8Var = new tj8(this, context, z ? 1 : 0);
                            tj8Var.e();
                            nrb.h(pqb.d6, null, tj8Var);
                            tj8Var.c(new qy(this, tj8Var, (byte) 7));
                            vj8Var = tj8Var;
                        }
                    } else {
                        View hnbVar = new hnb(context);
                        nrb.h(pqb.d6, null, hnbVar);
                        vj8Var = hnbVar;
                    }
                } else {
                    vj8Var = new xnb(context);
                }
            } else {
                vj8Var = new efa(context, (ck9) null);
            }
        } else {
            View kg5Var = new kg5(this.c, pqb.L6, 21, 15, false, null);
            nrb.h(pqb.d6, null, kg5Var);
            vj8Var = kg5Var;
        }
        return uv6.h(vj8Var, vj8Var, -1, -2);
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        yj8 yj8Var = this.d;
        boolean z2 = yj8Var.e0;
        int i4 = na9Var.f;
        View view = na9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            bk8 bk8Var = (bk8) view;
            bk8Var.setTag(1);
            py pyVar = bk8Var.d;
            CharSequence charSequence2 = yj8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743698;
            } else {
                i3 = 2131746167;
            }
            bk8Var.o(charSequence, sc6.M0(i3, null), false);
            bk8Var.setTag(null);
            bk8Var.setEnabled(!yj8Var.J);
            pyVar.setEnabled(!yj8Var.J);
            int i5 = pqb.G6;
            if (!yj8Var.J) {
                f = 1.0f;
            }
            nrb.Y(pyVar, nrb.K(f, i5), yj8Var.getResourceProvider());
            yj8Var.r0(na9Var.b(), view);
        } else if (i4 == 5) {
            int b = na9Var.b();
            bk8 bk8Var2 = (bk8) view;
            bk8Var2.setTag(1);
            py pyVar2 = bk8Var2.d;
            int i6 = b - yj8Var.o0;
            if (yj8Var.J && i6 < yj8Var.y) {
                z = false;
            } else {
                z = true;
            }
            pyVar2.setEnabled(z);
            int i7 = pqb.G6;
            if (z) {
                f = 1.0f;
            }
            nrb.Y(pyVar2, nrb.K(f, i7), yj8Var.getResourceProvider());
            CharSequence charSequence3 = yj8Var.w[i6];
            if (z2) {
                i = 2131743700;
            } else {
                i = 2131747493;
            }
            bk8Var2.o(charSequence3, sc6.M0(i, null), true);
            bk8Var2.setTag(null);
            ImageView imageView = bk8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = bk8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!yj8Var.g0 && yj8Var.h0 == b) {
                EditTextBoldCursor textView = bk8Var2.getTextView();
                textView.requestFocus();
                gl.F3(textView);
                yj8Var.g0 = false;
                yj8Var.h0 = -1;
            }
            yj8Var.r0(b, view);
        } else if (i4 == 7) {
            bk8 bk8Var3 = (bk8) view;
            bk8Var3.setTag(1);
            CharSequence charSequence4 = yj8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            bk8Var3.o(charSequence, sc6.M0(2131754467, null), false);
            bk8Var3.setTag(null);
            yj8Var.r0(na9Var.b(), view);
        }
    }

    @Override
    public final void z(na9 na9Var) {
        int i = na9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((bk8) na9Var.a).getTextView();
            if (textView.isFocused()) {
                yj8 yj8Var = this.d;
                if (yj8Var.d0) {
                    qhb qhbVar = yj8Var.R;
                    if (qhbVar != null) {
                        qhbVar.f();
                    }
                    yj8Var.k0(true);
                }
                yj8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
