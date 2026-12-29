package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class y19 extends hma {
    public final z19 h;

    public y19(z19 z19Var, Context context, ule uleVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = z19Var;
        this.f = t9f.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        eu2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        ane.X(textView, yle.F6, uleVar);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, euh.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        od6 od6Var = new od6(context, uleVar);
        this.b = od6Var;
        ane.X(od6Var, yle.A6, uleVar);
        od6Var.setTextSize(1, 14.0f);
        ane.G(od6Var, yle.D6, uleVar);
        ane.C(od6Var, yle.E6, uleVar);
        od6Var.setMovementMethod(new jm((byte) 0));
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        od6Var.setGravity(i3);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(od6Var, euh.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, euh.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(qle.f(yle.xi, 8.0f));
            u0i.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            sh4.w(textView2, yle.Bi, uleVar, 1, 14.0f);
            if (i7 == 0) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            if (i7 == 0) {
                i6 = 4;
            } else {
                i6 = 0;
            }
            linearLayout.addView(textView2, euh.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final y19 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        y19 y19Var = this.b;
                        switch (b) {
                            case 0:
                                nm.h3(new yl7(y19Var, y19Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = y19Var.e;
                                ProfileActivity profileActivity = y19Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new i6f(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final y19 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        y19 y19Var = this.b;
                        switch (b) {
                            case 0:
                                nm.h3(new yl7(y19Var, y19Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = y19Var.e;
                                ProfileActivity profileActivity = y19Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new v8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new i6f(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
