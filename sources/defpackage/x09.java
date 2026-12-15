package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class x09 extends mla {
    public final y09 h;

    public x09(y09 y09Var, Context context, k09 k09Var) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = y09Var;
        this.f = dlc.t0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        ezb.X(textView, cyb.F6, k09Var);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, h3f.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        fd6 fd6Var = new fd6(context, k09Var);
        this.b = fd6Var;
        ezb.X(fd6Var, cyb.A6, k09Var);
        fd6Var.setTextSize(1, 14.0f);
        ezb.G(fd6Var, cyb.D6, k09Var);
        ezb.C(fd6Var, cyb.E6, k09Var);
        fd6Var.setMovementMethod(new xl((byte) 0));
        if (hi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        fd6Var.setGravity(i3);
        if (hi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(fd6Var, h3f.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, h3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(uxb.f(cyb.xi, 8.0f));
            r9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            ezb.X(textView2, cyb.Bi, k09Var);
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
            linearLayout.addView(textView2, h3f.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final x09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        x09 x09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new ji7(x09Var, x09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = x09Var.e;
                                ProfileActivity profileActivity = x09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new thc(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final x09 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        x09 x09Var = this.b;
                        switch (b) {
                            case 0:
                                bm.f3(new ji7(x09Var, x09Var.e, (byte) 13));
                                return;
                            default:
                                int i8 = x09Var.e;
                                ProfileActivity profileActivity = x09Var.h.f;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new thc(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
