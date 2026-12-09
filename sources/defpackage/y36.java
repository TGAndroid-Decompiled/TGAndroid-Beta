package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class y36 implements Runnable {
    public final byte a;
    public final o46 b;
    public final r64 c;

    public y36(o46 o46Var, r64 r64Var, byte b) {
        this.a = b;
        this.b = o46Var;
        this.c = r64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        final r64 r64Var = this.c;
        final o46 o46Var = this.b;
        switch (b) {
            case 0:
                o46Var.m0(r64Var);
                return;
            case 1:
                r64Var.m();
                o46Var.n0(r64Var, true);
                return;
            default:
                LinearLayout linearLayout = new LinearLayout(o46Var.getContext());
                linearLayout.setOrientation(0);
                TextView textView = new TextView(o46Var.getContext());
                int i = nwb.E8;
                o36 o36Var = o46Var.q1;
                lxb.X(textView, i, o36Var);
                textView.setBackground(nwb.M0(false));
                textView.setGravity(16);
                textView.setPadding(bm.M(16.0f), 0, bm.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(kh6.M0(2131747338, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b2 = r3;
                        r64 r64Var2 = r64Var;
                        o46 o46Var2 = o46Var;
                        switch (b2) {
                            case 0:
                                o46Var2.m0(r64Var2);
                                o8 o8Var = o46Var2.r1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    o46Var2.r1.d(true);
                                    return;
                                }
                                return;
                            default:
                                ((hcb) r64Var2).r(true);
                                o8 o8Var2 = o46Var2.r1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    o46Var2.r1.d(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.addView(textView, k1f.o(-2, 48));
                if (r64Var instanceof gub) {
                    TextView textView2 = new TextView(o46Var.getContext());
                    lxb.X(textView2, i, o36Var);
                    textView2.setBackground(nwb.M0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(kh6.M0(2131747336, null));
                    textView2.setOnClickListener(new n36(o46Var, (byte) 2));
                    linearLayout.addView(textView2, k1f.o(-2, 48));
                }
                if (r64Var instanceof hcb) {
                    TextView textView3 = new TextView(o46Var.getContext());
                    lxb.X(textView3, i, o36Var);
                    textView3.setBackgroundDrawable(nwb.M0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(kh6.M0(2131750643, null));
                    textView3.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r3;
                            r64 r64Var2 = r64Var;
                            o46 o46Var2 = o46Var;
                            switch (b2) {
                                case 0:
                                    o46Var2.m0(r64Var2);
                                    o8 o8Var = o46Var2.r1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        o46Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                                default:
                                    ((hcb) r64Var2).r(true);
                                    o8 o8Var2 = o46Var2.r1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        o46Var2.r1.d(true);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    linearLayout.addView(textView3, k1f.o(-2, 48));
                }
                if (!(r64Var instanceof qh8) && !(r64Var instanceof vd1)) {
                    TextView textView4 = new TextView(o46Var.getContext());
                    lxb.X(textView4, i, o36Var);
                    textView4.setBackgroundDrawable(nwb.M0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(bm.M(14.0f), 0, bm.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(kh6.M0(2131747337, null));
                    textView4.setOnClickListener(new n36(o46Var, (byte) 3));
                    linearLayout.addView(textView4, k1f.o(-2, 48));
                }
                o46Var.s1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                return;
        }
    }
}
