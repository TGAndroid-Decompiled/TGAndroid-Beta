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
public final class xi5 extends if9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final zi5 J;
    public final Context c;
    public final m4a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public xi5(zi5 zi5Var, Context context) {
        TLRPC.Chat M0;
        String substring;
        String substring2;
        TLRPC.User X1;
        this.J = zi5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        by2 contactsController = zi5Var.getContactsController();
        boolean z = zi5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = zi5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (zi5Var.Q || zi5Var.P || z) {
            ArrayList arrayList2 = zi5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (ri3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = zi5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !klc.z(X1) && !klc.D(X1) && !klc.v(X1) && !klc.C(dialog.id) && !ij7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (ri3.y(dialog2.id) && (M0 = zi5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!bf2.T(M0) || M0.megagroup)) {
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
                    String a = si5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = si5.a(tLObject2);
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
                String a3 = si5.a(tLObject2);
                arrayList3.add(i4, new yi5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        m4a m4aVar = new m4a(false);
        this.f = m4aVar;
        m4aVar.a = new x55(this, (byte) 8);
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof hj5) {
            ((hj5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f != 0) {
            zi5 zi5Var = this.J;
            if (zi5Var.K != null) {
                View view = bh9Var.a;
                if (view instanceof hj5) {
                    Object object = ((hj5) view).getObject();
                    if ((object instanceof TLRPC.User) && zi5Var.K.h(((TLRPC.User) object).id) >= 0) {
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
                if (tLObject instanceof yi5) {
                    return ((yi5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (fi6.b0 == 1) {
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
    public final void G(ag9 ag9Var, float f, int[] iArr) {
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
        m4a m4aVar = this.f;
        zi5 zi5Var = this.J;
        if (!zi5Var.P && !zi5Var.Q) {
            z = false;
        } else {
            z = true;
        }
        m4aVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            qr3 qr3Var = Utilities.g;
            vi5 vi5Var = new vi5(this, str, (byte) 0);
            this.h = vi5Var;
            qr3Var.c(vi5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        zi5 zi5Var = this.J;
        long j = zi5Var.I;
        long j2 = zi5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            m4a m4aVar = this.f;
            int size2 = m4aVar.d.size();
            int size3 = m4aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (zi5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (zi5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (zi5Var.X) {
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
        if (zi5Var.S) {
            if (j2 != 0) {
                boolean y = bf2.y(3, zi5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = zi5Var.getMessagesController().M0(Long.valueOf(j));
                if (bf2.y(3, M0) && !bf2.t0(M0)) {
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
                        if (i2 < arrayList.size() && (arrayList.get(i - this.F) instanceof yi5)) {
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
        this.J.x0();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        ArrayList arrayList = this.r;
        zi5 zi5Var = this.J;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    pub pubVar = (pub) view;
                    if (i == this.x) {
                        pubVar.o(2131231849, fi6.M0(2131749206, null), false);
                        pubVar.g(vxb.p6, vxb.o6);
                        return;
                    } else if (this.G == 2) {
                        pubVar.o(2131232214, fi6.M0(2131752368, null), false);
                        pubVar.g(vxb.g6, vxb.A6);
                        return;
                    } else {
                        pubVar.o(2131232214, fi6.M0(2131748831, null), false);
                        pubVar.g(vxb.g6, vxb.A6);
                        return;
                    }
                }
                return;
            }
            hj5 hj5Var = (hj5) view;
            if (this.n) {
                int size = this.d.size();
                m4a m4aVar = this.f;
                ArrayList arrayList2 = m4aVar.e;
                ArrayList arrayList3 = m4aVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) m4aVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = bf2.K((TLRPC.Chat) tLObject, false);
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
                        String str = m4aVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int B1 = bm.B1(K, str);
                            if (B1 != -1) {
                                int length = str.length();
                                if (B1 == 0) {
                                    length++;
                                } else {
                                    B1++;
                                }
                                spannableStringBuilder3.setSpan(new cs4(vxb.k6, null), B1, length + B1, 33);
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
                hj5Var.r = true;
                hj5Var.f = "premium";
                hj5Var.a.setImageDrawable(hj5.b(hj5Var.getContext(), false));
                hj5Var.b.l(fi6.M0(2131746424, null), false);
                sva svaVar = hj5Var.c;
                int i3 = vxb.s6;
                svaVar.setTag(Integer.valueOf(i3));
                if (hj5Var.L) {
                    i3 = vxb.Xg;
                }
                xyb.W(svaVar, i3, hj5Var.N);
                svaVar.setEmojiColor(svaVar.getTextColor());
                svaVar.l(fi6.M0(2131746422, null), false);
                if (zi5Var.Y == null) {
                    z2 = false;
                }
                hj5Var.c(z2, false);
                return;
            } else if (i == this.E) {
                hj5Var.s = true;
                hj5Var.f = "miniapps";
                mf0 mf0Var = hj5Var.a;
                hj5Var.getContext();
                mf0Var.setImageDrawable(hj5.a(false));
                hj5Var.b.l(fi6.M0(2131746450, null), false);
                sva svaVar2 = hj5Var.c;
                int i4 = vxb.s6;
                svaVar2.setTag(Integer.valueOf(i4));
                if (hj5Var.L) {
                    i4 = vxb.Xg;
                }
                xyb.W(svaVar2, i4, hj5Var.N);
                svaVar2.setEmojiColor(svaVar2.getTextColor());
                svaVar2.l(fi6.M0(2131746449, null), false);
                if (zi5Var.Z == null) {
                    z2 = false;
                }
                hj5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.F);
                spannableStringBuilder = null;
            }
            hj5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                ro6 ro6Var = zi5Var.K;
                if (ro6Var != null && ro6Var.h(j) >= 0) {
                    hj5Var.c(true, false);
                    hj5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (zi5Var.a0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                hj5Var.c(z, false);
                hj5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        sb5 sb5Var = (sb5) view;
        if (this.n) {
            sb5Var.setText(fi6.M0(2131749273, null));
        } else if (i == this.s) {
            sb5Var.setText(fi6.M0(2131746412, null));
        } else {
            int i5 = i - this.F;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                if (tLObject2 instanceof yi5) {
                    sb5Var.setText(((yi5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (zi5Var.Y == null && zi5Var.a0.i()) {
                M0 = "";
            } else {
                M0 = fi6.M0(2131751416, null);
            }
            sb5Var.a(M0, new og5(this, (byte) 7));
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View sb5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    sb5Var = new pub(context);
                } else {
                    wi5 wi5Var = new wi5(context, null, 0, null, (byte) 0);
                    wi5Var.setLayoutParams(new ng9(-1, -1));
                    wi5Var.e.setVisibility(8);
                    wi5Var.d.setText(fi6.M0(2131747869, null));
                    wi5Var.setAnimateLayoutChange(true);
                    sb5Var = wi5Var;
                }
            } else {
                sb5Var = new hj5(context, 1, 0, false);
            }
        } else {
            sb5Var = new sb5(context, null);
        }
        return new bh9(sb5Var);
    }
}
