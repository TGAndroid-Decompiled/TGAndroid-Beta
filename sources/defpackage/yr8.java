package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class yr8 {
    public final Context a;
    public final qkb b;
    public final int c;
    public final qkb d;
    public final qkb e;
    public boolean f;

    public yr8(Context context, tgc tgcVar) {
        context.getClass();
        tgcVar.getClass();
        this.a = context;
        this.b = new qkb(new us4(this) {
            public final yr8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                yr8 yr8Var = this.b;
                switch (b) {
                    case 0:
                        return ((as8) yr8Var.e.getValue()).a;
                    default:
                        return t4.f(yr8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new qkb(new qq2(tgcVar, (byte) 2));
        this.e = new qkb(new us4(this) {
            public final yr8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                yr8 yr8Var = this.b;
                switch (b) {
                    case 0:
                        return ((as8) yr8Var.e.getValue()).a;
                    default:
                        return t4.f(yr8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        qkb qkbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new wr8(Process.myPid(), (String) qkbVar.getValue()));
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
            return k34.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new wr8(Process.myPid(), (String) qkbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
