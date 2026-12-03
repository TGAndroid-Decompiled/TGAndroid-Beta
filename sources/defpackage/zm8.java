package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class zm8 extends kc9 {
    public final Context c;
    public final bn8 d;

    public zm8(bn8 bn8Var, Context context) {
        this.d = bn8Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i;
        int b = od9Var.b();
        bn8 bn8Var = this.d;
        if (b != bn8Var.j0 && b != bn8Var.v0 && b != bn8Var.w0) {
            if (bn8Var.J && b >= (i = bn8Var.o0) && b < bn8Var.E + i) {
                if (b - i < bn8Var.y) {
                    return false;
                }
            } else if (b != bn8Var.p0 && b != bn8Var.s0 && b != bn8Var.t0 && (bn8Var.O != 0 || b != bn8Var.u0)) {
                return false;
            }
            return true;
        }
        return !bn8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        bn8 bn8Var = this.d;
        if (i != bn8Var.i0 && i != bn8Var.n0 && i != bn8Var.r0) {
            if (i == bn8Var.m0) {
                return 1;
            }
            if (i != bn8Var.q0 && i != bn8Var.x0 && i != bn8Var.l0) {
                if (i == bn8Var.p0) {
                    return 3;
                }
                if (i == bn8Var.j0) {
                    return 4;
                }
                if (i == bn8Var.k0) {
                    return 7;
                }
                if (i != bn8Var.s0 && i != bn8Var.t0 && i != bn8Var.u0 && i != bn8Var.v0 && i != bn8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        bn8 bn8Var = this.d;
        byte b = bn8Var.O;
        boolean z = bn8Var.e0;
        int i6 = od9Var.f;
        View view = od9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        pqb pqbVar = (pqb) view;
                        pqbVar.g(-1, wtb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232579);
                        Drawable drawable2 = context.getResources().getDrawable(2131232580);
                        int i7 = wtb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        uub.x(pqbVar, drawable, i7, null, mode);
                        uub.x(pqbVar, drawable2, wtb.k7, null, mode);
                        po2 po2Var = new po2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743707;
                        } else {
                            i5 = 2131754464;
                        }
                        pqbVar.p(of6.M0(i5, null), po2Var, false);
                        return;
                    }
                    return;
                }
                frb frbVar = (frb) view;
                frbVar.setFixedSize(0);
                uub.Z(frbVar, context, 2131231236, wtb.b7);
                if (i == bn8Var.l0) {
                    frbVar.setText(of6.M0(2131754465, null));
                    return;
                } else if (i == bn8Var.x0) {
                    frbVar.setFixedSize(12);
                    frbVar.setText(null);
                    return;
                } else {
                    int i8 = bn8Var.n - bn8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743747;
                        } else {
                            i4 = 2131754462;
                        }
                        frbVar.setText(of6.M0(i4, null));
                        return;
                    } else if (z) {
                        frbVar.setText(of6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        frbVar.setText(of6.a0("AddAnOptionInfo", null, 2131754463, of6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            tqb tqbVar = (tqb) view;
            tqbVar.setEnabled(!bn8Var.J);
            Switch checkBox = tqbVar.getCheckBox();
            if (!bn8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == bn8Var.v0) {
                tqbVar.f(of6.M0(2131743732, null), bn8Var.I, true);
                tqbVar.e(null, true);
                return;
            } else if (i == bn8Var.w0) {
                tqbVar.f(of6.M0(2131743731, null), bn8Var.K, false);
                tqbVar.e(null, true);
                return;
            } else if (i == bn8Var.s0) {
                String M0 = of6.M0(2131746892, null);
                boolean z4 = bn8Var.H;
                if (bn8Var.t0 != -1 || bn8Var.u0 != -1) {
                    z3 = true;
                }
                tqbVar.f(M0, z4, z3);
                tqbVar.e(null, true);
                return;
            } else if (i == bn8Var.t0) {
                String M02 = of6.M0(2131746880, null);
                boolean z5 = bn8Var.L;
                if (bn8Var.u0 != -1) {
                    z3 = true;
                }
                tqbVar.f(M02, z5, z3);
                tqbVar.e(null, true);
                return;
            } else if (i == bn8Var.u0) {
                tqbVar.f(of6.M0(2131746878, null), bn8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                tqbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        fj5 fj5Var = (fj5) view;
        if (i == bn8Var.i0) {
            if (z) {
                if (bn8Var.A0 != null) {
                    i3 = 2131743713;
                } else {
                    i3 = 2131743693;
                }
            } else {
                i3 = 2131746879;
            }
            fj5Var.setText(of6.M0(i3, null));
        } else if (i == bn8Var.n0) {
            if (b == 1) {
                fj5Var.setText(of6.M0(2131746161, null));
                return;
            }
            if (z) {
                i2 = 2131743711;
            } else {
                i2 = 2131754231;
            }
            fj5Var.setText(of6.M0(i2, null));
        } else if (i == bn8Var.r0) {
            fj5Var.setText(of6.M0(2131745210, null));
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        ym8 ym8Var;
        bn8 bn8Var = this.d;
        boolean z = bn8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    ym8 ym8Var2 = new ym8(this, context, z ? 1 : 0, new nv7(bn8Var, (byte) 20));
                                    uub.h(wtb.d6, null, ym8Var2);
                                    ym8Var2.c(new pz(this, ym8Var2, (byte) 9));
                                    ym8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = ym8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new pf(this, ym8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(ym8Var2, (byte) 5));
                                    ym8Var = ym8Var2;
                                } else {
                                    xm8 xm8Var = new xm8(this, context, z ? 1 : 0);
                                    xm8Var.e();
                                    uub.h(wtb.d6, null, xm8Var);
                                    xm8Var.c(new pz(this, xm8Var, (byte) 8));
                                    ym8Var = xm8Var;
                                }
                            } else {
                                View tqbVar = new tqb(context);
                                uub.h(wtb.d6, null, tqbVar);
                                ym8Var = tqbVar;
                            }
                        } else {
                            wm8 wm8Var = new wm8(this, context, z ? 1 : 0);
                            wm8Var.e();
                            uub.h(wtb.d6, null, wm8Var);
                            wm8Var.c(new pz(this, wm8Var, (byte) 7));
                            ym8Var = wm8Var;
                        }
                    } else {
                        View pqbVar = new pqb(context);
                        uub.h(wtb.d6, null, pqbVar);
                        ym8Var = pqbVar;
                    }
                } else {
                    ym8Var = new frb(context);
                }
            } else {
                ym8Var = new eia(context, (cn9) null);
            }
        } else {
            View fj5Var = new fj5(this.c, wtb.L6, 21, 15, false, null);
            uub.h(wtb.d6, null, fj5Var);
            ym8Var = fj5Var;
        }
        return my6.h(ym8Var, ym8Var, -1, -2);
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        bn8 bn8Var = this.d;
        boolean z2 = bn8Var.e0;
        int i4 = od9Var.f;
        View view = od9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            en8 en8Var = (en8) view;
            en8Var.setTag(1);
            oz ozVar = en8Var.d;
            CharSequence charSequence2 = bn8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743692;
            } else {
                i3 = 2131746162;
            }
            en8Var.o(charSequence, of6.M0(i3, null), false);
            en8Var.setTag(null);
            en8Var.setEnabled(!bn8Var.J);
            ozVar.setEnabled(!bn8Var.J);
            int i5 = wtb.G6;
            if (!bn8Var.J) {
                f = 1.0f;
            }
            uub.Y(ozVar, uub.K(f, i5), bn8Var.getResourceProvider());
            bn8Var.t0(od9Var.b(), view);
        } else if (i4 == 5) {
            int b = od9Var.b();
            en8 en8Var2 = (en8) view;
            en8Var2.setTag(1);
            oz ozVar2 = en8Var2.d;
            int i6 = b - bn8Var.o0;
            if (bn8Var.J && i6 < bn8Var.y) {
                z = false;
            } else {
                z = true;
            }
            ozVar2.setEnabled(z);
            int i7 = wtb.G6;
            if (z) {
                f = 1.0f;
            }
            uub.Y(ozVar2, uub.K(f, i7), bn8Var.getResourceProvider());
            CharSequence charSequence3 = bn8Var.w[i6];
            if (z2) {
                i = 2131743694;
            } else {
                i = 2131747488;
            }
            en8Var2.o(charSequence3, of6.M0(i, null), true);
            en8Var2.setTag(null);
            ImageView imageView = en8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = en8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!bn8Var.g0 && bn8Var.h0 == b) {
                EditTextBoldCursor textView = en8Var2.getTextView();
                textView.requestFocus();
                ol.F3(textView);
                bn8Var.g0 = false;
                bn8Var.h0 = -1;
            }
            bn8Var.t0(b, view);
        } else if (i4 == 7) {
            en8 en8Var3 = (en8) view;
            en8Var3.setTag(1);
            CharSequence charSequence4 = bn8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            en8Var3.o(charSequence, of6.M0(2131754467, null), false);
            en8Var3.setTag(null);
            bn8Var.t0(od9Var.b(), view);
        }
    }

    @Override
    public final void z(od9 od9Var) {
        int i = od9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((en8) od9Var.a).getTextView();
            if (textView.isFocused()) {
                bn8 bn8Var = this.d;
                if (bn8Var.d0) {
                    vkb vkbVar = bn8Var.R;
                    if (vkbVar != null) {
                        vkbVar.f();
                    }
                    bn8Var.m0(true);
                }
                bn8Var.c0 = null;
                textView.clearFocus();
                ol.u1(textView);
            }
        }
    }
}
