package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class wz9 implements fb9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public wz9(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void f(int i, View view) {
        boolean z;
        iqb iqbVar;
        p99 p99Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                b0a b0aVar = (b0a) frameLayout;
                e eVar = b0aVar.K;
                xc xcVar = b0aVar.c;
                z77 E = xcVar.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (b0aVar.M.R()) {
                        b0aVar.M.m(E, view, 0);
                        bj4 bj4Var = b0aVar.N;
                        int j1 = E.j1();
                        bj4Var.a = z77.E0(E.k);
                        bj4Var.b = j1;
                        xcVar.g(i);
                        if (!b0aVar.M.R()) {
                            xcVar.m(0, ((b0a) xcVar.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof yz9) {
                        qia qiaVar = ((yz9) view).a;
                        z77 message = qiaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (qiaVar.K) {
                            if (!message.u4() && !z77.f5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    fac facVar = message.k;
                                    if (facVar != null && facVar.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        iqbVar = gg7.w1(zhf.w0).O0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        iqbVar = null;
                                    }
                                    if (iqbVar == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            iqbVar = gg7.w1(zhf.w0).O0(Long.valueOf(E.k.peer_id.chat_id));
                                        } else {
                                            iqbVar = null;
                                        }
                                    }
                                    if (iqbVar != null) {
                                        z = iqbVar.noforwards;
                                    }
                                    if (x || z) {
                                        z2 = true;
                                    }
                                    x = z2;
                                }
                                if (x) {
                                    PhotoViewer.q0().U1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.q0().U1(null, eVar, null);
                                    PhotoViewer.q0().o1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                pm.u2(message, b0aVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!qiaVar.J) {
                            E.P = true;
                            le4.I(l5.a(zhf.w0).a).a0(I0, E, 0, 0);
                            qiaVar.f(true);
                            ls3.q(i2).y();
                        } else {
                            le4.I(l5.a(zhf.w0).a).g(I0);
                            qiaVar.f(true);
                        }
                        b0aVar.d(true);
                    }
                    if (view instanceof mia) {
                        ((mia) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                q5a q5aVar = (q5a) frameLayout;
                try {
                    if (view instanceof z4a) {
                        z4a z4aVar = (z4a) view;
                        if (!z4aVar.r && (((p99Var = z4aVar.x) == null || !p99Var.a) && i2 != 13 && i2 != 14)) {
                            if (z4aVar.S && (document = z4aVar.d) != null) {
                                if (q5aVar.d0 == 6) {
                                    q5aVar.n(z4aVar, Long.valueOf(document.id), document, z4aVar.s, null);
                                } else {
                                    q5aVar.n(z4aVar, null, document, z4aVar.s, null);
                                }
                            } else {
                                q5aVar.m(z4aVar, z4aVar.e);
                            }
                        } else {
                            q5aVar.j();
                            q5aVar.p(z4aVar, z4aVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            q5aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        q5aVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            q5aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof u4a) {
                        q5aVar.g(i, (u4a) view);
                        if (i2 != 1 && i2 != 11) {
                            q5aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view != null) {
                        view.callOnClick();
                        return;
                    } else {
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
