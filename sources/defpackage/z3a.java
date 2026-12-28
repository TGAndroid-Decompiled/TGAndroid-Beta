package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class z3a implements ye9 {
    public final byte a;
    public final int b;
    public final FrameLayout c;

    public z3a(FrameLayout frameLayout, int i, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = i;
    }

    @Override
    public final void f(int i, View view) {
        boolean z;
        tub tubVar;
        id9 id9Var;
        TLRPC.Document document;
        byte b = this.a;
        int i2 = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) frameLayout;
                e eVar = e4aVar.K;
                vc vcVar = e4aVar.c;
                xa7 E = vcVar.E(i);
                if (E != null) {
                    boolean z2 = false;
                    if (e4aVar.M.q()) {
                        e4aVar.M.i(E, view, 0);
                        nl4 nl4Var = e4aVar.N;
                        int j1 = E.j1();
                        nl4Var.a = xa7.E0(E.k);
                        nl4Var.b = j1;
                        vcVar.g(i);
                        if (!e4aVar.M.q()) {
                            vcVar.m(0, ((e4a) vcVar.d).r);
                            return;
                        }
                        return;
                    }
                    if (view instanceof b4a) {
                        hna hnaVar = ((b4a) view).a;
                        xa7 message = hnaVar.getMessage();
                        TLRPC.Document I0 = message.I0();
                        if (hnaVar.K) {
                            if (!message.t4() && !xa7.e5(message.k)) {
                                boolean x = message.x();
                                if (!x) {
                                    TLRPC.Message message2 = message.k;
                                    if (message2 != null && message2.noforwards) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (E.k.peer_id.channel_id != 0) {
                                        tubVar = gj7.w1(b6f.w0).O0(Long.valueOf(E.k.peer_id.channel_id));
                                    } else {
                                        tubVar = null;
                                    }
                                    if (tubVar == null) {
                                        if (E.k.peer_id.chat_id != 0) {
                                            tubVar = gj7.w1(b6f.w0).O0(Long.valueOf(E.k.peer_id.chat_id));
                                        } else {
                                            tubVar = null;
                                        }
                                    }
                                    if (tubVar != null) {
                                        z = tubVar.noforwards;
                                    }
                                    if (x || z) {
                                        z2 = true;
                                    }
                                    x = z2;
                                }
                                if (x) {
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(message);
                                    PhotoViewer.s0().U1(null, eVar, null);
                                    PhotoViewer.s0().o1(arrayList, 0, 0L, 0L, 0L, new Object());
                                    return;
                                }
                                nm.u2(message, e4aVar.J, eVar);
                            } else {
                                MediaController.x().Q(message);
                                return;
                            }
                        } else if (!hnaVar.J) {
                            E.P = true;
                            og4.I(j5.a(b6f.w0).a).a0(I0, E, 0, 0);
                            hnaVar.f(true);
                            au3.q(i2).y();
                        } else {
                            og4.I(j5.a(b6f.w0).a).g(I0);
                            hnaVar.f(true);
                        }
                        e4aVar.d(true);
                    }
                    if (view instanceof dna) {
                        ((dna) view).a();
                        return;
                    }
                    return;
                }
                return;
            default:
                v9a v9aVar = (v9a) frameLayout;
                try {
                    if (view instanceof f9a) {
                        f9a f9aVar = (f9a) view;
                        if (!f9aVar.r && (((id9Var = f9aVar.x) == null || !id9Var.a) && i2 != 13 && i2 != 14)) {
                            if (f9aVar.S && (document = f9aVar.d) != null) {
                                if (v9aVar.d0 == 6) {
                                    v9aVar.n(f9aVar, Long.valueOf(document.id), document, f9aVar.s, null);
                                } else {
                                    v9aVar.n(f9aVar, null, document, f9aVar.s, null);
                                }
                            } else {
                                v9aVar.m(f9aVar, f9aVar.e);
                            }
                        } else {
                            v9aVar.j();
                            v9aVar.p(f9aVar, f9aVar.x);
                        }
                        if (i2 != 1 && i2 != 11) {
                            v9aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof ImageView) {
                        v9aVar.m(view, null);
                        if (i2 != 1 && i2 != 11) {
                            v9aVar.performHapticFeedback(3, 1);
                        } else {
                            return;
                        }
                    } else if (view instanceof a9a) {
                        v9aVar.g(i, (a9a) view);
                        if (i2 != 1 && i2 != 11) {
                            v9aVar.performHapticFeedback(3, 1);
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
