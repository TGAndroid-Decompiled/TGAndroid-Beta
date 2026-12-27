package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class vv0 implements RequestDelegate {
    public final byte a;
    public final bw0 b;

    public vv0(bw0 bw0Var, byte b) {
        this.a = b;
        this.b = bw0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bw0 bw0Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        bw0 bw0Var2 = bw0Var;
                        switch (b2) {
                            case 0:
                                bw0Var2.j = new ArrayList();
                                bw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    kq7.w1(bw0Var2.a).q4(bw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = bw0Var2.a;
                                bw0Var2.l = new ArrayList();
                                bw0Var2.k = false;
                                if (tLObject2 instanceof glc) {
                                    glc glcVar = (glc) tLObject2;
                                    kq7.w1(i2).j4(glcVar.chats, false);
                                    bw0Var2.l.addAll(glcVar.chats);
                                }
                                e38.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        bw0 bw0Var2 = bw0Var;
                        switch (b2) {
                            case 0:
                                bw0Var2.j = new ArrayList();
                                bw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    kq7.w1(bw0Var2.a).q4(bw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = bw0Var2.a;
                                bw0Var2.l = new ArrayList();
                                bw0Var2.k = false;
                                if (tLObject2 instanceof glc) {
                                    glc glcVar = (glc) tLObject2;
                                    kq7.w1(i2).j4(glcVar.chats, false);
                                    bw0Var2.l.addAll(glcVar.chats);
                                }
                                e38.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
