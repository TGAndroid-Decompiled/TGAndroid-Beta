package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xq7 extends my0 implements kp7 {
    public final wq7 l1;
    public final t49 m1;
    public rfc n1;

    public xq7(Context context, boolean z, rfc rfcVar) {
        super(context, false);
        int i;
        this.n1 = rfcVar;
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624189, 46, 46, null);
        imageView.d();
        int L = hm.L(72.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.w0(null, i2, false));
        wrb M = asb.M(i2);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, null);
        frameLayout.addView((View) imageView, dve.e(72, 72, 17));
        wq7 wq7Var = new wq7(context);
        this.l1 = wq7Var;
        frameLayout.addView(wq7Var, dve.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        wq7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xq7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xq7 xq7Var = this.b;
                switch (b) {
                    case 0:
                        t49 t49Var = xq7Var.m1;
                        if (!t49Var.b()) {
                            t49Var.setProgress(0.0f);
                            t49Var.d();
                            return;
                        }
                        return;
                    default:
                        rfc rfcVar2 = xq7Var.n1;
                        if (rfcVar2 != null) {
                            rfcVar2.a(Boolean.TRUE);
                            xq7Var.n1 = null;
                        }
                        xq7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(frameLayout, dve.o(-1, 110));
        TextView textView = new TextView(context);
        int i3 = brb.j5;
        asb.X(textView, i3, null);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(nd6.M0(2131747581, null));
        textView.setPadding(hm.L(30.0f), 0, hm.L(30.0f), 0);
        j.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        asb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(nd6.M0(2131747582, null));
        textView2.setPadding(hm.L(30.0f), hm.L(10.0f), hm.L(30.0f), hm.L(21.0f));
        j.addView(textView2, dve.o(-1, -2));
        j.addView(new b6(2131232231, context, nd6.M0(2131747585, null)), dve.o(-1, -2));
        j.addView(new b6(2131232227, context, nd6.M0(2131747584, null)), dve.o(-1, -2));
        j.addView(new b6(2131232113, context, nd6.M0(2131747583, null)), dve.o(-1, -2));
        this.O = j;
        L(brb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747579;
        } else {
            i = 2131747580;
        }
        textView3.setText(nd6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, brb.Ji, null);
        hg0 e = sqb.e(brb.w0(null, i2, false), 24.0f);
        wrb M2 = asb.M(i2);
        wrb e2 = asb.e(i2);
        textView3.setBackground(e);
        asb.j(textView3, e, M2, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final xq7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xq7 xq7Var = this.b;
                switch (b) {
                    case 0:
                        t49 t49Var = xq7Var.m1;
                        if (!t49Var.b()) {
                            t49Var.setProgress(0.0f);
                            t49Var.d();
                            return;
                        }
                        return;
                    default:
                        rfc rfcVar2 = xq7Var.n1;
                        if (rfcVar2 != null) {
                            rfcVar2.a(Boolean.TRUE);
                            xq7Var.n1 = null;
                        }
                        xq7Var.dismiss();
                        return;
                }
            }
        });
        j.addView(textView3, dve.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                op7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void E0() {
        long j = ye7.f1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ye7.f1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean F0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = ye7.f1().getLong("askNotificationsAfter", -1L);
            if (j != -2) {
                if (j < 0 || System.currentTimeMillis() >= j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ye7.t5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += nh7.a0(i5).L;
                }
                if (this.l1.a(i4)) {
                    t49 t49Var = this.m1;
                    if (!t49Var.b()) {
                        t49Var.setProgress(0.0f);
                        t49Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rfc rfcVar = this.n1;
        if (rfcVar != null) {
            rfcVar.a(Boolean.FALSE);
            this.n1 = null;
            E0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                op7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
