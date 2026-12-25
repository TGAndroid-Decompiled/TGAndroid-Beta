package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.e;
public final class xza extends tn9 {
    public final Context c;
    public yka e;
    public int n;
    public final byte r;
    public int s;
    public final a1b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public xza(a1b a1bVar, Context context, int i) {
        this.w = a1bVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final qh7 E(int i) {
        if (i < this.d.size()) {
            return (qh7) this.d.get(i);
        }
        return (qh7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!im3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                tLMethod_messages_search.limit = 50;
                tLMethod_messages_search.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (b == 3) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (b == 4) {
                    tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                }
                tLMethod_messages_search.q = str;
                tLMethod_messages_search.peer = eVar.getMessagesController().n1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tLMethod_messages_search.flags;
                    if (i2 == 0) {
                        tLMethod_messages_search.flags = i3 | 4;
                        tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().n1(j2);
                    } else {
                        tLMethod_messages_search.flags = i3 | 2;
                        tLMethod_messages_search.top_msg_id = (int) j2;
                    }
                }
                if (tLMethod_messages_search.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new qm7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        yka ykaVar = this.e;
        if (ykaVar != null) {
            cn.r(ykaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        a1b a1bVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    a1bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            wza[] wzaVarArr = a1bVar.b0;
            if (i < wzaVarArr.length) {
                wza wzaVar = wzaVarArr[i];
                if (wzaVar.y == this.r) {
                    wzaVar.r.e(true, z);
                }
                i++;
            } else {
                yka ykaVar2 = new yka(this, str, (byte) 15);
                this.e = ykaVar2;
                cn.h3(ykaVar2, 300L);
                return;
            }
        }
    }

    @Override
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        if (size2 != 0) {
            return size + size2;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        return 24;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = vo9Var.a;
        a1b a1bVar = this.w;
        long j = a1bVar.c1;
        SparseArray[] sparseArrayArr = a1bVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof zwa) {
                zwa zwaVar = (zwa) view;
                qh7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zwaVar.c(E, z3);
                if (a1bVar.r1) {
                    if (qh7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.i1()) >= 0) {
                        z4 = true;
                    }
                    zwaVar.b(z4, !a1bVar.U0);
                    return;
                }
                zwaVar.b(false, !a1bVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof cxa) {
                cxa cxaVar = (cxa) view;
                qh7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cxaVar.H = z2;
                cxaVar.e();
                cxaVar.f0 = E2;
                cxaVar.requestLayout();
                if (a1bVar.r1) {
                    if (qh7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.i1()) >= 0) {
                        z4 = true;
                    }
                    cxaVar.f(z4, !a1bVar.U0);
                    return;
                }
                cxaVar.f(false, !a1bVar.U0);
            }
        } else if (b == 4 && (view instanceof vwa)) {
            vwa vwaVar = (vwa) view;
            qh7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            vwaVar.f(E3, z);
            if (a1bVar.r1) {
                if (qh7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.i1()) >= 0) {
                    z4 = true;
                }
                vwaVar.e(z4, !a1bVar.U0);
                return;
            }
            vwaVar.e(false, !a1bVar.U0);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout op4Var;
        a1b a1bVar = this.w;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            op4Var = new zwa(0, z6cVar, context);
        } else if (b == 4) {
            op4Var = new op4(this, context, z6cVar, (byte) 1);
        } else {
            cxa cxaVar = new cxa(0, z6cVar, context);
            cxaVar.setDelegate(a1bVar.J1);
            op4Var = cxaVar;
        }
        op4Var.setLayoutParams(new ho9(-1, -2));
        return new vo9(op4Var);
    }
}
