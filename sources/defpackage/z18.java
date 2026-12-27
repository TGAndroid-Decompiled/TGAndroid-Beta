package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class z18 implements Runnable {
    public final byte a;
    public final e28 b;
    public final TLRPC.Message c;

    public z18(e28 e28Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = e28Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        e28 e28Var = this.b;
        switch (b) {
            case 0:
                if (e28Var.e(message, e28.l(e28Var.a))) {
                    e28Var.b.a(message);
                    return;
                } else {
                    e28Var.b(message, new z18(e28Var, message, (byte) 3));
                    return;
                }
            case 1:
                e28Var.getClass();
                e28Var.b(message, new z18(e28Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = e28Var.i;
                HashSet hashSet = e28Var.e;
                zz7 zz7Var = e28Var.b;
                String l = e28.l(e28Var.a);
                if (e28Var.e(message, l)) {
                    zz7Var.a(message);
                    return;
                }
                String a = e28.a(message, l);
                if (e28Var.m((String) e28Var.c.get(e28.g(message)), l) && !e28Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    zz7Var.a(message);
                    e28Var.k = message.message.length() + e28Var.k;
                    if (arrayList.size() < 20 && e28Var.k < 32000) {
                        if (e28Var.j == null) {
                            c57 c57Var = new c57(e28Var, (byte) 28);
                            e28Var.j = c57Var;
                            an.i3(c57Var, 80L);
                            return;
                        }
                        return;
                    }
                    c57 c57Var2 = e28Var.j;
                    if (c57Var2 != null) {
                        an.r(c57Var2);
                    }
                    e28Var.c();
                    return;
                }
                return;
            default:
                e28Var.b.a(message);
                return;
        }
    }
}
