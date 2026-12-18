package defpackage;

import android.util.Log;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
public final class wg implements o48, wd, q48, aj3, h35, OnSuccessListener {
    public final byte a;

    public wg(ok okVar) {
        this.a = (byte) 20;
    }

    public static OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static void b() {
        throw new ConcurrentModificationException();
    }

    public static void d(WindowManager.LayoutParams layoutParams, int i) {
        layoutParams.layoutInDisplayCutoutMode = i;
    }

    public static void e(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final String c(int i) {
        int i2;
        switch (this.a) {
            case 0:
                return on6.G(i + 1, "Minutes", new Object[0]);
            case 1:
                return on6.M0(2131747514, null);
            case 2:
                if (i == 0) {
                    return on6.M0(2131748213, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i3 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i3) {
                    return on6.D0().z0().format(timeInMillis) + ", " + on6.D0().v0().format(timeInMillis);
                }
                return on6.D0().x0().format(timeInMillis);
            case 3:
                return String.format("%02d", Integer.valueOf(i));
            case 4:
                return String.format("%02d", Integer.valueOf(i));
            case 5:
                if (i == 0) {
                    return on6.M0(2131748213, null);
                }
                Calendar calendar2 = Calendar.getInstance();
                int i4 = calendar2.get(1);
                calendar2.add(6, i);
                long timeInMillis2 = calendar2.getTimeInMillis();
                if (calendar2.get(1) == i4) {
                    if (i < 7) {
                        return on6.D0().z0().format(timeInMillis2) + ", " + on6.D0().v0().format(timeInMillis2);
                    }
                    return on6.D0().v0().format(timeInMillis2);
                }
                return on6.D0().x0().format(timeInMillis2);
            case 6:
                return String.format("%02d", Integer.valueOf(i));
            case 7:
                return String.format("%02d", Integer.valueOf(i));
            case 8:
            default:
                return String.format("%02d", Integer.valueOf(i));
            case 9:
                if (i == 0) {
                    return on6.M0(2131744959, null);
                }
                if (i >= 1 && i < 16) {
                    return on6.c0(i);
                }
                if (i == 16) {
                    return on6.c0(30);
                }
                if (i == 17) {
                    return on6.c0(60);
                }
                if (i == 18) {
                    return on6.c0(3600);
                }
                if (i == 19) {
                    return on6.c0(86400);
                }
                if (i == 20) {
                    return on6.c0(604800);
                }
                return "";
            case 10:
                boolean z = on6.c0;
                int i5 = 12;
                if (z) {
                    i2 = 24;
                } else {
                    i2 = 12;
                }
                int i6 = i % i2;
                if (i % 12 != 0 || z) {
                    i5 = i6;
                }
                String format = String.format("%02d", Integer.valueOf(i5));
                if (i >= 24) {
                    return on6.a0(null, null, 2131752722, format);
                }
                return format;
            case 11:
                return String.format("%02d", Integer.valueOf(i));
            case 12:
                return String.valueOf(i);
            case 13:
                switch (i) {
                    case 0:
                        return on6.M0(2131748771, null);
                    case 1:
                        return on6.M0(2131750788, null);
                    case 2:
                        return on6.M0(2131748365, null);
                    case 3:
                        return on6.M0(2131754158, null);
                    case 4:
                        return on6.M0(2131748344, null);
                    case 5:
                        return on6.M0(2131748749, null);
                    case 6:
                        return on6.M0(2131748751, null);
                    case 7:
                        return on6.M0(2131753881, null);
                    case 8:
                        return on6.M0(2131745163, null);
                    case 9:
                        return on6.M0(2131747436, null);
                    case 10:
                        return on6.M0(2131747441, null);
                    default:
                        return on6.M0(2131751564, null);
                }
            case 14:
                return String.format("%02d", Integer.valueOf(i));
            case 15:
                return String.valueOf(i);
            case 16:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void g(vc9 vc9Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        vc9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 23:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        boolean z = g31.a;
        pj4.b("sms listener registered");
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 8:
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }

    public wg(byte b) {
        this.a = b;
    }

    @Override
    public final void h(s48 s48Var, int i) {
    }
}
