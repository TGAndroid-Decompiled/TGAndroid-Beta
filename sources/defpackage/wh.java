package defpackage;

import android.util.Log;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import org.telegram.messenger.SmsReceiver;
public final class wh implements d68, we, f68, fk3, l45, OnSuccessListener, OnFailureListener {
    public final byte a;

    public wh(ol olVar) {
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

    @Override
    public final String c(int i) {
        int i2;
        switch (this.a) {
            case 0:
                return xo6.G(i + 1, "Minutes", new Object[0]);
            case 1:
                return xo6.M0(2131747470, null);
            case 2:
                if (i == 0) {
                    return xo6.M0(2131748167, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i3 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i3) {
                    return xo6.D0().z0().format(timeInMillis) + ", " + xo6.D0().v0().format(timeInMillis);
                }
                return xo6.D0().x0().format(timeInMillis);
            case 3:
                return String.format("%02d", Integer.valueOf(i));
            case 4:
                return String.format("%02d", Integer.valueOf(i));
            case 5:
                if (i == 0) {
                    return xo6.M0(2131748167, null);
                }
                Calendar calendar2 = Calendar.getInstance();
                int i4 = calendar2.get(1);
                calendar2.add(6, i);
                long timeInMillis2 = calendar2.getTimeInMillis();
                if (calendar2.get(1) == i4) {
                    if (i < 7) {
                        return xo6.D0().z0().format(timeInMillis2) + ", " + xo6.D0().v0().format(timeInMillis2);
                    }
                    return xo6.D0().v0().format(timeInMillis2);
                }
                return xo6.D0().x0().format(timeInMillis2);
            case 6:
                return String.format("%02d", Integer.valueOf(i));
            case 7:
                return String.format("%02d", Integer.valueOf(i));
            case 8:
            default:
                return String.format("%02d", Integer.valueOf(i));
            case 9:
                if (i == 0) {
                    return xo6.M0(2131744914, null);
                }
                if (i >= 1 && i < 16) {
                    return xo6.c0(i);
                }
                if (i == 16) {
                    return xo6.c0(30);
                }
                if (i == 17) {
                    return xo6.c0(60);
                }
                if (i == 18) {
                    return xo6.c0(3600);
                }
                if (i == 19) {
                    return xo6.c0(86400);
                }
                if (i == 20) {
                    return xo6.c0(604800);
                }
                return "";
            case 10:
                boolean z = xo6.c0;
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
                    return xo6.a0(null, null, 2131752690, format);
                }
                return format;
            case 11:
                return String.format("%02d", Integer.valueOf(i));
            case 12:
                return String.valueOf(i);
            case 13:
                switch (i) {
                    case 0:
                        return xo6.M0(2131748725, null);
                    case 1:
                        return xo6.M0(2131750752, null);
                    case 2:
                        return xo6.M0(2131748319, null);
                    case 3:
                        return xo6.M0(2131754126, null);
                    case 4:
                        return xo6.M0(2131748298, null);
                    case 5:
                        return xo6.M0(2131748703, null);
                    case 6:
                        return xo6.M0(2131748705, null);
                    case 7:
                        return xo6.M0(2131753849, null);
                    case 8:
                        return xo6.M0(2131745118, null);
                    case 9:
                        return xo6.M0(2131747392, null);
                    case 10:
                        return xo6.M0(2131747397, null);
                    default:
                        return xo6.M0(2131751528, null);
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
    public final void k(ne9 ne9Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        ne9Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 23:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        SmsReceiver.a(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        boolean z = g41.a;
        tk4.b("sms listener registered");
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 8:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    public wh(byte b) {
        this.a = b;
    }

    @Override
    public final void g(h68 h68Var, int i) {
    }
}
