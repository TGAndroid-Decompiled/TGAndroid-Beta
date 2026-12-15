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
    public nc6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public gb9 a;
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
    public u64 y;

    public x8(int i) {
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
            ezb.h(cyb.X5, null, aVar);
            this.actionBar.setBackButtonImage(2131231246);
            ezb.l(this.actionBar, 1, cyb.p8, null);
            ezb.l(this.actionBar, 3, cyb.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 0));
        }
        v8 v8Var = new v8(this, context, (byte) 0);
        this.fragmentView = v8Var;
        ezb.h(cyb.X5, null, v8Var);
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
        int i5 = cyb.A6;
        ezb.X(textView, i5, null);
        this.e.setGravity(1);
        this.e.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b = this.w;
        if (b == 3) {
            i5 = cyb.xi;
        }
        ezb.X(textView2, i5, null);
        this.d.setGravity(1);
        float f5 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        ezb.X(textView3, cyb.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(bm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b != 6 && b != 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        }
        viewGroup.addView(this.f);
        int i6 = 2;
        int i7 = 5;
        if (b == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(bm.M(f2), 0, bm.M(f2), 0);
            LinearLayout linearLayout2 = this.h;
            if (hi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout2.setGravity(i);
            viewGroup.addView(this.h);
            int i8 = 0;
            while (i8 < i4) {
                LinearLayout i9 = ps9.i(context, 0);
                LinearLayout linearLayout3 = this.h;
                if (i8 != i6) {
                    f4 = 7.0f;
                } else {
                    f4 = 0.0f;
                }
                linearLayout3.addView(i9, h3f.k(0.0f, 0.0f, 0.0f, f4, -2, -2));
                int i10 = i8 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i10] = textView4;
                int i11 = cyb.A6;
                ezb.X(textView4, i11, null);
                TextView textView5 = textViewArr[i10];
                if (hi6.a0) {
                    i2 = i7;
                } else {
                    i2 = 3;
                }
                textView5.setGravity(i2);
                textViewArr[i10].setTextSize(1, f5);
                TextView textView6 = textViewArr[i10];
                if (hi6.a0) {
                    str = ".%d";
                } else {
                    str = "%d.";
                }
                int i12 = i8 + 1;
                textView6.setText(String.format(str, Integer.valueOf(i12)));
                textViewArr[i10].setTypeface(bm.o());
                int i13 = i10 + 1;
                TextView textView7 = new TextView(context);
                textViewArr[i13] = textView7;
                ezb.X(textView7, i11, null);
                TextView textView8 = textViewArr[i13];
                if (hi6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView8.setGravity(i3);
                textViewArr[i13].setTextSize(1, f5);
                if (i8 == 0) {
                    ezb.G(textViewArr[i13], cyb.D6, null);
                    ezb.C(textViewArr[i13], cyb.E6, null);
                    String M0 = hi6.M0(2131753878, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i13].setMovementMethod(new xl((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new kic(hi6.M0(2131753879, null), (vwb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i13].setText(spannableStringBuilder);
                } else if (i8 == 1) {
                    textViewArr[i13].setText(hi6.M0(2131753877, null));
                } else {
                    textViewArr[i13].setText(hi6.M0(2131753876, null));
                }
                if (hi6.a0) {
                    i9.setGravity(5);
                    i9.addView(textViewArr[i13], h3f.l(1.0f, 0, -2));
                    i9.addView(textViewArr[i10], h3f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    i9.addView(textViewArr[i10], h3f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    i9.addView(textViewArr[i13], h3f.o(-2, -2));
                }
                i8 = i12;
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
        ezb.X(textView9, cyb.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(bm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(bm.M(f), 0, bm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        r9f.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.c.setGravity(17);
        ezb.X(this.c, cyb.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        w8 w8Var2 = this.c;
        int M = bm.M(f2);
        int i14 = cyb.zi;
        int v0 = cyb.v0(null, i14, false);
        ezb.R(w8Var2, cyb.g0(M, M, M, M, 0, v0, v0), null, ezb.M(i14), null);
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
                                            nc6 nc6Var = x8Var.E;
                                            if (nc6Var != null) {
                                                bm.f3(nc6Var);
                                                x8Var.E = null;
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
                                        zb1.k0(x8Var.getParentActivity(), 1, new akd(x8Var));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.S = hi6.M0(2131746929, null);
                                alertDialog$Builder.a.U = hi6.M0(2131746931, null);
                                alertDialog$Builder.j(hi6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                return;
                            }
                            x8Var.presentFragment(new sj1(d37.j(0, "step")), true);
                            return;
                        }
                        return;
                    case 1:
                        if (!x8Var.a.getAnimatedDrawable().l0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            return;
                        }
                        return;
                    case 2:
                        if (!x8Var.a.getAnimatedDrawable().l0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            return;
                        }
                        return;
                    default:
                        ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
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
                                                            nc6 nc6Var = x8Var.E;
                                                            if (nc6Var != null) {
                                                                bm.f3(nc6Var);
                                                                x8Var.E = null;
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
                                                        zb1.k0(x8Var.getParentActivity(), 1, new akd(x8Var));
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                                alertDialog$Builder.a.S = hi6.M0(2131746929, null);
                                                alertDialog$Builder.a.U = hi6.M0(2131746931, null);
                                                alertDialog$Builder.j(hi6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                                x8Var.showDialog(alertDialog$Builder.a);
                                                return;
                                            }
                                            x8Var.presentFragment(new sj1(d37.j(0, "step")), true);
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (!x8Var.a.getAnimatedDrawable().l0) {
                                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                                            x8Var.a.d();
                                            return;
                                        }
                                        return;
                                    case 2:
                                        if (!x8Var.a.getAnimatedDrawable().l0) {
                                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                                            x8Var.a.d();
                                            return;
                                        }
                                        return;
                                    default:
                                        ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                                        return;
                                }
                            }
                        });
                        this.e.setText(hi6.M0(2131747299, null));
                        this.f.setText(hi6.M0(2131752517, null));
                        this.c.setText(hi6.M0(2131751114, null));
                        this.a.d();
                        this.x = true;
                    }
                } else {
                    int[] iArr = new int[8];
                    this.s = iArr;
                    this.a.f(2131624172, 334, 334, iArr);
                    this.a.setScaleType(ImageView.ScaleType.CENTER);
                    this.e.setText(hi6.M0(2131753880, null));
                    this.c.setText(hi6.M0(2131753871, null));
                    this.a.d();
                }
            } else {
                this.d.setVisibility(0);
                this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.a.f(2131624316, 200, 200, null);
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
                                                    nc6 nc6Var = x8Var.E;
                                                    if (nc6Var != null) {
                                                        bm.f3(nc6Var);
                                                        x8Var.E = null;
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
                                                zb1.k0(x8Var.getParentActivity(), 1, new akd(x8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                        alertDialog$Builder.a.S = hi6.M0(2131746929, null);
                                        alertDialog$Builder.a.U = hi6.M0(2131746931, null);
                                        alertDialog$Builder.j(hi6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                        x8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    x8Var.presentFragment(new sj1(d37.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!x8Var.a.getAnimatedDrawable().l0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!x8Var.a.getAnimatedDrawable().l0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                dlc userConfig = getUserConfig();
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
                if (X1 == null) {
                    X1 = userConfig.f();
                }
                if (X1 != null) {
                    this.d.setText(hi6.a0("PhoneNumberKeepButton", null, 2131746926, j4c.k(new StringBuilder("+"), X1.phone, vf8.g())));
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
                                                    nc6 nc6Var = x8Var.E;
                                                    if (nc6Var != null) {
                                                        bm.f3(nc6Var);
                                                        x8Var.E = null;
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
                                                zb1.k0(x8Var.getParentActivity(), 1, new akd(x8Var));
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                        alertDialog$Builder.a.S = hi6.M0(2131746929, null);
                                        alertDialog$Builder.a.U = hi6.M0(2131746931, null);
                                        alertDialog$Builder.j(hi6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                        x8Var.showDialog(alertDialog$Builder.a);
                                        return;
                                    }
                                    x8Var.presentFragment(new sj1(d37.j(0, "step")), true);
                                    return;
                                }
                                return;
                            case 1:
                                if (!x8Var.a.getAnimatedDrawable().l0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            case 2:
                                if (!x8Var.a.getAnimatedDrawable().l0) {
                                    x8Var.a.getAnimatedDrawable().J(0, false, false);
                                    x8Var.a.d();
                                    return;
                                }
                                return;
                            default:
                                ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                                return;
                        }
                    }
                });
                this.e.setText(hi6.M0(2131746930, null));
                this.f.setText(bm.V2(hi6.M0(2131746927, null)));
                this.c.setText(hi6.M0(2131746930, null));
                this.a.d();
                this.x = true;
            }
        } else {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(2131623973, 200, 200, null);
            this.e.setText(hi6.M0(2131752437, null));
            this.f.setText(hi6.M0(2131752438, null));
            this.c.setText(hi6.M0(2131752439, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(bm.M(34.0f), bm.M(8.0f), bm.M(34.0f), bm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        f0();
        return this.fragmentView;
    }

    public final void f0() {
        int i = cyb.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(cyb.yi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(cyb.v0(null, cyb.Bi, false));
        int v0 = cyb.v0(null, cyb.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = bm.M(24.0f);
            w8Var.setBackground(cyb.g0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.G) {
            cyb.F1(this.c.getBackground(), v0, true);
        }
        this.G = v0;
        int[] iArr2 = this.s;
        if (iArr2 != null && this.a != null) {
            iArr2[0] = 3355443;
            iArr2[1] = cyb.v0(null, cyb.A6, false);
            int[] iArr3 = this.s;
            iArr3[2] = 16777215;
            int i2 = cyb.X5;
            iArr3[3] = cyb.v0(null, i2, false);
            int[] iArr4 = this.s;
            iArr4[4] = 5285866;
            iArr4[5] = cyb.v0(null, i, false);
            int[] iArr5 = this.s;
            iArr5[6] = 2170912;
            iArr5[7] = cyb.v0(null, i2, false);
            gb9 gb9Var = this.a;
            int[] iArr6 = this.s;
            db9 db9Var = gb9Var.b;
            if (db9Var != null) {
                db9Var.n = iArr6;
                db9Var.C();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = cyb.A6;
        arrayList.add(new gzb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.D6));
        arrayList.add(new gzb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(cyb.v0(null, cyb.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                zb1.k0(getParentActivity(), 1, new akd(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.V2(hi6.M0(2131746145, null));
            alertDialog$Builder.j(hi6.M0(2131746942, null), new r8(this, (byte) 0));
            alertDialog$Builder.g(hi6.M0(2131751731, null), null);
            int i2 = cyb.F5;
            alertDialog$Builder.l(2131624120, 72, cyb.v0(null, i2, false), null);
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
