package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class zs8 {
    public final Context a;
    public final slb b;
    public final int c;
    public final slb d;
    public final slb e;
    public boolean f;

    public zs8(Context context, vhc vhcVar) {
        context.getClass();
        vhcVar.getClass();
        this.a = context;
        this.b = new slb(new qt4(this) {
            public final zs8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                zs8 zs8Var = this.b;
                switch (b) {
                    case 0:
                        return ((bt8) zs8Var.e.getValue()).a;
                    default:
                        return t4.f(zs8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new slb(new jr2(vhcVar, (byte) 2));
        this.e = new slb(new qt4(this) {
            public final zs8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                zs8 zs8Var = this.b;
                switch (b) {
                    case 0:
                        return ((bt8) zs8Var.e.getValue()).a;
                    default:
                        return t4.f(zs8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        slb slbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new xs8(Process.myPid(), (String) slbVar.getValue()));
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
            return g44.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new xs8(Process.myPid(), (String) slbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
