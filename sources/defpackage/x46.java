package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class x46 implements Runnable {
    public final byte a;
    public final m56 b;
    public final h74 c;

    public x46(m56 m56Var, h74 h74Var, byte b) {
        this.a = b;
        this.b = m56Var;
        this.c = h74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final h74 h74Var = this.c;
        final m56 m56Var = this.b;
        switch (b) {
            case 0:
                m56Var.m0(h74Var);
                return;
            case 1:
                h74Var.m();
                m56Var.n0(h74Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(m56Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(m56Var.getContext());
                int i = gyb.y8;
                n46 n46Var = m56Var.r1;
                izb.X(textView, i, n46Var);
                textView.setBackground(gyb.K0(false));
                textView.setGravity(16);
                textView.setPadding(bm.M(16.0f), 0, bm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(ki6.M0(2131747314, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        h74 h74Var2 = h74Var;
                        m56 m56Var2 = m56Var;
                        switch (b2) {
                            case 0:
                                m56Var2.m0(h74Var2);
                                o8 o8Var = m56Var2.s1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    m56Var2.s1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((wdb) h74Var2).r(true);
                                o8 o8Var2 = m56Var2.s1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    m56Var2.s1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, l3f.o(-2, 48));
                if (h74Var instanceof awb) {
                    TextView textView2 = new TextView(m56Var.getContext());
                    izb.X(textView2, i, n46Var);
                    textView2.setBackground(gyb.K0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(ki6.M0(2131747312, null));
                    textView2.setOnClickListener(new m46(m56Var, (byte) 2));
                    linearLayout.addView(textView2, l3f.o(-2, 48));
                }
                if (h74Var instanceof wdb) {
                    TextView textView3 = new TextView(m56Var.getContext());
                    izb.X(textView3, i, n46Var);
                    textView3.setBackgroundDrawable(gyb.K0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(ki6.M0(2131750644, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            h74 h74Var2 = h74Var;
                            m56 m56Var2 = m56Var;
                            switch (b2) {
                                case 0:
                                    m56Var2.m0(h74Var2);
                                    o8 o8Var = m56Var2.s1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        m56Var2.s1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((wdb) h74Var2).r(true);
                                    o8 o8Var2 = m56Var2.s1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        m56Var2.s1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, l3f.o(-2, 48));
                }
                if (!(h74Var instanceof oi8) && !(h74Var instanceof yd1)) {
                    TextView textView4 = new TextView(m56Var.getContext());
                    izb.X(textView4, i, n46Var);
                    textView4.setBackgroundDrawable(gyb.K0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(ki6.M0(2131747313, null));
                    textView4.setOnClickListener(new m46(m56Var, (byte) 3));
                    linearLayout.addView(textView4, l3f.o(-2, 48));
                }
                m56Var.t1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
