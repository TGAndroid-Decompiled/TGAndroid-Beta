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
public final class wka extends t99 {
    public final Context c;
    public naa e;
    public int n;
    public final byte r;
    public int s;
    public final zla w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public wka(zla zlaVar, Context context, int i) {
        this.w = zlaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (this.f.size() + this.d.size() != 0) {
            return true;
        }
        return false;
    }

    public final s67 E(int i) {
        if (i < this.d.size()) {
            return (s67) this.d.get(i);
        }
        return (s67) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (!fh3.B(j)) {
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
                tL_messages_search.peer = eVar.getMessagesController().k1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = tL_messages_search.flags;
                    if (i2 == 0) {
                        tL_messages_search.flags = i3 | 4;
                        tL_messages_search.saved_peer_id = eVar.getMessagesController().k1(j2);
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
                        wka wkaVar = wka.this;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                                TLRPC.Message message = messages_messages.messages.get(i5);
                                int i6 = i;
                                if (i6 == 0 || message.id <= i6) {
                                    arrayList.add(new s67(wkaVar.w.y1.getCurrentAccount(), message, false, true));
                                }
                            }
                        }
                        hm.c3(new yha(wkaVar, i4, arrayList, str, (byte) 3));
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
        naa naaVar = this.e;
        if (naaVar != null) {
            hm.r(naaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        zla zlaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    zlaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            uka[] ukaVarArr = zlaVar.n0;
            if (i < ukaVarArr.length) {
                uka ukaVar = ukaVarArr[i];
                if (ukaVar.F == this.r) {
                    ukaVar.w.e(true, z);
                }
                i++;
            } else {
                naa naaVar2 = new naa(this, str, (byte) 8);
                this.e = naaVar2;
                hm.d3(naaVar2, 300L);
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
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = xa9Var.a;
        zla zlaVar = this.w;
        long j = zlaVar.m1;
        SparseArray[] sparseArrayArr = zlaVar.c1;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof tha) {
                tha thaVar = (tha) view;
                s67 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                thaVar.c(E, z3);
                if (zlaVar.F1) {
                    if (s67.B0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.e1()) >= 0) {
                        z4 = true;
                    }
                    thaVar.b(z4, !zlaVar.e1);
                    return;
                }
                thaVar.b(false, !zlaVar.e1);
            }
        } else if (b == 3) {
            if (view instanceof wha) {
                wha whaVar = (wha) view;
                s67 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                whaVar.E = z2;
                whaVar.e();
                whaVar.c0 = E2;
                whaVar.requestLayout();
                if (zlaVar.F1) {
                    if (s67.B0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.e1()) >= 0) {
                        z4 = true;
                    }
                    whaVar.f(z4, !zlaVar.e1);
                    return;
                }
                whaVar.f(false, !zlaVar.e1);
            }
        } else if (b == 4 && (view instanceof pha)) {
            pha phaVar = (pha) view;
            s67 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            phaVar.f(E3, z);
            if (zlaVar.F1) {
                if (s67.B0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.e1()) >= 0) {
                    z4 = true;
                }
                phaVar.e(z4, !zlaVar.e1);
                return;
            }
            phaVar.e(false, !zlaVar.e1);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout yh4Var;
        zla zlaVar = this.w;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            yh4Var = new tha(0, wqbVar, context);
        } else if (b == 4) {
            yh4Var = new yh4(this, context, wqbVar, (byte) 1);
        } else {
            wha whaVar = new wha(0, wqbVar, context);
            whaVar.setDelegate(zlaVar.W1);
            yh4Var = whaVar;
        }
        yh4Var.setLayoutParams(new ja9(-1, -2));
        return new xa9(yh4Var);
    }
}
