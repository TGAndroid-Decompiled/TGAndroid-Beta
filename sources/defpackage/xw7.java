package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xw7 extends vy0 implements kv7 {
    public final ww7 h1;
    public final db9 i1;
    public qmc j1;

    public xw7(Context context, boolean z, qmc qmcVar) {
        super(context, false);
        int i;
        this.j1 = qmcVar;
        LinearLayout i2 = ms9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624192, 46, 46, null);
        imageView.d();
        int M = bm.M(72.0f);
        int i3 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.v0(null, i3, false));
        tyb M2 = xyb.M(i3);
        imageView.setBackground(H);
        xyb.j(imageView, H, M2, null, null);
        frameLayout.addView((View) imageView, x2f.e(72, 72, 17));
        ww7 ww7Var = new ww7(context);
        this.h1 = ww7Var;
        frameLayout.addView(ww7Var, x2f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ww7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xw7 xw7Var = this.b;
                switch (b) {
                    case 0:
                        db9 db9Var = xw7Var.i1;
                        if (!db9Var.b()) {
                            db9Var.setProgress(0.0f);
                            db9Var.d();
                            return;
                        }
                        return;
                    default:
                        qmc qmcVar2 = xw7Var.j1;
                        if (qmcVar2 != null) {
                            qmcVar2.a(Boolean.TRUE);
                            xw7Var.j1 = null;
                        }
                        xw7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, x2f.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = vxb.d5;
        xyb.X(textView, i4, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(fi6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i2.addView(textView, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        xyb.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(fi6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i2.addView(textView2, x2f.o(-1, -2));
        i2.addView(new b6(2131232235, context, fi6.M0(2131747532, null)), x2f.o(-1, -2));
        i2.addView(new b6(2131232231, context, fi6.M0(2131747531, null)), x2f.o(-1, -2));
        i2.addView(new b6(2131232117, context, fi6.M0(2131747530, null)), x2f.o(-1, -2));
        this.N = i2;
        I(vxb.b5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747526;
        } else {
            i = 2131747527;
        }
        textView3.setText(fi6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        xyb.X(textView3, vxb.Bi, null);
        tv9 e = nxb.e(vxb.v0(null, i3, false), 24.0f);
        tyb M3 = xyb.M(i3);
        tyb e2 = xyb.e(i3);
        textView3.setBackground(e);
        xyb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final xw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xw7 xw7Var = this.b;
                switch (b) {
                    case 0:
                        db9 db9Var = xw7Var.i1;
                        if (!db9Var.b()) {
                            db9Var.setProgress(0.0f);
                            db9Var.d();
                            return;
                        }
                        return;
                    default:
                        qmc qmcVar2 = xw7Var.j1;
                        if (qmcVar2 != null) {
                            qmcVar2.a(Boolean.TRUE);
                            xw7Var.j1 = null;
                        }
                        xw7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, x2f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                ov7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = ij7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ij7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = ij7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = ij7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += wl7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    db9 db9Var = this.i1;
                    if (!db9Var.b()) {
                        db9Var.setProgress(0.0f);
                        db9Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        qmc qmcVar = this.j1;
        if (qmcVar != null) {
            qmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ov7.f(i).n(this, 2);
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
