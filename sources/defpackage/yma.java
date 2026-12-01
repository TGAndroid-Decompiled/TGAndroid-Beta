package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yma extends pb9 {
    public final Context c;
    public yba e;
    public int n;
    public final byte r;
    public int s;
    public final coa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public yma(coa coaVar, Context context, int i) {
        this.w = coaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final z77 E(int i) {
        if (i < this.d.size()) {
            return (z77) this.d.get(i);
        }
        return (z77) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (!bh3.B(j)) {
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
                final int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList = new ArrayList();
                        yma ymaVar = yma.this;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                                TLRPC.Message message = messages_messages.messages.get(i5);
                                int i6 = i;
                                if (i6 == 0 || message.id <= i6) {
                                    arrayList.add(new z77(ymaVar.w.y1.getCurrentAccount(), message, false, true));
                                }
                            }
                        }
                        gl.d3(new nka((byte) 2, i4, str, ymaVar, arrayList));
                    }
                }, 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        yba ybaVar = this.e;
        if (ybaVar != null) {
            gl.r(ybaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        coa coaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    coaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            wma[] wmaVarArr = coaVar.n0;
            if (i < wmaVarArr.length) {
                wma wmaVar = wmaVarArr[i];
                if (wmaVar.F == this.r) {
                    wmaVar.w.e(true, z);
                }
                i++;
            } else {
                yba ybaVar2 = new yba(this, str, (byte) 11);
                this.e = ybaVar2;
                gl.e3(ybaVar2, 300L);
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
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = vc9Var.a;
        coa coaVar = this.w;
        long j = coaVar.m1;
        SparseArray[] sparseArrayArr = coaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof uja) {
                uja ujaVar = (uja) view;
                z77 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ujaVar.c(E, z3);
                if (coaVar.F1) {
                    if (z77.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.e1()) >= 0) {
                        z4 = true;
                    }
                    ujaVar.b(z4, !coaVar.e1);
                    return;
                }
                ujaVar.b(false, !coaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof xja) {
                xja xjaVar = (xja) view;
                z77 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xjaVar.E = z2;
                xjaVar.e();
                xjaVar.c0 = E2;
                xjaVar.requestLayout();
                if (coaVar.F1) {
                    if (z77.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.e1()) >= 0) {
                        z4 = true;
                    }
                    xjaVar.f(z4, !coaVar.e1);
                    return;
                }
                xjaVar.f(false, !coaVar.e1);
            }
        } else if (b == 4 && (view instanceof qja)) {
            qja qjaVar = (qja) view;
            z77 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            qjaVar.f(E3, z);
            if (coaVar.F1) {
                if (z77.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.e1()) >= 0) {
                    z4 = true;
                }
                qjaVar.e(z4, !coaVar.e1);
                return;
            }
            qjaVar.e(false, !coaVar.e1);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        FrameLayout ti4Var;
        coa coaVar = this.w;
        vsb vsbVar = coaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            ti4Var = new uja(0, vsbVar, context);
        } else if (b == 4) {
            ti4Var = new ti4(this, context, vsbVar, (byte) 1);
        } else {
            xja xjaVar = new xja(0, vsbVar, context);
            xjaVar.setDelegate(coaVar.W1);
            ti4Var = xjaVar;
        }
        ti4Var.setLayoutParams(new hc9(-1, -2));
        return new vc9(ti4Var);
    }
}
