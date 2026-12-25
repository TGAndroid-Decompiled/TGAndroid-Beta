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
public final class yo5 extends cn9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final ap5 M;
    public final Context c;
    public final wca f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public yo5(ap5 ap5Var, Context context) {
        TLRPC.Chat O0;
        String substring;
        String substring2;
        TLRPC.User b2;
        this.M = ap5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        h03 contactsController = ap5Var.getContactsController();
        boolean z = ap5Var.U;
        ArrayList arrayList = contactsController.i0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User b22 = ap5Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (b22 != null && !b22.self && !b22.deleted) {
                this.r.add(b22);
                hashSet.add(Long.valueOf(b22.id));
            }
        }
        if (ap5Var.T || ap5Var.S || z) {
            ArrayList arrayList2 = ap5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (im3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (b2 = ap5Var.getMessagesController().b2(Long.valueOf(dialog.id))) != null && !lvc.z(b2) && !lvc.D(b2) && !lvc.v(b2) && !lvc.C(dialog.id) && !cq7.O2(b2)) {
                        this.r.add(b2);
                        hashSet.add(Long.valueOf(b2.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (im3.y(dialog2.id) && (O0 = ap5Var.getMessagesController().O0(Long.valueOf(-dialog2.id))) != null && O0.migrated_to == null && (!fh2.T(O0) || O0.megagroup)) {
                        this.r.add(O0);
                    }
                }
            }
            Collections.sort(this.r, new Object());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = to5.a(tLObject);
                    if (TextUtils.isEmpty(a)) {
                        substring = "";
                    } else {
                        substring = a.substring(0, 1);
                    }
                    String a2 = to5.a(tLObject2);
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
                String a3 = to5.a(tLObject2);
                arrayList3.add(i4, new zo5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        wca wcaVar = new wca(false);
        this.f = wcaVar;
        wcaVar.a = new w55(this, (byte) 12);
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ip5) {
            ((ip5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 0) {
            ap5 ap5Var = this.M;
            if (ap5Var.N != null) {
                View view = vo9Var.a;
                if (view instanceof ip5) {
                    Object object = ((ip5) view).getObject();
                    if ((object instanceof TLRPC.User) && ap5Var.N.h(((TLRPC.User) object).id) >= 0) {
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
        if (!this.n && i >= this.I) {
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i2 = this.I;
            if (i < size + i2) {
                TLObject tLObject = (TLObject) arrayList.get(i - i2);
                if (tLObject instanceof zo5) {
                    return ((zo5) tLObject).a;
                }
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    str = user.first_name;
                    str2 = user.last_name;
                } else {
                    str = ((TLRPC.Chat) tLObject).title;
                    str2 = "";
                }
                if (uo6.b0 == 1) {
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
    public final void G(un9 un9Var, float f, int[] iArr) {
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
        wca wcaVar = this.f;
        ap5 ap5Var = this.M;
        if (!ap5Var.S && !ap5Var.T) {
            z = false;
        } else {
            z = true;
        }
        wcaVar.g(null, true, z, false, false, 0L, false, 0, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            nv3 nv3Var = Utilities.g;
            wo5 wo5Var = new wo5(this, str, (byte) 0);
            this.h = wo5Var;
            nv3Var.c(wo5Var, 300L);
        }
    }

    @Override
    public final int b() {
        int i;
        boolean z;
        ?? r0;
        ap5 ap5Var = this.M;
        long j = ap5Var.L;
        long j2 = ap5Var.K;
        this.K = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.H = -1;
        if (this.n) {
            int size = this.d.size();
            wca wcaVar = this.f;
            int size2 = wcaVar.d.size();
            int size3 = wcaVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.L = i2;
            return i2;
        }
        if (ap5Var.U) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ap5Var.Z) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ap5Var.a0) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.H = i4;
        } else {
            this.w = i;
        }
        this.I = i;
        int size4 = this.r.size() + i;
        if (ap5Var.V) {
            if (j2 != 0) {
                boolean y = fh2.y(3, ap5Var.getMessagesController().O0(Long.valueOf(j2)));
                this.J = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat O0 = ap5Var.getMessagesController().O0(Long.valueOf(j));
                if (fh2.y(3, O0) && !fh2.t0(O0)) {
                    r0 = 2;
                } else {
                    r0 = 0;
                }
                this.J = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.J = 0;
                z = false;
            }
            if (z) {
                this.I++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.K = 0;
            size4++;
        }
        this.L = size4;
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
                if (i != this.y && i != this.H) {
                    if (this.J != 0 && i == 0) {
                        return 2;
                    }
                    if (this.K == i) {
                        return 3;
                    }
                    int i2 = i - this.I;
                    if (i2 >= 0) {
                        ArrayList arrayList = this.r;
                        if (i2 < arrayList.size() && (arrayList.get(i - this.I) instanceof zo5)) {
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
        this.M.E0();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String M0;
        TLObject tLObject;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        boolean z;
        CharSequence charSequence;
        String K;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        ArrayList arrayList = this.r;
        ap5 ap5Var = this.M;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    w3c w3cVar = (w3c) view;
                    if (i == this.x) {
                        w3cVar.o(2131231854, uo6.M0(2131749127, null), false);
                        w3cVar.g(d7c.p6, d7c.o6);
                        return;
                    } else if (this.J == 2) {
                        w3cVar.o(2131232219, uo6.M0(2131752333, null), false);
                        w3cVar.g(d7c.g6, d7c.A6);
                        return;
                    } else {
                        w3cVar.o(2131232219, uo6.M0(2131748752, null), false);
                        w3cVar.g(d7c.g6, d7c.A6);
                        return;
                    }
                }
                return;
            }
            ip5 ip5Var = (ip5) view;
            if (this.n) {
                int size = this.d.size();
                wca wcaVar = this.f;
                ArrayList arrayList2 = wcaVar.e;
                ArrayList arrayList3 = wcaVar.d;
                int size2 = arrayList2.size();
                int size3 = arrayList3.size();
                if (i >= 0 && i < size) {
                    tLObject = (TLObject) this.d.get(i);
                } else if (i >= size && i < size3 + size) {
                    tLObject = (TLObject) arrayList3.get(i - size);
                } else if (i > size + size3 && i <= size2 + size + size3) {
                    tLObject = (TLObject) wcaVar.e.get(((i - size) - size3) - 1);
                } else {
                    tLObject = null;
                }
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.User) {
                        K = ((TLRPC.User) tLObject).username;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        K = fh2.K((TLRPC.Chat) tLObject, false);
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
                        String str = wcaVar.c;
                        if (str.startsWith("@")) {
                            str = str.substring(1);
                        }
                        try {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                            spannableStringBuilder3.append((CharSequence) "@");
                            spannableStringBuilder3.append((CharSequence) K);
                            int C1 = cn.C1(K, str);
                            if (C1 != -1) {
                                int length = str.length();
                                if (C1 == 0) {
                                    length++;
                                } else {
                                    C1++;
                                }
                                spannableStringBuilder3.setSpan(new dx4(d7c.k6, null), C1, length + C1, 33);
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
                ip5Var.r = true;
                ip5Var.f = "premium";
                ip5Var.a.setImageDrawable(ip5.b(ip5Var.getContext(), false));
                ip5Var.b.l(uo6.M0(2131746346, null), false);
                q4b q4bVar = ip5Var.c;
                int i3 = d7c.s6;
                q4bVar.setTag(Integer.valueOf(i3));
                if (ip5Var.O) {
                    i3 = d7c.Xg;
                }
                f8c.W(q4bVar, i3, ip5Var.Q);
                q4bVar.setEmojiColor(q4bVar.getTextColor());
                q4bVar.l(uo6.M0(2131746344, null), false);
                if (ap5Var.b0 == null) {
                    z2 = false;
                }
                ip5Var.c(z2, false);
                return;
            } else if (i == this.H) {
                ip5Var.s = true;
                ip5Var.f = "miniapps";
                yg0 yg0Var = ip5Var.a;
                ip5Var.getContext();
                yg0Var.setImageDrawable(ip5.a(false));
                ip5Var.b.l(uo6.M0(2131746372, null), false);
                q4b q4bVar2 = ip5Var.c;
                int i4 = d7c.s6;
                q4bVar2.setTag(Integer.valueOf(i4));
                if (ip5Var.O) {
                    i4 = d7c.Xg;
                }
                f8c.W(q4bVar2, i4, ip5Var.Q);
                q4bVar2.setEmojiColor(q4bVar2.getTextColor());
                q4bVar2.l(uo6.M0(2131746371, null), false);
                if (ap5Var.c0 == null) {
                    z2 = false;
                }
                ip5Var.c(z2, false);
                return;
            } else {
                tLObject = (TLObject) arrayList.get(i - this.I);
                spannableStringBuilder = null;
            }
            ip5Var.d(tLObject, spannableStringBuilder2, spannableStringBuilder);
            if (tLObject instanceof TLRPC.User) {
                j = ((TLRPC.User) tLObject).id;
            } else if (tLObject instanceof TLRPC.Chat) {
                j = -((TLRPC.Chat) tLObject).id;
            } else {
                j = 0;
            }
            if (j != 0) {
                jv6 jv6Var = ap5Var.N;
                if (jv6Var != null && jv6Var.h(j) >= 0) {
                    ip5Var.c(true, false);
                    ip5Var.setCheckBoxEnabled(false);
                    return;
                }
                if (ap5Var.d0.h(j) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ip5Var.c(z, false);
                ip5Var.setCheckBoxEnabled(true);
                return;
            }
            return;
        }
        rh5 rh5Var = (rh5) view;
        if (this.n) {
            rh5Var.setText(uo6.M0(2131749194, null));
        } else if (i == this.s) {
            rh5Var.setText(uo6.M0(2131746334, null));
        } else {
            int i5 = i - this.I;
            if (i5 >= 0 && i5 < arrayList.size()) {
                TLObject tLObject2 = (TLObject) arrayList.get(i - this.I);
                if (tLObject2 instanceof zo5) {
                    rh5Var.setText(((zo5) tLObject2).a.toUpperCase());
                }
            }
        }
        if (i == this.w) {
            if (ap5Var.b0 == null && ap5Var.d0.i()) {
                M0 = "";
            } else {
                M0 = uo6.M0(2131751380, null);
            }
            rh5Var.a(M0, new w75(this, (byte) 10));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rh5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    rh5Var = new w3c(context);
                } else {
                    xo5 xo5Var = new xo5(context, null, 0, null, (byte) 0);
                    xo5Var.setLayoutParams(new ho9(-1, -1));
                    xo5Var.e.setVisibility(8);
                    xo5Var.d.setText(uo6.M0(2131747792, null));
                    xo5Var.setAnimateLayoutChange(true);
                    rh5Var = xo5Var;
                }
            } else {
                rh5Var = new ip5(context, 1, 0, false);
            }
        } else {
            rh5Var = new rh5(context, null);
        }
        return new vo9(rh5Var);
    }
}
