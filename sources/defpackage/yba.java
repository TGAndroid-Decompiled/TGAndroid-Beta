package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yba extends vy0 {
    public final r18 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final io k1;
    public final l61 l1;
    public final io m1;
    public final gtb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final hk q1;
    public final hk r1;
    public final hk s1;
    public final hk t1;
    public hk u1;
    public int v1;

    public yba(Context context, ewb ewbVar, int i, hk hkVar, yn9 yn9Var) {
        super(1, ewbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        fs fsVar = li7.s1(i).n4;
        long max = Math.max(fsVar.q.f(), 10000000L);
        ik ikVar = ik.b;
        this.s1 = hk.j(max, ikVar);
        this.t1 = hk.j(fsVar.r.f(), ikVar);
        ik ikVar2 = ik.a;
        this.q1 = hk.h(fsVar.o.f(), ikVar2);
        this.r1 = hk.h(fsVar.p.f(), ikVar2);
        H(jwb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = gp9.j(context, 0);
        linearLayout.addView(j, b1f.t(-1, 56, 55, 0, 0, 0, 0));
        io ioVar = new io(context, false, false, false);
        this.k1 = ioVar;
        int i2 = jwb.G6;
        hxb.U(ioVar, i2, null);
        ioVar.setTextSize(am.M(20.0f));
        ioVar.setGravity(8388627);
        ioVar.setTypeface(am.o());
        j.addView(ioVar, b1f.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, b1f.l(1.0f, -1, -2));
        r18 r18Var = new r18(context, null);
        this.h1 = r18Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(am.M(42.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        hxb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        r18Var.setLeftPadding(am.M(28.0f));
        r18Var.e(editTextBoldCursor);
        if (hkVar != null && !hkVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        r18Var.b(1.0f, f, false);
        r18Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 18));
        r18Var.addView(editTextBoldCursor, b1f.e(-1, -2, 48));
        linearLayout2.addView(r18Var, b1f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232786);
        r18Var.addView(imageView, b1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231966);
        r18Var.addView(imageView2, b1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        io ioVar2 = new io(context, false, false, false);
        this.m1 = ioVar2;
        int i3 = jwb.y6;
        hxb.U(ioVar2, i3, null);
        ioVar2.setTextSize(am.M(13.0f));
        ioVar2.setGravity(5);
        r18Var.addView(ioVar2, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        hxb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, b1f.t(-1, -2, 55, 33, 4, 33, 0));
        gtb gtbVar = new gtb(context);
        this.n1 = gtbVar;
        gtbVar.c.setLayoutParams(b1f.d(20, 20.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        gtbVar.b(jh6.M0(2131745783, null), jh6.M0(2131745784, null), true, false);
        gtbVar.setOnClickListener(new mt8(this, (byte) 27));
        linearLayout2.addView(gtbVar, b1f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, b1f.r(-1, -2, 80));
        l61 i4 = gwb.i(24, ewbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new gx8(this, yn9Var, (byte) 13));
        i4.i(jh6.M0(2131745807, null), false, true);
        linearLayout3.addView(i4, b1f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (hkVar != null) {
            z0(hk.j(hkVar.b, hkVar.a), !hkVar.l(), true, false);
        } else {
            z0(hk.j(0L, ikVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 15));
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new mw9(this, (byte) 25), 50L);
    }

    public final hk y0() {
        if (this.u1.a == ik.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(hk hkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        hk hkVar2;
        boolean z7;
        float f;
        float f2;
        double d;
        boolean z8;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        hk hkVar3;
        ik ikVar = ik.b;
        ik ikVar2 = ik.a;
        hk hkVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (hkVar != null) {
            this.u1 = hkVar;
        } else {
            this.u1 = hk.j(0L, hkVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        hk hkVar5 = this.u1;
        if (j < hkVar5.b) {
            this.v1 |= 4;
        }
        if (!hkVar5.l()) {
            hk hkVar6 = this.u1;
            if (hkVar6.a == ikVar) {
                hkVar3 = this.s1;
            } else {
                hkVar3 = this.q1;
            }
            if (hkVar3.b > hkVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && hkVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && hkVar4.b == this.u1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i3 == this.v1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            r18 r18Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            r18Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            io ioVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            ik ikVar3 = this.u1.a;
            if (ikVar3 == ikVar2) {
                ioVar.c(jh6.M0(2131745778, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (ikVar3 == ikVar) {
                ioVar.c(jh6.M0(2131745777, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            mi2 mi2Var = this.n1.c;
            if (this.u1.a == ikVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            mi2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == ikVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == ikVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == ikVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == ikVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == ikVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == ikVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == ikVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == ikVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                imageView.setAlpha(f4);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            r18 r18Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                r18Var2.setText(jh6.a0(null, null, 2131745780, objArr));
            } else {
                int i5 = i4 & 2;
                hk hkVar7 = this.u1;
                if (i5 != 0) {
                    if (hkVar7.a == ikVar) {
                        hkVar2 = this.s1;
                    } else {
                        hkVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = hkVar2.g();
                    r18Var2.setText(jh6.a0(null, null, 2131745779, objArr2));
                } else {
                    if (hkVar7.a == ikVar2) {
                        i2 = 2131745782;
                    } else {
                        i2 = 2131745781;
                    }
                    r18Var2.setText(jh6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            l61 l61Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (l61Var.e0 != z7) {
                l61Var.setEnabled(z7);
                l61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = l61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    zr8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    l61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            fs fsVar = li7.s1(this.a).n4;
            hk hkVar8 = this.u1;
            ik ikVar4 = hkVar8.a;
            if (ikVar4 == ikVar2) {
                this.j1.setText(am.V2(jh6.G((int) hk.j((hkVar8.b * fsVar.m.f()) / 1000, hkVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ikVar4 == ikVar) {
                this.j1.setText(am.V2(jh6.a0(null, null, 2131745787, hk.j((hkVar8.b * fsVar.n.f()) / 1000, hkVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ik ikVar5 = this.u1.a;
            int i6 = this.a;
            if (ikVar5 == ikVar) {
                d = li7.s1(i6).n4.k.i;
            } else {
                d = li7.s1(i6).n4.C3.i * 1.0E-5d;
            }
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
