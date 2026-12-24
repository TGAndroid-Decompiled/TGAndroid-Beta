package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class xy8 {
    public final Context a;
    public final gtb b;
    public final int c;
    public final gtb d;
    public final gtb e;
    public boolean f;

    public xy8(Context context, iqc iqcVar) {
        context.getClass();
        iqcVar.getClass();
        this.a = context;
        this.b = new gtb(new yv4(this) {
            public final xy8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                xy8 xy8Var = this.b;
                switch (b) {
                    case 0:
                        return ((zy8) xy8Var.e.getValue()).a;
                    default:
                        return t4.f(xy8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new gtb(new ps2(iqcVar, (byte) 2));
        this.e = new gtb(new yv4(this) {
            public final xy8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                xy8 xy8Var = this.b;
                switch (b) {
                    case 0:
                        return ((zy8) xy8Var.e.getValue()).a;
                    default:
                        return t4.f(xy8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        gtb gtbVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new vy8(Process.myPid(), (String) gtbVar.getValue()));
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
            return x54.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new vy8(Process.myPid(), (String) gtbVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
