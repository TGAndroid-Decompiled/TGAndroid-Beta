package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zz7 implements qhe {
    public final byte a;
    public final y08 b;

    public zz7(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override
    public final void a(Object obj) {
        t08 t08Var;
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !y08Var.h) {
                    an.i3(new yz7(y08Var, (byte) 4), 420L);
                    return;
                }
                return;
            case 1:
                if (((Boolean) obj).booleanValue() && !y08Var.h) {
                    an.i3(new yz7(y08Var, (byte) 4), 420L);
                    y08Var.y1(1, true);
                    return;
                }
                return;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = y08Var.d;
                if (!y08Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    y08Var.g2(y08Var.b[0]);
                    y08Var.h2(true);
                    return;
                }
                return;
            case 3:
                y08Var.u1((String) obj);
                return;
            case 4:
                y08Var.getClass();
                Integer z = Utilities.z((String) obj);
                HashSet hashSet2 = y08Var.o0;
                if (!hashSet2.remove(z)) {
                    hashSet2.add(z);
                }
                y08Var.g2(y08Var.b[1]);
                y08Var.h2(true);
                return;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!y08Var.h && (t08Var = y08Var.b[0].h) != null) {
                    for (int i = 0; i < t08Var.getChildCount(); i++) {
                        View childAt = t08Var.getChildAt(i);
                        if (childAt instanceof qh4) {
                            qh4 qh4Var = (qh4) childAt;
                            if (qh4Var.getMessage() != null && qh4Var.getMessage().k == message) {
                                qh4Var.D(true);
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                HashSet hashSet3 = y08Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                y08Var.g2(y08Var.b[0]);
                y08Var.h2(true);
                return;
        }
    }
}
