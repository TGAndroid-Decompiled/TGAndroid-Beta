package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yoa extends sd9 {
    public final Context c;
    public r3a e;
    public int n;
    public final byte r;
    public int s;
    public final bqa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public yoa(bqa bqaVar, Context context, int i) {
        this.w = bqaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final e97 E(int i) {
        if (i < this.d.size()) {
            return (e97) this.d.get(i);
        }
        return (e97) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (!uh3.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.limit = 50;
                tL_messages_search.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
                } else if (b == 3) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
                } else if (b == 4) {
                    tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
                }
                tL_messages_search.q = str;
                tL_messages_search.peer = eVar.getMessagesController().j1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tL_messages_search.flags;
                    if (i2 == 0) {
                        tL_messages_search.flags = i3 | 4;
                        tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
                    } else {
                        tL_messages_search.flags = i3 | 2;
                        tL_messages_search.top_msg_id = (int) j2;
                    }
                }
                if (tL_messages_search.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new ae7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        r3a r3aVar = this.e;
        if (r3aVar != null) {
            pl.r(r3aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        bqa bqaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    bqaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            xoa[] xoaVarArr = bqaVar.n0;
            if (i < xoaVarArr.length) {
                xoa xoaVar = xoaVarArr[i];
                if (xoaVar.F == this.r) {
                    xoaVar.w.e(true, z);
                }
                i++;
            } else {
                r3a r3aVar2 = new r3a(this, str, (byte) 22);
                this.e = r3aVar2;
                pl.f3(r3aVar2, 300L);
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = ue9Var.a;
        bqa bqaVar = this.w;
        long j = bqaVar.m1;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                e97 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                vlaVar.c(E, z3);
                if (bqaVar.F1) {
                    if (e97.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.f1()) >= 0) {
                        z4 = true;
                    }
                    vlaVar.b(z4, !bqaVar.e1);
                    return;
                }
                vlaVar.b(false, !bqaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof yla) {
                yla ylaVar = (yla) view;
                e97 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ylaVar.E = z2;
                ylaVar.e();
                ylaVar.c0 = E2;
                ylaVar.requestLayout();
                if (bqaVar.F1) {
                    if (e97.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.f1()) >= 0) {
                        z4 = true;
                    }
                    ylaVar.f(z4, !bqaVar.e1);
                    return;
                }
                ylaVar.f(false, !bqaVar.e1);
            }
        } else if (b == 4 && (view instanceof qla)) {
            qla qlaVar = (qla) view;
            e97 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            qlaVar.f(E3, z);
            if (bqaVar.F1) {
                if (e97.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.f1()) >= 0) {
                    z4 = true;
                }
                qlaVar.e(z4, !bqaVar.e1);
                return;
            }
            qlaVar.e(false, !bqaVar.e1);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout yj4Var;
        bqa bqaVar = this.w;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            yj4Var = new vla(0, hvbVar, context);
        } else if (b == 4) {
            yj4Var = new yj4(this, context, hvbVar, (byte) 1);
        } else {
            yla ylaVar = new yla(0, hvbVar, context);
            ylaVar.setDelegate(bqaVar.Y1);
            yj4Var = ylaVar;
        }
        yj4Var.setLayoutParams(new ge9(-1, -2));
        return new ue9(yj4Var);
    }
}
