package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public final class vw8 extends wfa {
    public final ww8 h;

    public vw8(ww8 ww8Var, Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.h = ww8Var;
        this.f = zhf.w0;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        os2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        bwe.X(textView, ave.F6, wueVar);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(textView, g2i.t(-1, -2, i2 | 48, 21, 15, 21, 0));
        aa6 aa6Var = new aa6(context, wueVar);
        this.b = aa6Var;
        bwe.X(aa6Var, ave.A6, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        bwe.G(aa6Var, ave.D6, wueVar);
        bwe.C(aa6Var, ave.E6, wueVar);
        aa6Var.setMovementMethod(new lm((byte) 0));
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        aa6Var.setGravity(i3);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        addView(aa6Var, g2i.t(-2, -2, i4, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, g2i.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        for (int i7 = 0; i7 < 2; i7++) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sue.f(ave.xi, 8.0f));
            u8i.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            of4.x(textView2, ave.Bi, wueVar, 1, 14.0f);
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
            linearLayout.addView(textView2, g2i.m(0.5f, 0, 44, i5, i6, 0));
            if (i7 == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final vw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        vw8 vw8Var = this.b;
                        switch (b) {
                            case 0:
                                pm.h3(new uh7(vw8Var, vw8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = vw8Var.e;
                                ProfileActivity profileActivity = vw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new nef(8, null));
                                    return;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final vw8 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        vw8 vw8Var = this.b;
                        switch (b) {
                            case 0:
                                pm.h3(new uh7(vw8Var, vw8Var.e, (byte) 12));
                                return;
                            default:
                                int i8 = vw8Var.e;
                                ProfileActivity profileActivity = vw8Var.h.e;
                                if (i8 == 0) {
                                    profileActivity.presentFragment(new x8(3));
                                    return;
                                } else {
                                    profileActivity.presentFragment(new nef(8, null));
                                    return;
                                }
                        }
                    }
                });
            }
        }
    }
}
