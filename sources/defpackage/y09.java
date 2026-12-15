package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class y09 extends nla {
    public final z09 h;

    public y09(z09 z09Var, Context context, l09 l09Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = z09Var;
        this.f = glc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        gzb.X(textView, eyb.F6, l09Var);
        if (ii6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, j3f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        gd6 gd6Var = new gd6(context, l09Var);
        this.b = gd6Var;
        gzb.X(gd6Var, eyb.A6, l09Var);
        gd6Var.setTextSize(1, 14.0f);
        gzb.G(gd6Var, eyb.D6, l09Var);
        gzb.C(gd6Var, eyb.E6, l09Var);
        gd6Var.setMovementMethod(new xl((byte) 0));
        if (ii6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        gd6Var.setGravity(i3);
        if (ii6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(gd6Var, j3f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, j3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(wxb.f(eyb.xi, 8.0f));
            t9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            gzb.X(textView2, eyb.Bi, l09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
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
            linearLayout.addView(textView2, j3f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final y09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        y09 y09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new ki7(y09Var, y09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = y09Var.e;
                                ProfileActivity profileActivity = y09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new vhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final y09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        y09 y09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new ki7(y09Var, y09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = y09Var.e;
                                ProfileActivity profileActivity = y09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new vhc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
