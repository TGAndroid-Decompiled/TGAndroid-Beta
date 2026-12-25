package defpackage;

import android.app.ApplicationExitInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FileNotFoundException;
public final class wfa implements et4, l4b, m4b, Continuation, j45, we, wwc, c8c, d8c, q2b, OnFailureListener, exc {
    public final byte a;

    public wfa(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager e(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Bitmap.Config f() {
        return Bitmap.Config.HARDWARE;
    }

    public static Class k() {
        return ShortcutManager.class;
    }

    public static void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void q(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        ((yfb) view).setColor(i);
    }

    @Override
    public final void b(Object obj, float f) {
        qpa qpaVar = (qpa) obj;
        qpaVar.n = f;
        qpaVar.invalidate();
    }

    @Override
    public final int d(View view) {
        return ((yfb) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((qpa) obj).n;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((bib) view).a;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 16:
                if (num.intValue() == 0) {
                    return uo6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return uo6.M0(2131748444, null);
                    }
                    return uo6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = jwa.S2;
        return 0;
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override
    public final boolean mo5run() {
        return true;
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            xa0 xa0Var = (xa0) task.getResult();
            mqf mqfVar = mqf.d;
            mqfVar.E1("Crashlytics report successfully enqueued to DataTransport: " + xa0Var.b);
            File file = xa0Var.c;
            if (file.delete()) {
                mqfVar.E1("Deleted report file: " + file.getPath());
            } else {
                mqfVar.z4("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 8:
                return;
            case 9:
                efVar.dismiss();
                return;
            case 10:
                efVar.dismiss();
                return;
            case 11:
                efVar.dismiss();
                return;
            case 18:
                ndb.h2(new lrc(6, null));
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    public wfa(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void r(ef efVar, int i) {
    }
}
