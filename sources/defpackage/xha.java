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
public final class xha implements wva, xva, Continuation, g05, re, obf, xme, yme, dua, OnFailureListener, wbf {
    public final byte a;

    public xha(byte b) {
        this.a = b;
    }

    public static ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static ShortcutManager e(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Bitmap.Config f() {
        return Bitmap.Config.HARDWARE;
    }

    public static Class l() {
        return ShortcutManager.class;
    }

    public static void n(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void o(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void p(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        ((g7b) view).setColor(i);
    }

    @Override
    public final int b(View view) {
        return ((g7b) view).y;
    }

    @Override
    public final void c(Object obj, float f) {
        zha zhaVar = (zha) obj;
        zhaVar.n = f;
        zhaVar.invalidate();
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((zha) obj).n;
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 15:
                if (num.intValue() == 0) {
                    return fj6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return fj6.M0(2131748441, null);
                    }
                    return fj6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((i9b) view).a;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = noa.S2;
        return 0;
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            fa0 fa0Var = (fa0) task.getResult();
            d5i d5iVar = d5i.d;
            d5iVar.h("Crashlytics report successfully enqueued to DataTransport: " + fa0Var.b);
            File file = fa0Var.c;
            if (file.delete()) {
                d5iVar.h("Deleted report file: " + file.getPath());
            } else {
                d5iVar.k("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 7:
                return;
            case 8:
                zeVar.dismiss();
                return;
            case 9:
                zeVar.dismiss();
                return;
            case 10:
                zeVar.dismiss();
                return;
            case 17:
                v4b.h2(new i6f(6, null));
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    public xha(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }

    private final void q(ze zeVar, int i) {
    }
}
