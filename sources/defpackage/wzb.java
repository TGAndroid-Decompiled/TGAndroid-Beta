package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class wzb extends TextureView {
    public static Boolean f;
    public uzb a;
    public final oo b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public wzb(Context context, Runnable runnable) {
        super(context);
        this.b = new oo(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new uy5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            bm.g3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(pk7.e1().getBoolean("nothanos", false));
            f = bool;
        }
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void a(View view) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            vzb vzbVar = (vzb) arrayList.get(i2);
            if (vzbVar.a == view) {
                Runnable runnable = vzbVar.d;
                if (runnable != null) {
                    b(runnable);
                    vzbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            uzb uzbVar = this.a;
            ArrayList arrayList2 = uzbVar.X;
            if (uzbVar.b.get()) {
                Handler handler = uzbVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        tzb tzbVar = (tzb) arrayList2.get(i);
                        if (tzbVar.a.contains(view)) {
                            Runnable runnable2 = tzbVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                tzbVar.f = null;
                            }
                            arrayList2.remove(i);
                            i--;
                        }
                        i++;
                    }
                    return;
                }
                handler.sendMessage(handler.obtainMessage(5, view));
            }
        }
    }
}
