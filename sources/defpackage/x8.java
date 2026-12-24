package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
public final class x8 extends e {
    public dj6 H;
    public final int[] I;
    public int J;
    public boolean K;
    public yj9 a;
    public GradientDrawable b;
    public w8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public x44 y;

    public x8(int i) {
        super(null);
        this.n = new TextView[6];
        this.I = new int[2];
        this.w = i;
    }

    @Override
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        int i2;
        String str;
        int i3;
        a aVar = this.actionBar;
        int i4 = 3;
        if (aVar != null) {
            n9c.h(l8c.X5, null, aVar);
            this.actionBar.setBackButtonImage(2131231249);
            n9c.l(this.actionBar, 1, l8c.p8, null);
            n9c.l(this.actionBar, 3, l8c.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 0));
        }
        v8 v8Var = new v8(this, context, (byte) 0);
        this.fragmentView = v8Var;
        n9c.h(l8c.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        ?? imageView = new ImageView(context);
        this.a = imageView;
        viewGroup.addView(imageView);
        TextView textView = new TextView(context);
        this.e = textView;
        int i5 = l8c.A6;
        n9c.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = l8c.xi;
        }
        n9c.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        n9c.X(textView3, l8c.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(cn.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cn.M(48.0f), 0, cn.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(cn.M(f2), 0, cn.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout j = dg9.j(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(j, mgf.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i9 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i9] = textView4;
                int i10 = l8c.A6;
                n9c.X(textView4, i10, null);
                TextView textView5 = textViewArr[i9];
                if (xo6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i9].setTextSize(1, f5);
                TextView textView6 = textViewArr[i9];
                if (xo6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i11 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i11)));
                textViewArr[i9].setTypeface(cn.o());
                int i12 = i9 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i12] = textView7;
                n9c.X(textView7, i10, null);
                TextView textView8 = textViewArr[i12];
                if (xo6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i12].setTextSize(1, f5);
                if (i8 == 0) {
                    n9c.G(textViewArr[i12], l8c.D6, null);
                    n9c.C(textViewArr[i12], l8c.E6, null);
                    String M0 = xo6.M0(2131753846, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i12].setMovementMethod(new ym((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new ltc(xo6.M0(2131753847, null), (c7c) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i12].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i12].setText(xo6.M0(2131753845, null));
                } else {
                    textViewArr[i12].setText(xo6.M0(2131753844, null));
                }
                if (xo6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i12], mgf.l(1.0f, 0, -2));
                    j.addView(textViewArr[i9], mgf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i9], mgf.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i12], mgf.o(-2, -2));
                }
                i8 = i11;
                i4 = 3;
                f5 = 15.0f;
                i6 = 2;
                i7 = 5;
            }
            this.f.setVisibility(8);
        } else {
            f3 = 2.0f;
        }
        TextView textView9 = new TextView(context);
        this.r = textView9;
        n9c.X(textView9, l8c.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(cn.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(cn.M(f), 0, cn.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        anf.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.c.setGravity(17);
        n9c.X(this.c, l8c.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cn.o());
        w8 w8Var2 = this.c;
        int M = cn.M(f2);
        int i13 = l8c.zi;
        int v0 = l8c.v0(null, i13, false);
        n9c.R(w8Var2, l8c.h0(M, M, M, M, 0, v0, v0), null, n9c.M(i13), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final x8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                x8 x8Var = this.b;
                switch (b2) {
                    case 0:
                        if (x8Var.getParentActivity() != null) {
                            byte b3 = x8Var.w;
                            if (b3 != 0) {
                                if (b3 != 3) {
                                    if (b3 != 5) {
                                        if (b3 == 6) {
                                            x8Var.presentFragment(new PasscodeActivity(1), true);
                                            dj6 dj6Var = x8Var.H;
                                            if (dj6Var != null) {
                                                cn.g3(dj6Var);
                                                x8Var.H = null;
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            return;
                                        }
                                        pd1.q0(x8Var.getParentActivity(), 1, new fxd(x8Var, (byte) 3));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.V = xo6.M0(2131746849, null);
                                alertDialog$Builder.a.X = xo6.M0(2131746851, null);
                                alertDialog$Builder.j(xo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            x8Var.presentFragment(new ll1(dg9.i(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                        return;
                }
            }
        });
        if (b != 0) {
            if (b != 3) {
                if (b != 5) {
                    if (b == 6) {
                        this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.a.f(2131624337, 200, 200, null);
                        this.a.setFocusable(false);
                        this.a.setOnClickListener(new View.OnClickListener(this) {
                            public final x8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                x8 x8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        if (x8Var.getParentActivity() != null) {
                                            byte b3 = x8Var.w;
                                            if (b3 != 0) {
                                                if (b3 != 3) {
                                                    if (b3 != 5) {
                                                        if (b3 == 6) {
                                                            x8Var.presentFragment(new PasscodeActivity(1), true);
                                                            dj6 dj6Var = x8Var.H;
                                                            if (dj6Var != null) {
                                                                cn.g3(dj6Var);
                                                                x8Var.H = null;
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    } else if (x8Var.getParentActivity() != null) {
                                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                            return;
                                                        }
                                                        pd1.q0(x8Var.getParentActivity(), 1, new fxd(x8Var, (byte) 3));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                                alertDialog$Builder.a.V = xo6.M0(2131746849, null);
                                                alertDialog$Builder.a.X = xo6.M0(2131746851, null);
                                                alertDialog$Builder.j(xo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                                x8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            x8Var.presentFragment(new ll1(dg9.i(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!x8Var.a.getAnimatedDrawable().m0) {
                                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                                            x8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!x8Var.a.getAnimatedDrawable().m0) {
                                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                                            x8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(xo6.M0(2131747219, null));
                        this.f.setText(xo6.M0(2131752485, null));
                        this.c.setText(xo6.M0(2131751078, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624189, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(xo6.M0(2131753848, null));
                    this.c.setText(xo6.M0(2131753839, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624330, 200, 200, null);
                this.a.setOnClickListener(new View.OnClickListener(this) {
                    public final x8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        x8 x8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (x8Var.getParentActivity() != null) {
                                    byte b3 = x8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                                    dj6 dj6Var = x8Var.H;
                                                    if (dj6Var != null) {
                                                        cn.g3(dj6Var);
                                                        x8Var.H = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (x8Var.getParentActivity() != null) {
                                                if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                pd1.q0(x8Var.getParentActivity(), 1, new fxd(x8Var, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                        alertDialog$Builder.a.V = xo6.M0(2131746849, null);
                                        alertDialog$Builder.a.X = xo6.M0(2131746851, null);
                                        alertDialog$Builder.j(xo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        x8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    x8Var.presentFragment(new ll1(dg9.i(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!x8Var.a.getAnimatedDrawable().m0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!x8Var.a.getAnimatedDrawable().m0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                                return;
                        }
                    }
                });
                hwc userConfig = getUserConfig();
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(userConfig.n));
                if (a2 == null) {
                    a2 = userConfig.f();
                }
                if (a2 != null) {
                    this.d.setText(xo6.a0("PhoneNumberKeepButton", null, 2131746846, xyb.j(new StringBuilder("+"), a2.phone, ao8.g())));
                }
                this.d.setOnClickListener(new View.OnClickListener(this) {
                    public final x8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        x8 x8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (x8Var.getParentActivity() != null) {
                                    byte b3 = x8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                                    dj6 dj6Var = x8Var.H;
                                                    if (dj6Var != null) {
                                                        cn.g3(dj6Var);
                                                        x8Var.H = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (x8Var.getParentActivity() != null) {
                                                if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                pd1.q0(x8Var.getParentActivity(), 1, new fxd(x8Var, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                        alertDialog$Builder.a.V = xo6.M0(2131746849, null);
                                        alertDialog$Builder.a.X = xo6.M0(2131746851, null);
                                        alertDialog$Builder.j(xo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        x8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    x8Var.presentFragment(new ll1(dg9.i(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!x8Var.a.getAnimatedDrawable().m0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!x8Var.a.getAnimatedDrawable().m0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(xo6.M0(2131746850, null));
                this.f.setText(cn.W2(xo6.M0(2131746847, null)));
                this.c.setText(xo6.M0(2131746850, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(xo6.M0(2131752405, null));
            this.f.setText(xo6.M0(2131752406, null));
            this.c.setText(xo6.M0(2131752407, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(cn.M(34.0f), cn.M(8.0f), cn.M(34.0f), cn.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = l8c.A6;
        arrayList.add(new p9c(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.D6));
        arrayList.add(new p9c(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (or2.h(l8c.v0(null, l8c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void l0() {
        int i = l8c.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(l8c.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(l8c.v0(null, l8c.Bi, false));
        int v0 = l8c.v0(null, l8c.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = cn.M(24.0f);
            w8Var.setBackground(l8c.h0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            l8c.G1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = l8c.v0(null, l8c.A6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = l8c.X5;
            iArr3[3] = l8c.v0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = l8c.v0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = l8c.v0(null, i2, false);
            yj9 yj9Var = this.a;
            int[] iArr6 = this.s;
            vj9 vj9Var = yj9Var.b;
            if (vj9Var != null) {
                vj9Var.n = iArr6;
                vj9Var.C();
            }
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                pd1.q0(getParentActivity(), 1, new fxd(this, (byte) 3));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
            alertDialog$Builder.j(xo6.M0(2131746862, null), new r8(this, (byte) 0));
            alertDialog$Builder.g(xo6.M0(2131751695, null), null);
            int i2 = l8c.F5;
            alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        l0();
    }
}
