package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class ww8 {
    public final Context a;
    public final yob b;
    public final int c;
    public final yob d;
    public final yob e;
    public boolean f;

    public ww8(Context context, j8f j8fVar) {
        context.getClass();
        j8fVar.getClass();
        this.a = context;
        this.b = new yob(new uw4(this) {
            public final ww8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ww8 ww8Var = this.b;
                switch (b) {
                    case 0:
                        return ((yw8) ww8Var.e.getValue()).a;
                    default:
                        return t4.g(ww8Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new yob(new cs2(j8fVar, (byte) 2));
        this.e = new yob(new uw4(this) {
            public final ww8 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke() {
                byte b = r2;
                ww8 ww8Var = this.b;
                switch (b) {
                    case 0:
                        return ((yw8) ww8Var.e.getValue()).a;
                    default:
                        return t4.g(ww8Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final Map b(Map map) {
        yob yobVar = this.d;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new uw8(Process.myPid(), (String) yobVar.getValue()));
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
            return d64.a;
        }
        Map singletonMap2 = Collections.singletonMap(a(), new uw8(Process.myPid(), (String) yobVar.getValue()));
        singletonMap2.getClass();
        return singletonMap2;
    }
}
