package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;
public final class xe3 implements v96 {
    public final byte a;
    public final Object b;
    public final Object c;

    public xe3(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        xk2 xk2Var = xk2.c;
        Class<?> cls = obj.getClass();
        vk2 vk2Var = (vk2) xk2Var.a.get(cls);
        this.c = vk2Var == null ? xk2Var.a(cls, null) : vk2Var;
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        Handler handler;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j04 j04Var = (j04) obj;
                int i = we3.a[o96Var.ordinal()];
                if (i != 3) {
                    if (i == 7) {
                        hi6.j("ON_ANY must not been send by anybody");
                        return;
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        handler = cu2.a(Looper.getMainLooper());
                    } else {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    handler.postDelayed(new pw((byte) 7), 500L);
                    j04Var.a.b(j04Var);
                }
                v96 v96Var = (v96) obj2;
                if (v96Var != null) {
                    v96Var.b(y96Var, o96Var);
                    return;
                }
                return;
            case 1:
                if (o96Var == o96.ON_START) {
                    ((q96) obj).b(this);
                    ((op) obj2).g();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((vk2) obj2).a;
                vk2.a((List) hashMap.get(o96Var), y96Var, o96Var, obj);
                vk2.a((List) hashMap.get(o96.ON_ANY), y96Var, o96Var, obj);
                return;
        }
    }

    public xe3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
