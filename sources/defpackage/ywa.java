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
public final class ywa extends no9 {
    public int K;
    public xwa L;
    public int N;
    public final bxa O;
    public final Context c;
    public final wwa e;
    public vwa f;
    public vwa h;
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

    public ywa(bxa bxaVar, Context context) {
        this.O = bxaVar;
        this.c = context;
        ?? odaVar = new oda(false);
        this.e = odaVar;
        odaVar.a = new g9a(this, (byte) 4);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        vwa vwaVar = this.h;
        if (vwaVar != null) {
            an.r(vwaVar);
            this.h = null;
        }
        this.d.clear();
        this.e.f(null, null);
        this.e.g(null, true, true, true, true, 0L, false, 0, 0);
        f();
        this.O.z0(true);
        if (TextUtils.isEmpty(str)) {
            this.O.D0();
            this.r = -1;
            this.M = false;
        } else {
            this.M = true;
            int i = this.r + 1;
            this.r = i;
            this.O.K1.e(true, true);
            jv3 jv3Var = Utilities.g;
            vwa vwaVar2 = new vwa(this, str, i, (byte) 0);
            this.f = vwaVar2;
            jv3Var.c(vwaVar2, 300L);
        }
        this.O.z0(false);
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
            bxa bxaVar = this.O;
            if (bxaVar.y2.size() > 0) {
                int i2 = this.K;
                int i3 = i2 + 1;
                this.K = i3;
                this.y = i2;
                this.I = i3;
                this.K = bxaVar.y2.size() + i3;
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
    public final void t(pp9 pp9Var, int i) {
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
        bxa bxaVar = this.O;
        fv6 fv6Var = bxaVar.O1;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((oo9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        wwa wwaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (isEmpty) {
            int i3 = this.I;
            if (i3 >= 0 && i >= i3) {
                TLObject tLObject3 = ((xr3) bxaVar.y2.get(i - i3)).a;
                if (tLObject3 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject3;
                    j3 = user.id;
                    m = b03.m(0, user.first_name, user.last_name);
                } else if (tLObject3 instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject3;
                    j3 = -chat.id;
                    m = chat.title;
                } else {
                    if (tLObject3 instanceof TLRPC.TL_encryptedChat) {
                        tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject3;
                        TLRPC.User b2 = kq7.w1(bxaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                        if (b2 != null) {
                            j3 = b2.id;
                            m = b03.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    j3 = 0;
                }
                String str4 = wwaVar.c;
                if (!TextUtils.isEmpty(str4) && m != null && (C12 = an.C1(m.toString(), str4)) != -1) {
                    ?? spannableStringBuilder = new SpannableStringBuilder(m);
                    spannableStringBuilder.setSpan(new zw4(ord.k6, bxaVar.K0), C12, str4.length() + C12, 33);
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
            if (view instanceof pc9) {
                pc9 pc9Var = (pc9) view;
                pc9Var.t(tLObject, tL_encryptedChat, str3, null, false, false);
                if (i < b() - 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pc9Var.P = z4;
                return;
            }
            String str5 = str3;
            if (view instanceof exa) {
                exa exaVar = (exa) view;
                if (fv6Var.h(j3) >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                exaVar.c(j3, z3, str5);
                return;
            }
            return;
        }
        int i4 = i - 1;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        if (i4 < size) {
            qwa qwaVar = (qwa) arrayList.get(i4);
            j2 = qwaVar.a.id;
            str2 = qwaVar.d;
        } else {
            i4 -= arrayList.size();
            tLObject2 = (TLObject) wwaVar.d.get(i4);
            if (tLObject2 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject2;
                j = user2.id;
                str = b03.m(0, user2.first_name, user2.last_name);
            } else {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                j = -chat2.id;
                str = chat2.title;
            }
            String str6 = wwaVar.c;
            if (!TextUtils.isEmpty(str6) && str != null && (C1 = an.C1(str.toString(), str6)) != -1) {
                ?? spannableStringBuilder2 = new SpannableStringBuilder(str);
                spannableStringBuilder2.setSpan(new zw4(ord.k6, bxaVar.K0), C1, str6.length() + C1, 33);
                str2 = spannableStringBuilder2;
            } else {
                str2 = str;
            }
            j2 = j;
        }
        TLObject tLObject4 = tLObject2;
        if (view instanceof pc9) {
            pc9 pc9Var2 = (pc9) view;
            pc9Var2.t(tLObject4, null, str2, null, false, false);
            if (i4 < b() - 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            pc9Var2.P = z2;
            return;
        }
        String str7 = str2;
        if (view instanceof exa) {
            exa exaVar2 = (exa) view;
            if (fv6Var.h(j2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            exaVar2.c(j2, z, str7);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        mh5 mh5Var;
        esd esdVar;
        float f;
        bxa bxaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = new View(context);
                            if (bxaVar.b2 && bxaVar.i2[1] != null) {
                                f = 109.0f;
                            } else {
                                f = 56.0f;
                            }
                            view.setLayoutParams(new bp9(-1, an.M(f)));
                            mh5Var = view;
                        } else {
                            View exaVar = new exa(0, bxaVar.K0, context);
                            exaVar.setLayoutParams(new bp9(-1, an.M(100.0f)));
                            mh5Var = exaVar;
                        }
                    } else {
                        esdVar = new u79((byte) 7, context, this);
                    }
                } else {
                    mh5 mh5Var2 = new mh5(context, bxaVar.K0);
                    mh5Var2.setTextColor(ord.Z6);
                    qsd.h(ord.Y6, bxaVar.K0, mh5Var2);
                    mh5Var2.setText(qo6.M0(2131745934, null));
                    mh5Var = mh5Var2;
                }
            } else {
                esd esdVar2 = new esd(context, bxaVar.K0, (byte) 11);
                esdVar2.setItemAnimator(null);
                esdVar2.setLayoutAnimation(null);
                yt ytVar = new yt((byte) 17);
                ytVar.i1(0);
                esdVar2.setLayoutManager(ytVar);
                xwa xwaVar = new xwa(this, context, bxaVar.a, bxaVar.K0);
                this.L = xwaVar;
                esdVar2.setAdapter(xwaVar);
                esdVar2.setOnItemClickListener(new ig9(this, (byte) 10));
                esdVar = esdVar2;
            }
            mh5Var = esdVar;
        } else {
            pc9 pc9Var = new pc9(context, bxaVar.K0);
            pc9Var.I0 = true;
            pc9Var.p0 = true;
            mh5Var = pc9Var;
        }
        return new pp9(mh5Var);
    }
}
