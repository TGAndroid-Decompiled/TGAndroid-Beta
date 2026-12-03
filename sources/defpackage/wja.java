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
public final class wja extends lc9 {
    public int H;
    public vja I;
    public int K;
    public final zja L;
    public final Context c;
    public final uja e;
    public tja f;
    public tja h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public boolean J = false;

    public wja(zja zjaVar, Context context) {
        this.L = zjaVar;
        this.c = context;
        ?? c1aVar = new c1a(false);
        this.e = c1aVar;
        c1aVar.a = new gw8(this, (byte) 13);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        tja tjaVar = this.h;
        if (tjaVar != null) {
            pl.r(tjaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.L.y0(true);
        if (TextUtils.isEmpty(str)) {
            this.L.C0();
            this.r = -1;
            this.J = false;
        } else {
            this.J = true;
            int i = this.r + 1;
            this.r = i;
            this.L.H1.e(true, true);
            vq3 vq3Var = Utilities.g;
            tja tjaVar2 = new tja(this, str, i, (byte) 0);
            this.f = tjaVar2;
            vq3Var.c(tjaVar2, 300L);
        }
        this.L.y0(false);
    }

    @Override
    public final int b() {
        this.H = 0;
        this.x = -1;
        this.y = -1;
        this.F = -1;
        this.G = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.H;
        if (isEmpty) {
            this.E = i;
            this.H = i + 2;
            this.x = i + 1;
            zja zjaVar = this.L;
            if (zjaVar.v2.size() > 0) {
                int i2 = this.H;
                int i3 = i2 + 1;
                this.H = i3;
                this.y = i2;
                this.F = i3;
                this.H = zjaVar.v2.size() + i3;
            }
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.G = i4;
            this.K = i5;
            return i5;
        }
        int i6 = i + 1;
        this.H = i6;
        this.E = i;
        int size = this.e.d.size() + this.d.size() + i6;
        this.H = size;
        if (size == 1) {
            this.E = -1;
            this.H = 0;
            this.K = 0;
            return 0;
        }
        int i7 = size + 1;
        this.H = i7;
        this.G = size;
        this.K = i7;
        return i7;
    }

    @Override
    public final int d(int i) {
        if (i == this.G) {
            return 4;
        }
        if (i == this.E) {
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
    public final void t(pd9 pd9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int A1;
        boolean z;
        boolean z2;
        TLObject tLObject;
        String str3;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        boolean z3;
        boolean z4;
        int A12;
        zja zjaVar = this.L;
        bm6 bm6Var = zjaVar.L1;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((mc9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        uja ujaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.F;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((qn3) zjaVar.v2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = jx2.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User X1 = ah7.s1(zjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                        if (X1 != null) {
                            j3 = X1.id;
                            m = jx2.m(0, X1.first_name, X1.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = ujaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (A12 = pl.A1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new br4(wtb.q6, zjaVar.H0), A12, str4.length() + A12, 33);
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
            if (view instanceof m09) {
                m09 m09Var = (m09) view;
                m09Var.y(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                m09Var.N = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof cka) {
                cka ckaVar = (cka) view;
                if (bm6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ckaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            oja ojaVar = (oja) arrayList.get(i4);
            j2 = ojaVar.a.id;
            str2 = ojaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) ujaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = jx2.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = ujaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (A1 = pl.A1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new br4(wtb.q6, zjaVar.H0), A1, str6.length() + A1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof m09) {
            m09 m09Var2 = (m09) view;
            m09Var2.y(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            m09Var2.N = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof cka) {
            cka ckaVar2 = (cka) view;
            if (bm6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            ckaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        i95 i95Var;
        mub mubVar;
        float f;
        zja zjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new bd9(-1, pl.M(f)));
                            i95Var = view;
                        } else {
                            View ckaVar = new cka(0, zjaVar.H0, context);
                            ckaVar.setLayoutParams(new bd9(-1, pl.M(100.0f)));
                            i95Var = ckaVar;
                        }
                    } else {
                        mubVar = new yv8((byte) 6, context, this);
                    }
                } else {
                    i95 i95Var2 = new i95(context, zjaVar.H0);
                    i95Var2.setTextColor(wtb.f7);
                    uub.h(wtb.e7, zjaVar.H0, i95Var2);
                    i95Var2.setText(qf6.M0(2131746084, null));
                    i95Var = i95Var2;
                }
            } else {
                mub mubVar2 = new mub(context, zjaVar.H0, (byte) 11);
                mubVar2.setItemAnimator(null);
                mubVar2.setLayoutAnimation(null);
                ms msVar = new ms((byte) 17);
                msVar.i1(0);
                mubVar2.setLayoutManager(msVar);
                vja vjaVar = new vja(this, context, zjaVar.a, zjaVar.H0);
                this.I = vjaVar;
                mubVar2.setAdapter(vjaVar);
                mubVar2.setOnItemClickListener(new d99(this, (byte) 8));
                mubVar = mubVar2;
            }
            i95Var = mubVar;
        } else {
            m09 m09Var = new m09(context, zjaVar.H0);
            m09Var.G0 = true;
            m09Var.n0 = true;
            i95Var = m09Var;
        }
        return new pd9(i95Var);
    }
}
