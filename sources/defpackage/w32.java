package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w32 extends an9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public t32 P;
    public int Q;
    public int R;
    public int S;
    public final d42 T;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;
    public final ArrayList h = new ArrayList();
    public final SparseIntArray O = new SparseIntArray();

    public w32(d42 d42Var, Context context) {
        this.T = d42Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        int i3;
        if (i >= 0 && i < (i2 = this.S)) {
            int i4 = this.Q;
            if (i == i2 - 1) {
                i3 = this.R;
            } else {
                i3 = 0;
            }
            return i4 + i3;
        }
        return this.Q;
    }

    @Override
    public final int b() {
        int i = this.N;
        d42 d42Var = this.T;
        if (d42Var.O2 == null && (d42Var.n1 instanceof zw1) && !d42Var.L0) {
            return l47.d0(d42Var.Q2).n1.size() + i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i >= this.N) {
            return 1;
        }
        if (i >= this.e && i < this.f) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        TLRPC.Chat chat;
        int i = 0;
        this.N = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.L = -1;
        this.M = -1;
        this.K = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        d42 d42Var = this.T;
        boolean z = true;
        if (d42Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = d42Var.M0;
            if (i2 == 0 || dfe.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || dfe.a(i4, 8192)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || dfe.a(i6, 16384)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || dfe.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || dfe.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || dfe.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = d42Var.n1;
            if (!(eVar instanceof zw1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (d42Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (d42Var.O2 != null) {
                int i14 = d42Var.N2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.N = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.N = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.N = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.N = i + 1;
                        this.s = i;
                    }
                }
            } else {
                TLRPC.User j = ((zw1) eVar).j();
                e eVar2 = this.T.n1;
                if (eVar2 instanceof zw1) {
                    chat = ((zw1) eVar2).e;
                } else {
                    chat = null;
                }
                if (j == null || ((zw1) eVar2).getMessagesController().M1(j.id) <= 0) {
                    z = false;
                }
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (ep7.s1(this.T.Q2).q4.x0.f && ((zw1) this.T.n1).j4 == 0 && d42.y0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                d42 d42Var2 = this.T;
                if (d42Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    ep7.s1(d42Var2.Q2);
                    boolean z2 = g31.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                d42 d42Var3 = this.T;
                if (d42Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (d42Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (d42Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = d42Var3.n1;
                if ((eVar3 instanceof zw1) && ((zw1) eVar3).j4 == 0 && j != null && !z && !j.bot && !bh9.f(d42Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                d42 d42Var4 = this.T;
                if ((d42Var4.S2 || d42Var4.T2) && !z && (chat == null || !dg2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof zw1) && !((zw1) eVar4).a8() && !((zw1) this.T.n1).B()) {
                        zw1 zw1Var = (zw1) this.T.n1;
                        if (zw1Var.j4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = zw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = zw1Var.j();
                                    }
                                    if (l47.v(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.N;
                            this.N = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.O.clear();
        super.f();
    }

    @Override
    public final void t(defpackage.co9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w32.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View t32Var;
        Context context = this.c;
        d42 d42Var = this.T;
        if (i != 0) {
            t32Var = new s32(d42Var, context);
        } else {
            t32Var = new t32(d42Var, context);
        }
        t32Var.setImportantForAccessibility(1);
        t32Var.setFocusable(true);
        t32Var.setLayoutParams(new on9(-2, -1));
        return new co9(t32Var);
    }

    @Override
    public final void y(co9 co9Var) {
    }
}
