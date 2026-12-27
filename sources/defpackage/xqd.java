package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
public final class xqd extends TextureView {
    public static Boolean f;
    public vqd a;
    public final np b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public xqd(Context context, Runnable runnable) {
        super(context);
        this.b = new np(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new l46(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            an.h3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(kq7.g1().getBoolean("nothanos", false));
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
            wqd wqdVar = (wqd) arrayList.get(i2);
            if (wqdVar.a == view) {
                Runnable runnable = wqdVar.d;
                if (runnable != null) {
                    b(runnable);
                    wqdVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (!z) {
            vqd vqdVar = this.a;
            ArrayList arrayList2 = vqdVar.a0;
            if (vqdVar.b.get()) {
                Handler handler = vqdVar.getHandler();
                if (handler == null) {
                    while (i < arrayList2.size()) {
                        uqd uqdVar = (uqd) arrayList2.get(i);
                        if (uqdVar.a.contains(view)) {
                            Runnable runnable2 = uqdVar.f;
                            if (runnable2 != null) {
                                b(runnable2);
                                uqdVar.f = null;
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
