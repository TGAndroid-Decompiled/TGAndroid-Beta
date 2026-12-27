package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zh1 implements RequestDelegate {
    public final byte a;
    public final ui1 b;

    public zh1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final nic nicVar = (nic) tLObject;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            nic nicVar2 = nicVar;
                            ui1 ui1Var2 = ui1Var;
                            switch (b2) {
                                case 0:
                                    ui1Var2.d1(nicVar2);
                                    return;
                                default:
                                    ui1Var2.e1(nicVar2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 1:
                ui1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ui1Var.getMessagesController().q4(arrayList2, false);
                    return;
                }
                return;
            case 2:
                ui1Var.getClass();
                an.h3(new b31(ui1Var, tLObject, (byte) 22));
                return;
            case 3:
                if (tLObject != null) {
                    final nic nicVar2 = (nic) tLObject;
                    an.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            nic nicVar22 = nicVar2;
                            ui1 ui1Var2 = ui1Var;
                            switch (b2) {
                                case 0:
                                    ui1Var2.d1(nicVar22);
                                    return;
                                default:
                                    ui1Var2.e1(nicVar22);
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                an.h3(new fy0(ui1Var, tL_error, tLObject, (byte) 15));
                return;
        }
    }
}
