package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yg5 extends kd9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final ah5 J;
    public final Context c;
    public final u2a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public yg5(ah5 ah5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = ah5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        nx2 contactsController = ah5Var.getContactsController();
        boolean z = ah5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ah5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ah5Var.Q || ah5Var.P || z) {
            ArrayList arrayList2 = ah5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (ai3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ah5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !ijc.z(X1) && !ijc.D(X1) && !ijc.v(X1) && !ijc.C(dialog.id) && !qh7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (ai3.y(dialog2.id) && (M0 = ah5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!se2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new Object());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = tg5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = tg5.a(tLObject2);
                    if (TextUtils.isEmpty(a2)) {
                        substring2 = "";
                    } else {
                        substring2 = a2.substring(0, 1);
                    }
                    if (substring.equals(substring2)) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = tg5.a(tLObject2);
                arrayList3.add(i4, new zg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        u2a u2aVar = new u2a(false);
        this.f = u2aVar;
        u2aVar.a = new d45(this, (byte) 8);
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof jh5) {
            ((jh5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 0) {
            ah5 ah5Var = this.J;
            if (ah5Var.K != null) {
                View view = ef9Var.a;
                if (view instanceof jh5) {
                    Object object = ((jh5) view).getObject();
                    if ((object instanceof TLRPC.User) && ah5Var.K.h(((TLRPC.User) object).id) >= 0) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        String str;
        String str2;
        if (!this.n && i >= this.F) {
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i2 = this.F;
            if (i < size + i2) {
                TLObject tLObject = (TLObject) arrayList.get(i - i2);
                if (tLObject instanceof zg5) {
                    return ((zg5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (fg6.b0 == 1) {
                    if (!TextUtils.isEmpty(str)) {
                        return str.substring(0, 1).toUpperCase();
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        return str2.substring(0, 1).toUpperCase();
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    return str2.substring(0, 1).toUpperCase();
                } else {
                    if (!TextUtils.isEmpty(str)) {
                        return str.substring(0, 1).toUpperCase();
                    }
                }
                return "";
            }
            return null;
        }
        return null;
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        boolean z;
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        u2a u2aVar = this.f;
        ah5 ah5Var = this.J;
        if (!ah5Var.P && !ah5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        u2aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            ar3 ar3Var = Utilities.g;
            wg5 wg5Var = new wg5(this, str, (byte) 0);
            this.h = wg5Var;
            ar3Var.c(wg5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        ah5 ah5Var = this.J;
        long j = ah5Var.I;
        long j2 = ah5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            u2a u2aVar = this.f;
            int size2 = u2aVar.d.size();
            int size3 = u2aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ah5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ah5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ah5Var.X) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.E = i4;
        } else {
            this.w = i;
        }
        this.F = i;
        int size4 = this.r.size() + i;
        if (ah5Var.S) {
            if (j2 != 0) {
                boolean y = se2.y(3, ah5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ah5Var.getMessagesController().M0(Long.valueOf(j));
                if (se2.y(3, M0) && !se2.t0(M0)) {
                    r0 = 2;
                } else {
                    r0 = 0;
                }
                this.G = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.G = 0;
                z = false;
            }
            if (z) {
                this.F++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.H = 0;
            size4++;
        }
        this.I = size4;
        return size4;
    }

    @Override
    public final int d(int i) {
        if (this.n) {
            if (i == this.f.d.size() + this.d.size()) {
                return 0;
            }
            return 1;
        } else if (i != this.x) {
            if (i != this.s) {
                if (i != this.y && i != this.E) {
                    if (this.G != 0 && i == 0) {
                        return 2;
                    }
                    if (this.H == i) {
                        return 3;
                    }
                    int i2 = i - this.F;
                    if (i2 >= 0) {
                        ArrayList arrayList = this.r;
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof zg5)) {
                            return 0;
                        }
                        return 1;
                    }
                    return 1;
                }
                return 1;
            }
            return 0;
        } else {
            return 2;
        }
    }

    @Override
    public final void f() {
        super.f();
        this.J.w0();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.r;
        ah5 ah5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ksb ksbVar = (ksb) view;
                    if (i == this.x) {
                        ksbVar.o(2131231848, fg6.M0(2131749232, null), false);
                        ksbVar.g(svb.v6, svb.u6);
                        return;
                    } else if (this.G == 2) {
                        ksbVar.o(2131232212, fg6.M0(2131752367, null), false);
                        ksbVar.g(svb.m6, svb.G6);
                        return;
                    } else {
                        ksbVar.o(2131232212, fg6.M0(2131748857, null), false);
                        ksbVar.g(svb.m6, svb.G6);
                        return;
                    }
                }
                return;
            }
            jh5 jh5Var = (jh5) view;
            if (this.n) {
                int size = this.d.size();
                u2a u2aVar = this.f;
                ArrayList arrayList2 = u2aVar.e;
                ArrayList arrayList3 = u2aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) u2aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = se2.K((TLRPC.Chat) tLObject, false);
                    } else {
                        return;
                    }
                    if (i < size) {
                        charSequence = (CharSequence) this.e.get(i);
                        if (charSequence != null && !TextUtils.isEmpty(K)) {
                            if (charSequence.toString().startsWith("@" + K)) {
                                spannableStringBuilder2 = charSequence;
                                charSequence = null;
                            }
                        }
                    } else if (i > size && !TextUtils.isEmpty(K)) {
                        String str = u2aVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int A1 = ul.A1(K, str);
                            if (A1 != -1) {
                                int length = str.length();
                                if (A1 == 0) {
                                    length++;
                                } else {
                                    A1++;
                                }
                                spannableStringBuilder3.setSpan(new lr4(svb.q6, null), A1, length + A1, 33);
                            }
                            charSequence = null;
                            spannableStringBuilder2 = spannableStringBuilder3;
                        } catch (Exception unused) {
                            charSequence = null;
                            spannableStringBuilder2 = K;
                        }
                    }
                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder2;
                    spannableStringBuilder2 = charSequence;
                    spannableStringBuilder = spannableStringBuilder4;
                }
                charSequence = null;
                SpannableStringBuilder spannableStringBuilder42 = spannableStringBuilder2;
                spannableStringBuilder2 = charSequence;
                spannableStringBuilder = spannableStringBuilder42;
            } else if (i == this.y) {
                jh5Var.r = true;
                jh5Var.f = "premium";
                jh5Var.a.setImageDrawable(jh5.b(jh5Var.getContext(), false));
                jh5Var.b.l(fg6.M0(2131746457, null), false);
                tta ttaVar = jh5Var.c;
                int i3 = svb.y6;
                ttaVar.setTag(Integer.valueOf(i3));
                if (jh5Var.L) {
                    i3 = svb.dh;
                }
                qwb.W(ttaVar, i3, jh5Var.N);
                ttaVar.setEmojiColor(ttaVar.getTextColor());
                ttaVar.l(fg6.M0(2131746455, null), false);
                if (ah5Var.Y == null) {
                    z2 = false;
                }
                jh5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                jh5Var.s = true;
                jh5Var.f = "miniapps";
                gf0 gf0Var = jh5Var.a;
                jh5Var.getContext();
                gf0Var.setImageDrawable(jh5.a(false));
                jh5Var.b.l(fg6.M0(2131746483, null), false);
                tta ttaVar2 = jh5Var.c;
                int i4 = svb.y6;
                ttaVar2.setTag(Integer.valueOf(i4));
                if (jh5Var.L) {
                    i4 = svb.dh;
                }
                qwb.W(ttaVar2, i4, jh5Var.N);
                ttaVar2.setEmojiColor(ttaVar2.getTextColor());
                ttaVar2.l(fg6.M0(2131746482, null), false);
                if (ah5Var.Z == null) {
                    z2 = false;
                }
                jh5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            jh5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                qm6 qm6Var = ah5Var.K;
                if (qm6Var != null && qm6Var.h(j) >= 0) {
                    jh5Var.c(true, false);
                    jh5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (ah5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                jh5Var.c(z, false);
                jh5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        w95 w95Var = (w95) view;
        if (this.n) {
            w95Var.setText(fg6.M0(2131749299, null));
        } else if (i == this.s) {
            w95Var.setText(fg6.M0(2131746445, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof zg5) {
                    w95Var.setText(((zg5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (ah5Var.Y == null && ah5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = fg6.M0(2131751415, null);
            }
            w95Var.a(M0, new bf5(this, (byte) 5));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View w95Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    w95Var = new ksb(context);
                } else {
                    xg5 xg5Var = new xg5(context, null, 0, null, (byte) 0);
                    xg5Var.setLayoutParams(new qe9(-1, -1));
                    xg5Var.e.setVisibility(8);
                    xg5Var.d.setText(fg6.M0(2131747902, null));
                    xg5Var.setAnimateLayoutChange(true);
                    w95Var = xg5Var;
                }
            } else {
                w95Var = new jh5(context, 1, 0, false);
            }
        } else {
            w95Var = new w95(context, null);
        }
        return new ef9(w95Var);
    }
}
