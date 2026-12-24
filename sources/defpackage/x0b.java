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
public final class x0b extends to9 {
    public final Context c;
    public aha e;
    public int n;
    public final byte r;
    public int s;
    public final a2b w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public x0b(a2b a2bVar, Context context, int i) {
        this.w = a2bVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final fi7 E(int i) {
        if (i < this.d.size()) {
            return (fi7) this.d.get(i);
        }
        return (fi7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!km3.B(j)) {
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
                tLMethod_messages_search.peer = eVar.getMessagesController().m1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tLMethod_messages_search.flags;
                    if (i2 == 0) {
                        tLMethod_messages_search.flags = i3 | 4;
                        tLMethod_messages_search.saved_peer_id = eVar.getMessagesController().m1(j2);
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
                this.h = eVar.getConnectionsManager().sendRequest(tLMethod_messages_search, new fn7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        aha ahaVar = this.e;
        if (ahaVar != null) {
            cn.r(ahaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        a2b a2bVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    a2bVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            w0b[] w0bVarArr = a2bVar.b0;
            if (i < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i];
                if (w0bVar.y == this.r) {
                    w0bVar.r.e(true, z);
                }
                i++;
            } else {
                aha ahaVar2 = new aha(this, str, (byte) 19);
                this.e = ahaVar2;
                cn.h3(ahaVar2, 300L);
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = vp9Var.a;
        a2b a2bVar = this.w;
        long j = a2bVar.c1;
        SparseArray[] sparseArrayArr = a2bVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof aya) {
                aya ayaVar = (aya) view;
                fi7 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ayaVar.c(E, z3);
                if (a2bVar.r1) {
                    if (fi7.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.i1()) >= 0) {
                        z4 = true;
                    }
                    ayaVar.b(z4, !a2bVar.U0);
                    return;
                }
                ayaVar.b(false, !a2bVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof dya) {
                dya dyaVar = (dya) view;
                fi7 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dyaVar.H = z2;
                dyaVar.e();
                dyaVar.f0 = E2;
                dyaVar.requestLayout();
                if (a2bVar.r1) {
                    if (fi7.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.i1()) >= 0) {
                        z4 = true;
                    }
                    dyaVar.f(z4, !a2bVar.U0);
                    return;
                }
                dyaVar.f(false, !a2bVar.U0);
            }
        } else if (b == 4 && (view instanceof wxa)) {
            wxa wxaVar = (wxa) view;
            fi7 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            wxaVar.f(E3, z);
            if (a2bVar.r1) {
                if (fi7.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.i1()) >= 0) {
                    z4 = true;
                }
                wxaVar.e(z4, !a2bVar.U0);
                return;
            }
            wxaVar.e(false, !a2bVar.U0);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout qp4Var;
        a2b a2bVar = this.w;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            qp4Var = new aya(0, h8cVar, context);
        } else if (b == 4) {
            qp4Var = new qp4(this, context, h8cVar, (byte) 1);
        } else {
            dya dyaVar = new dya(0, h8cVar, context);
            dyaVar.setDelegate(a2bVar.J1);
            qp4Var = dyaVar;
        }
        qp4Var.setLayoutParams(new hp9(-1, -2));
        return new vp9(qp4Var);
    }
}
