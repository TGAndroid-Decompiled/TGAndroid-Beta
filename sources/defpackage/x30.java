package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_getMessages;
public final class x30 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public x30(a50 a50Var, boolean z, qh7 qh7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = a50Var;
        this.b = z;
        this.f = qh7Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final a50 a50Var = (a50) callback;
                qh7 qh7Var = (qh7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (ol4.r(tL_error.text)) {
                        if (!this.b && qh7Var.i1() >= 0) {
                            if (qh7.E0(qh7Var.k) >= 0) {
                                final int i1 = qh7Var.i1();
                                TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                tLMethod_messages_getMessages.id.add(cq7.l1(i1));
                                ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = i1;
                                        final a50 a50Var2 = a50Var;
                                        switch (b2) {
                                            case 0:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < messages_messages.messages.size()) {
                                                            if (messages_messages.messages.get(i2).id == i) {
                                                                message = messages_messages.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        a50Var2.H0(new qh7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        cn.g3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                a50 a50Var3 = a50Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 3));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < messages_messages2.messages.size()) {
                                                            if (messages_messages2.messages.get(i3).id == i) {
                                                                message = messages_messages2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        a50Var2.H0(new qh7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        cn.g3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                a50 a50Var3 = a50Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int i12 = qh7Var.i1();
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = cq7.w1(a50Var.a).j1(-qh7.E0(qh7Var.k));
                            tLMethod_channels_getMessages.id.add(cq7.l1(i12));
                            ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i12;
                                    final a50 a50Var2 = a50Var;
                                    switch (b2) {
                                        case 0:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    a50Var2.H0(new qh7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                cn.g3(new y30(a50Var2, tL_error2, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        default:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    a50Var2.H0(new qh7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new b61((FrameLayout) a50Var3.b, a50Var3.K0).t(uo6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                cn.g3(new y30(a50Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        cn.g3(new y30(a50Var, tL_error, (byte) 0));
                        return;
                    }
                    cn.g3(new y30(a50Var, tL_error, (byte) 1));
                }
                cn.g3(new dj2(a50Var, this.d, z, document, runnable));
                return;
            default:
                final oz8 oz8Var = (oz8) callback;
                final cq7 cq7Var = (cq7) obj3;
                final TLMethod_channels_searchPosts tLMethod_channels_searchPosts = (TLMethod_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz8.run():void");
                    }
                });
                return;
        }
    }

    public x30(oz8 oz8Var, cq7 cq7Var, boolean z, TLMethod_channels_searchPosts tLMethod_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = oz8Var;
        this.f = cq7Var;
        this.b = z;
        this.g = tLMethod_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
