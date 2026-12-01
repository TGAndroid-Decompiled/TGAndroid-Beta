package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xs7 extends yx0 implements jr7 {
    public final ws7 h1;
    public final u69 i1;
    public shc j1;

    public xs7(Context context, boolean z, shc shcVar) {
        super(context, false);
        int i;
        this.j1 = shcVar;
        LinearLayout i2 = mm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ?? imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624191, 46, 46, null);
        imageView.d();
        int M = gl.M(72.0f);
        int i3 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.w0(null, i3, false));
        wtb M2 = aub.M(i3);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, null);
        frameLayout.addView((View) imageView, uxe.e(72, 72, 17));
        ws7 ws7Var = new ws7(context);
        this.h1 = ws7Var;
        frameLayout.addView(ws7Var, uxe.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ws7Var.a(0);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xs7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xs7 xs7Var = this.b;
                switch (b) {
                    case 0:
                        u69 u69Var = xs7Var.i1;
                        if (!u69Var.b()) {
                            u69Var.setProgress(0.0f);
                            u69Var.d();
                            return;
                        }
                        return;
                    default:
                        shc shcVar2 = xs7Var.j1;
                        if (shcVar2 != null) {
                            shcVar2.a(Boolean.TRUE);
                            xs7Var.j1 = null;
                        }
                        xs7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(frameLayout, uxe.o(-1, 110));
        TextView textView = new TextView(context);
        int i4 = ctb.j5;
        aub.X(textView, i4, null);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ve6.M0(2131747605, null));
        textView.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        i2.addView(textView, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        aub.X(textView2, i4, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ve6.M0(2131747606, null));
        textView2.setPadding(gl.M(30.0f), gl.M(10.0f), gl.M(30.0f), gl.M(21.0f));
        i2.addView(textView2, uxe.o(-1, -2));
        i2.addView(new b6(2131232233, context, ve6.M0(2131747609, null)), uxe.o(-1, -2));
        i2.addView(new b6(2131232229, context, ve6.M0(2131747608, null)), uxe.o(-1, -2));
        i2.addView(new b6(2131232115, context, ve6.M0(2131747607, null)), uxe.o(-1, -2));
        this.N = i2;
        I(ctb.h5);
        TextView textView3 = new TextView(context);
        if (z) {
            i = 2131747603;
        } else {
            i = 2131747604;
        }
        textView3.setText(ve6.M0(i, null));
        textView3.setGravity(17);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        aub.X(textView3, ctb.Ji, null);
        rf0 e = usb.e(ctb.w0(null, i3, false), 24.0f);
        wtb M3 = aub.M(i3);
        wtb e2 = aub.e(i3);
        textView3.setBackground(e);
        aub.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final xs7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xs7 xs7Var = this.b;
                switch (b) {
                    case 0:
                        u69 u69Var = xs7Var.i1;
                        if (!u69Var.b()) {
                            u69Var.setProgress(0.0f);
                            u69Var.d();
                            return;
                        }
                        return;
                    default:
                        shc shcVar2 = xs7Var.j1;
                        if (shcVar2 != null) {
                            shcVar2.a(Boolean.TRUE);
                            xs7Var.j1 = null;
                        }
                        xs7Var.dismiss();
                        return;
                }
            }
        });
        i2.addView(textView3, uxe.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i5 = 0; i5 < 4; i5++) {
            try {
                nr7.f(i5).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = fg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        fg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            long j = fg7.e1().getLong("askNotificationsAfter", -1L);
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
            int i3 = fg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += vi7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    u69 u69Var = this.i1;
                    if (!u69Var.b()) {
                        u69Var.setProgress(0.0f);
                        u69Var.d();
                    }
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        shc shcVar = this.j1;
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                nr7.f(i).n(this, 2);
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
