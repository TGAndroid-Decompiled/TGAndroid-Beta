package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class yj8 {
    public byte a;
    public Object b;
    public Object c;

    public yj8() {
        this.b = DesugarCollections.synchronizedMap(new zoa(0));
        this.a = (byte) 0;
    }

    public final void a(String str, q66 q66Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, q66Var);
            if (this.a > 0) {
                new od9(Looper.getMainLooper(), (byte) 4).post(new ty1(this, q66Var, str, (byte) 4));
                return;
            }
            return;
        }
        qf6.j(zo6.q("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            q66 q66Var = (q66) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            q66Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((q66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public yj8(int i) {
        this.a = i;
    }
}
