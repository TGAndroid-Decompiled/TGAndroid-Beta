package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class xka extends qb9 {
    public final Context c;
    public s2a e;
    public int n;
    public final byte r;
    public int s;
    public final tla w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    public xka(tla tlaVar, Context context, int i) {
        this.w = tlaVar;
        this.c = context;
        this.r = i;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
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

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (!nth.B(j)) {
            if (this.h != 0) {
                eVar.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
            }
            if (str != null && str.length() != 0) {
                lee leeVar = new lee();
                leeVar.limit = 50;
                leeVar.offset_id = i;
                byte b = this.r;
                if (b == 1) {
                    leeVar.filter = new TLObject();
                } else if (b == 3) {
                    leeVar.filter = new TLObject();
                } else if (b == 4) {
                    leeVar.filter = new TLObject();
                }
                leeVar.q = str;
                leeVar.peer = eVar.getMessagesController().n1(j);
                if (j2 != 0) {
                    int i2 = (j > eVar.getUserConfig().e() ? 1 : (j == eVar.getUserConfig().e() ? 0 : -1));
                    int i3 = leeVar.flags;
                    if (i2 == 0) {
                        leeVar.flags = i3 | 4;
                        leeVar.saved_peer_id = eVar.getMessagesController().n1(j2);
                    } else {
                        leeVar.flags = i3 | 2;
                        leeVar.top_msg_id = (int) j2;
                    }
                }
                if (leeVar.peer == null) {
                    return;
                }
                int i4 = this.n + 1;
                this.n = i4;
                this.s++;
                this.h = eVar.getConnectionsManager().sendRequest(leeVar, new uc7(this, i, i4, str, (byte) 1), 2);
                eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
                return;
            }
            this.f.clear();
            this.n = 0;
            f();
        }
    }

    public final void G(String str, boolean z) {
        s2a s2aVar = this.e;
        if (s2aVar != null) {
            pm.r(s2aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        tla tlaVar = this.w;
        if (isEmpty) {
            if (!this.d.isEmpty() || !this.f.isEmpty() || this.s != 0) {
                this.d.clear();
                this.f.clear();
                if (this.h != 0) {
                    tlaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                    this.h = 0;
                    this.s--;
                    return;
                }
                return;
            }
            return;
        }
        while (true) {
            wka[] wkaVarArr = tlaVar.b0;
            if (i < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i];
                if (wkaVar.y == this.r) {
                    wkaVar.r.e(true, z);
                }
                i++;
            } else {
                s2a s2aVar2 = new s2a(this, str, (byte) 19);
                this.e = s2aVar2;
                pm.i3(s2aVar2, 300L);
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
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        boolean z3;
        char c3;
        View view = rc9Var.a;
        tla tlaVar = this.w;
        long j = tlaVar.c1;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        boolean z4 = false;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof qia) {
                qia qiaVar = (qia) view;
                z77 E = E(i);
                if (i != b() - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qiaVar.c(E, z3);
                if (tlaVar.r1) {
                    if (z77.E0(E.k) == j) {
                        c3 = 0;
                    } else {
                        c3 = 1;
                    }
                    if (sparseArrayArr[c3].indexOfKey(E.j1()) >= 0) {
                        z4 = true;
                    }
                    qiaVar.b(z4, !tlaVar.U0);
                    return;
                }
                qiaVar.b(false, !tlaVar.U0);
            }
        } else if (b == 3) {
            if (view instanceof tia) {
                tia tiaVar = (tia) view;
                z77 E2 = E(i);
                if (i != b() - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tiaVar.H = z2;
                tiaVar.e();
                tiaVar.f0 = E2;
                tiaVar.requestLayout();
                if (tlaVar.r1) {
                    if (z77.E0(E2.k) == j) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    if (sparseArrayArr[c2].indexOfKey(E2.j1()) >= 0) {
                        z4 = true;
                    }
                    tiaVar.f(z4, !tlaVar.U0);
                    return;
                }
                tiaVar.f(false, !tlaVar.U0);
            }
        } else if (b == 4 && (view instanceof mia)) {
            mia miaVar = (mia) view;
            z77 E3 = E(i);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            miaVar.f(E3, z);
            if (tlaVar.r1) {
                if (z77.E0(E3.k) == j) {
                    c = 0;
                } else {
                    c = 1;
                }
                if (sparseArrayArr[c].indexOfKey(E3.j1()) >= 0) {
                    z4 = true;
                }
                miaVar.e(z4, !tlaVar.U0);
                return;
            }
            miaVar.e(false, !tlaVar.U0);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout cj4Var;
        tla tlaVar = this.w;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            cj4Var = new qia(0, wueVar, context);
        } else if (b == 4) {
            cj4Var = new cj4(this, context, wueVar, (byte) 2);
        } else {
            tia tiaVar = new tia(0, wueVar, context);
            tiaVar.setDelegate(tlaVar.J1);
            cj4Var = tiaVar;
        }
        cj4Var.setLayoutParams(new dc9(-1, -2));
        return new rc9(cj4Var);
    }
}
