package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yha extends qb9 {
    public int K;
    public xha L;
    public int N;
    public final bia O;
    public final Context c;
    public final wha e;
    public vha f;
    public vha h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public boolean M = false;

    public yha(bia biaVar, Context context) {
        this.O = biaVar;
        this.c = context;
        ?? sz9Var = new sz9(false);
        this.e = sz9Var;
        sz9Var.a = new m59(this, (byte) 12);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 1 && i != 4) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        if (str != null && str.equals(this.n)) {
            return;
        }
        this.n = str;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        vha vhaVar = this.h;
        if (vhaVar != null) {
            pm.r(vhaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.O.y0(true);
        if (TextUtils.isEmpty(str)) {
            this.O.C0();
            this.r = -1;
            this.M = false;
        } else {
            this.M = true;
            int i = this.r + 1;
            this.r = i;
            this.O.K1.e(true, true);
            tq3 tq3Var = Utilities.g;
            vha vhaVar2 = new vha(this, str, i, (byte) 0);
            this.f = vhaVar2;
            tq3Var.c(vhaVar2, 300L);
        }
        this.O.y0(false);
    }

    @Override
    public final int b() {
        this.K = 0;
        this.x = -1;
        this.y = -1;
        this.I = -1;
        this.J = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.K;
        if (isEmpty) {
            this.H = i;
            this.K = i + 2;
            this.x = i + 1;
            bia biaVar = this.O;
            if (biaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = biaVar.y2.size() + i3;
            }
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.J = i4;
            this.N = i5;
            return i5;
        }
        int i6 = i + 1;
        this.K = i6;
        this.H = i;
        int size = this.e.d.size() + this.d.size() + i6;
        this.K = size;
        if (size == 1) {
            this.H = -1;
            this.K = 0;
            this.N = 0;
            return 0;
        }
        int i7 = size + 1;
        this.K = i7;
        this.J = size;
        this.N = i7;
        return i7;
    }

    @Override
    public final int d(int i) {
        if (i == this.J) {
            return 4;
        }
        if (i == this.H) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        if (TextUtils.isEmpty(this.n)) {
            return 0;
        }
        return 5;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int C12;
        bia biaVar = this.O;
        bm6 bm6Var = biaVar.O1;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((rb9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        wha whaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((hn3) biaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject3;
                    j3 = s8dVar.id;
                    m = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                } else if (tLObject3 instanceof iqb) {
                    iqb iqbVar = (iqb) tLObject3;
                    j3 = -iqbVar.id;
                    m = iqbVar.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        s8d b2 = gg7.w1(biaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (b2 != null) {
                            j3 = b2.id;
                            m = uv2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = whaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = pm.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new nq4(ave.k6, biaVar.K0), C12, str4.length() + C12, 33);
                    tLObject = tLObject3;
                    str3 = spannableStringBuilder;
                } else {
                    tLObject = tLObject3;
                    str3 = m;
                }
                tL_encryptedChat = tL_encryptedChat2;
            } else {
                tLObject = null;
                str3 = null;
                tL_encryptedChat = null;
                j3 = 0;
            }
            if (view instanceof f09) {
                f09 f09Var = (f09) view;
                f09Var.v(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                f09Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof eia) {
                eia eiaVar = (eia) view;
                if (bm6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                eiaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            rha rhaVar = (rha) arrayList.get(i4);
            j2 = rhaVar.a.id;
            str2 = rhaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) whaVar.d.get(i4);
            if (tLObject2 instanceof s8d) {
                s8d s8dVar2 = (s8d) tLObject2;
                j = s8dVar2.id;
                str = uv2.m(0, s8dVar2.first_name, s8dVar2.last_name);
            } else {
                iqb iqbVar2 = (iqb) tLObject2;
                j = -iqbVar2.id;
                str = iqbVar2.title;
            }
            String str6 = whaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = pm.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new nq4(ave.k6, biaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof f09) {
            f09 f09Var2 = (f09) view;
            f09Var2.v(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            f09Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof eia) {
            eia eiaVar2 = (eia) view;
            if (bm6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            eiaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        pve pveVar;
        float f;
        bia biaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (biaVar.b2 && biaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new dc9(-1, pm.M(f)));
                            qa5Var = view;
                        } else {
                            View eiaVar = new eia(0, biaVar.K0, context);
                            eiaVar.setLayoutParams(new dc9(-1, pm.M(100.0f)));
                            qa5Var = eiaVar;
                        }
                    } else {
                        pveVar = new ti8((byte) 10, context, this);
                    }
                } else {
                    qa5 qa5Var2 = new qa5(context, biaVar.K0);
                    qa5Var2.setTextColor(ave.Z6);
                    bwe.h(ave.Y6, biaVar.K0, qa5Var2);
                    qa5Var2.setText(rf6.M0(2131745901, null));
                    qa5Var = qa5Var2;
                }
            } else {
                pve pveVar2 = new pve(context, biaVar.K0, (byte) 11);
                pveVar2.setItemAnimator(null);
                pveVar2.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 17);
                ntVar.i1(0);
                pveVar2.setLayoutManager(ntVar);
                xha xhaVar = new xha(this, context, biaVar.a, biaVar.K0);
                this.L = xhaVar;
                pveVar2.setAdapter(xhaVar);
                pveVar2.setOnItemClickListener(new t39(this, (byte) 10));
                pveVar = pveVar2;
            }
            qa5Var = pveVar;
        } else {
            f09 f09Var = new f09(context, biaVar.K0);
            f09Var.I0 = true;
            f09Var.p0 = true;
            qa5Var = f09Var;
        }
        return new rc9(qa5Var);
    }
}
