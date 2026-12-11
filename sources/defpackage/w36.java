package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w36 implements Runnable {
    public final byte a;
    public final l46 b;
    public final p64 c;

    public w36(l46 l46Var, p64 p64Var, byte b) {
        this.a = b;
        this.b = l46Var;
        this.c = p64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final p64 p64Var = this.c;
        final l46 l46Var = this.b;
        switch (b) {
            case 0:
                l46Var.m0(p64Var);
                return;
            case 1:
                p64Var.m();
                l46Var.n0(p64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(l46Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(l46Var.getContext());
                int i = jwb.E8;
                m36 m36Var = l46Var.q1;
                hxb.X(textView, i, m36Var);
                textView.setBackground(jwb.M0(false));
                textView.setGravity(16);
                textView.setPadding(am.M(16.0f), 0, am.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(jh6.M0(2131747330, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        p64 p64Var2 = p64Var;
                        l46 l46Var2 = l46Var;
                        switch (b2) {
                            case 0:
                                l46Var2.m0(p64Var2);
                                o8 o8Var = l46Var2.r1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    l46Var2.r1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((dcb) p64Var2).r(true);
                                o8 o8Var2 = l46Var2.r1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    l46Var2.r1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, b1f.o(-2, 48));
                if (p64Var instanceof bub) {
                    TextView textView2 = new TextView(l46Var.getContext());
                    hxb.X(textView2, i, m36Var);
                    textView2.setBackground(jwb.M0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(jh6.M0(2131747328, null));
                    textView2.setOnClickListener(new l36(l46Var, (byte) 2));
                    linearLayout.addView(textView2, b1f.o(-2, 48));
                }
                if (p64Var instanceof dcb) {
                    TextView textView3 = new TextView(l46Var.getContext());
                    hxb.X(textView3, i, m36Var);
                    textView3.setBackgroundDrawable(jwb.M0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(am.M(14.0f), 0, am.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(jh6.M0(2131750644, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            p64 p64Var2 = p64Var;
                            l46 l46Var2 = l46Var;
                            switch (b2) {
                                case 0:
                                    l46Var2.m0(p64Var2);
                                    o8 o8Var = l46Var2.r1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        l46Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((dcb) p64Var2).r(true);
                                    o8 o8Var2 = l46Var2.r1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        l46Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, b1f.o(-2, 48));
                }
                if (!(p64Var instanceof hh8) && !(p64Var instanceof vd1)) {
                    TextView textView4 = new TextView(l46Var.getContext());
                    hxb.X(textView4, i, m36Var);
                    textView4.setBackgroundDrawable(jwb.M0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(am.M(14.0f), 0, am.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(jh6.M0(2131747329, null));
                    textView4.setOnClickListener(new l36(l46Var, (byte) 3));
                    linearLayout.addView(textView4, b1f.o(-2, 48));
                }
                l46Var.s1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
