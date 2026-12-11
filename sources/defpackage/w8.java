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
public final class w8 extends e {
    public pb6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public ca9 a;
    public GradientDrawable b;
    public v8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public e64 y;

    public w8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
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
            hxb.h(jwb.d6, null, aVar);
            this.actionBar.setBackButtonImage(2131231246);
            hxb.l(this.actionBar, 1, jwb.v8, null);
            hxb.l(this.actionBar, 3, jwb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 0));
        }
        u8 u8Var = new u8(this, context, (byte) 0);
        this.fragmentView = u8Var;
        hxb.h(jwb.d6, null, u8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new r8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        ?? imageView = new ImageView(context);
        this.a = imageView;
        viewGroup.addView(imageView);
        TextView textView = new TextView(context);
        this.e = textView;
        int i5 = jwb.G6;
        hxb.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(am.M(32.0f), 0, am.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = jwb.Di;
        }
        hxb.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(am.M(32.0f), 0, am.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        hxb.X(textView3, jwb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(am.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(am.M(32.0f), 0, am.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(am.M(48.0f), 0, am.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(am.M(f2), 0, am.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout j = gp9.j(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(j, b1f.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i9 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i9] = textView4;
                int i10 = jwb.G6;
                hxb.X(textView4, i10, null);
                TextView textView5 = textViewArr[i9];
                if (jh6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i9].setTextSize(1, f5);
                TextView textView6 = textViewArr[i9];
                if (jh6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i11 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i11)));
                textViewArr[i9].setTypeface(am.o());
                int i12 = i9 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i12] = textView7;
                hxb.X(textView7, i10, null);
                TextView textView8 = textViewArr[i12];
                if (jh6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i12].setTextSize(1, f5);
                if (i8 == 0) {
                    hxb.G(textViewArr[i12], jwb.J6, null);
                    hxb.C(textViewArr[i12], jwb.K6, null);
                    String M0 = jh6.M0(2131753878, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i12].setMovementMethod(new wl((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new kgc(jh6.M0(2131753879, null), (bvb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i12].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i12].setText(jh6.M0(2131753877, null));
                } else {
                    textViewArr[i12].setText(jh6.M0(2131753876, null));
                }
                if (jh6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i12], b1f.l(1.0f, 0, -2));
                    j.addView(textViewArr[i9], b1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i9], b1f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i12], b1f.o(-2, -2));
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
        hxb.X(textView9, jwb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(am.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(am.M(f), 0, am.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.c = v8Var;
        n7f.b(v8Var, 0.02f, 1.2f);
        this.c.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        this.c.setGravity(17);
        hxb.X(this.c, jwb.Hi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(am.o());
        v8 v8Var2 = this.c;
        int M = am.M(f2);
        int i13 = jwb.Fi;
        int x0 = jwb.x0(null, i13, false);
        hxb.R(v8Var2, jwb.i0(M, M, M, M, 0, x0, x0), null, hxb.M(i13), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final w8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                w8 w8Var = this.b;
                switch (b2) {
                    case 0:
                        if (w8Var.getParentActivity() != null) {
                            byte b3 = w8Var.w;
                            if (b3 != 0) {
                                if (b3 != 3) {
                                    if (b3 != 5) {
                                        if (b3 == 6) {
                                            w8Var.presentFragment(new PasscodeActivity(1), true);
                                            pb6 pb6Var = w8Var.E;
                                            if (pb6Var != null) {
                                                am.f3(pb6Var);
                                                w8Var.E = null;
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } else if (w8Var.getParentActivity() != null) {
                                        if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            return;
                                        }
                                        wb1.k0(w8Var.getParentActivity(), 1, new xhd(w8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                alertDialog$Builder.a.S = jh6.M0(2131746945, null);
                                alertDialog$Builder.a.U = jh6.M0(2131746947, null);
                                alertDialog$Builder.j(jh6.M0(2131752527, null), new q8(w8Var, (byte) 1));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                w8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            w8Var.presentFragment(new pj1(xz6.j(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!w8Var.a.getAnimatedDrawable().l0) {
                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                            w8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!w8Var.a.getAnimatedDrawable().l0) {
                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                            w8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                        return;
                }
            }
        });
        if (b != 0) {
            if (b != 3) {
                if (b != 5) {
                    if (b == 6) {
                        this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        this.a.f(2131624323, 200, 200, null);
                        this.a.setFocusable(false);
                        this.a.setOnClickListener(new View.OnClickListener(this) {
                            public final w8 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r2;
                                w8 w8Var = this.b;
                                switch (b2) {
                                    case 0:
                                        if (w8Var.getParentActivity() != null) {
                                            byte b3 = w8Var.w;
                                            if (b3 != 0) {
                                                if (b3 != 3) {
                                                    if (b3 != 5) {
                                                        if (b3 == 6) {
                                                            w8Var.presentFragment(new PasscodeActivity(1), true);
                                                            pb6 pb6Var = w8Var.E;
                                                            if (pb6Var != null) {
                                                                am.f3(pb6Var);
                                                                w8Var.E = null;
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    } else if (w8Var.getParentActivity() != null) {
                                                        if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                            w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                            return;
                                                        }
                                                        wb1.k0(w8Var.getParentActivity(), 1, new xhd(w8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                                alertDialog$Builder.a.S = jh6.M0(2131746945, null);
                                                alertDialog$Builder.a.U = jh6.M0(2131746947, null);
                                                alertDialog$Builder.j(jh6.M0(2131752527, null), new q8(w8Var, (byte) 1));
                                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                                w8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            w8Var.presentFragment(new pj1(xz6.j(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!w8Var.a.getAnimatedDrawable().l0) {
                                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                                            w8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!w8Var.a.getAnimatedDrawable().l0) {
                                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                                            w8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(jh6.M0(2131747315, null));
                        this.f.setText(jh6.M0(2131752517, null));
                        this.c.setText(jh6.M0(2131751114, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624172, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(jh6.M0(2131753880, null));
                    this.c.setText(jh6.M0(2131753871, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624316, 200, 200, null);
                this.a.setOnClickListener(new View.OnClickListener(this) {
                    public final w8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        w8 w8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (w8Var.getParentActivity() != null) {
                                    byte b3 = w8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    w8Var.presentFragment(new PasscodeActivity(1), true);
                                                    pb6 pb6Var = w8Var.E;
                                                    if (pb6Var != null) {
                                                        am.f3(pb6Var);
                                                        w8Var.E = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (w8Var.getParentActivity() != null) {
                                                if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                wb1.k0(w8Var.getParentActivity(), 1, new xhd(w8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                        alertDialog$Builder.a.S = jh6.M0(2131746945, null);
                                        alertDialog$Builder.a.U = jh6.M0(2131746947, null);
                                        alertDialog$Builder.j(jh6.M0(2131752527, null), new q8(w8Var, (byte) 1));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        w8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    w8Var.presentFragment(new pj1(xz6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!w8Var.a.getAnimatedDrawable().l0) {
                                    w8Var.a.getAnimatedDrawable().J(0, false, false);
                                    w8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!w8Var.a.getAnimatedDrawable().l0) {
                                    w8Var.a.getAnimatedDrawable().J(0, false, false);
                                    w8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                djc userConfig = getUserConfig();
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
                if (X1 == null) {
                    X1 = userConfig.f();
                }
                if (X1 != null) {
                    this.d.setText(jh6.a0("PhoneNumberKeepButton", null, 2131746942, gwb.k(new StringBuilder("+"), X1.phone, qe8.g())));
                }
                this.d.setOnClickListener(new View.OnClickListener(this) {
                    public final w8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        w8 w8Var = this.b;
                        switch (b2) {
                            case 0:
                                if (w8Var.getParentActivity() != null) {
                                    byte b3 = w8Var.w;
                                    if (b3 != 0) {
                                        if (b3 != 3) {
                                            if (b3 != 5) {
                                                if (b3 == 6) {
                                                    w8Var.presentFragment(new PasscodeActivity(1), true);
                                                    pb6 pb6Var = w8Var.E;
                                                    if (pb6Var != null) {
                                                        am.f3(pb6Var);
                                                        w8Var.E = null;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            } else if (w8Var.getParentActivity() != null) {
                                                if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                                    w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                                    return;
                                                }
                                                wb1.k0(w8Var.getParentActivity(), 1, new xhd(w8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                        alertDialog$Builder.a.S = jh6.M0(2131746945, null);
                                        alertDialog$Builder.a.U = jh6.M0(2131746947, null);
                                        alertDialog$Builder.j(jh6.M0(2131752527, null), new q8(w8Var, (byte) 1));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        w8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    w8Var.presentFragment(new pj1(xz6.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!w8Var.a.getAnimatedDrawable().l0) {
                                    w8Var.a.getAnimatedDrawable().J(0, false, false);
                                    w8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!w8Var.a.getAnimatedDrawable().l0) {
                                    w8Var.a.getAnimatedDrawable().J(0, false, false);
                                    w8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(jh6.M0(2131746946, null));
                this.f.setText(am.V2(jh6.M0(2131746943, null)));
                this.c.setText(jh6.M0(2131746946, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(jh6.M0(2131752437, null));
            this.f.setText(jh6.M0(2131752438, null));
            this.c.setText(jh6.M0(2131752439, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(am.M(34.0f), am.M(8.0f), am.M(34.0f), am.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        f0();
        return this.fragmentView;
    }

    public final void f0() {
        int i = jwb.Di;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(jwb.Ei);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(jwb.x0(null, jwb.Hi, false));
        int x0 = jwb.x0(null, jwb.Fi, false);
        if (this.c.getBackground() == null) {
            v8 v8Var = this.c;
            int M = am.M(24.0f);
            v8Var.setBackground(jwb.i0(M, M, M, M, 0, x0, x0));
        } else if (x0 != this.G) {
            jwb.H1(this.c.getBackground(), x0, true);
        }
        this.G = x0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = jwb.x0(null, jwb.G6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = jwb.d6;
            iArr3[3] = jwb.x0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = jwb.x0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = jwb.x0(null, i2, false);
            ca9 ca9Var = this.a;
            int[] iArr6 = this.s;
            z99 z99Var = ca9Var.b;
            if (z99Var != null) {
                z99Var.n = iArr6;
                z99Var.C();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = jwb.G6;
        arrayList.add(new jxb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.J6));
        arrayList.add(new jxb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                wb1.k0(getParentActivity(), 1, new xhd(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = am.V2(jh6.M0(2131746161, null));
            alertDialog$Builder.j(jh6.M0(2131746958, null), new q8(this, (byte) 0));
            alertDialog$Builder.g(jh6.M0(2131751731, null), null);
            int i2 = jwb.L5;
            alertDialog$Builder.l(2131624120, 72, jwb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        f0();
    }
}
