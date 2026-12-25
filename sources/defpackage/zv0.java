package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zv0 implements RequestDelegate {
    public final byte a;
    public final fw0 b;

    public zv0(fw0 fw0Var, byte b) {
        this.a = b;
        this.b = fw0Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fw0 fw0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        fw0 fw0Var2 = fw0Var;
                        switch (b2) {
                            case 0:
                                fw0Var2.j = new ArrayList();
                                fw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        fw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    cq7.w1(fw0Var2.a).p4(fw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = fw0Var2.a;
                                fw0Var2.l = new ArrayList();
                                fw0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    cq7.w1(i2).i4(messages_chats.chats, false);
                                    fw0Var2.l.addAll(messages_chats.chats);
                                }
                                v28.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        fw0 fw0Var2 = fw0Var;
                        switch (b2) {
                            case 0:
                                fw0Var2.j = new ArrayList();
                                fw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        fw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    cq7.w1(fw0Var2.a).p4(fw0Var2.j, false);
                                    return;
                                }
                                return;
                            default:
                                int i2 = fw0Var2.a;
                                fw0Var2.l = new ArrayList();
                                fw0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    cq7.w1(i2).i4(messages_chats.chats, false);
                                    fw0Var2.l.addAll(messages_chats.chats);
                                }
                                v28.f(i2).k(245, new Object[0]);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
