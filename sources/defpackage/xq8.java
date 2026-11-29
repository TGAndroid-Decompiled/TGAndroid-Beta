package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class xq8 {
    public final Context a;
    public final tjb b;
    public final int c;
    public final tjb d;
    public final tjb e;
    public boolean f;

    public xq8(Context context, xfc xfcVar) {
        context.getClass();
        xfcVar.getClass();
        this.a = context;
        this.b = new tjb(new us4(this) {
            public final xq8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                xq8 xq8Var = this.b;
                switch (b) {
                    case 0:
                        return ((zq8) xq8Var.e.getValue()).a;
                    default:
                        return t4.f(xq8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new tjb(new mr2(xfcVar, (byte) 2));
        this.e = new tjb(new us4(this) {
            public final xq8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                xq8 xq8Var = this.b;
                switch (b) {
                    case 0:
                        return ((zq8) xq8Var.e.getValue()).a;
                    default:
                        return t4.f(xq8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        tjb tjbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new vq8(Process.myPid(), (String) tjbVar.getValue()));
            int size = linkedHashMap.size();
            if (size != 0) {
                if (size != 1) {
                    return new LinkedHashMap(linkedHashMap);
                }
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                singletonMap.getClass();
                return singletonMap;
            }
            return d44.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new vq8(Process.myPid(), (String) tjbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
