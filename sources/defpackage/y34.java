package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y34 extends cg9 {
    public int E;
    public int F;
    public final o54 G;
    public ArrayList h;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public final ArrayList n = new ArrayList();
    public final SparseIntArray r = new SparseIntArray();
    public final SparseIntArray s = new SparseIntArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseIntArray x = new SparseIntArray();
    public final ArrayList y = new ArrayList();

    public y34(o54 o54Var) {
        this.G = o54Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 0 && i != 4 && i != 3 && i != 6) {
            return false;
        }
        return true;
    }

    public final void E(int i, View view) {
        boolean z;
        boolean z2;
        int min;
        Integer num;
        float f;
        o54 o54Var = this.G;
        ArrayList arrayList = o54Var.r1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            c44 c44Var = (c44) arrayList.get(i2);
            if (!c44Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                o54Var.p1.add(Long.valueOf(c44Var.b.id));
                if (!dlc.h(o54Var.d1).p() && !o54Var.V0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = o54Var.R.J * 3;
                if ((c44Var.f && !c44Var.g && (c44Var.e || z2)) || c44Var.h) {
                    min = c44Var.c.size();
                } else {
                    min = Math.min(i3, c44Var.c.size());
                }
                Integer num2 = null;
                if (c44Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                c44Var.h = true;
                int size = c44Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    o54Var.s2 = view;
                    o54Var.t2 = num.intValue();
                    o54Var.u2 = num2.intValue() + num.intValue();
                    o54Var.v2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        o54Var.post(new x34(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        o54 o54Var = this.G;
        ArrayList arrayList = o54Var.o1;
        if (o54Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        py6 d0 = py6.d0(o54Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || o54Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        m54 m54Var = o54Var.U;
        if (m54Var != null) {
            m54Var.f();
        }
        q68.a(new z62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        o54 o54Var = this.G;
        ArrayList arrayList2 = o54Var.o1;
        ArrayList arrayList3 = o54Var.p1;
        int i = o54Var.d1;
        ArrayList arrayList4 = o54Var.r1;
        arrayList4.clear();
        if (o54Var.d2) {
            py6 d0 = py6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            if (!dlc.h(i).p() && !o54Var.V0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = o54Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                c44 c44Var = new c44();
                c44Var.b = o54Var.K1.emojiset;
                c44Var.c = new ArrayList(a0.documents);
                c44Var.e = true;
                c44Var.f = true;
                c44Var.g = false;
                c44Var.h = true;
                c44Var.i = true;
                arrayList4.add(c44Var);
                TLRPC.StickerSet stickerSet2 = c44Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set.id == stickerSet2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z2) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && !ab7.W3(tL_messages_stickerSet2)) {
                        c44 c44Var2 = new c44();
                        c44Var2.b = tL_messages_stickerSet2.set;
                        c44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        c44Var2.e = true;
                        c44Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        c44Var2.g = false;
                        c44Var2.h = true;
                        arrayList4.add(c44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    c44 c44Var3 = new c44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    c44Var3.b = stickerSet3;
                    c44Var3.c = tL_messages_stickerSet3.documents;
                    c44Var3.e = false;
                    c44Var3.f = d0.D0(stickerSet3.id, true);
                    c44Var3.g = false;
                    c44Var3.h = true;
                    arrayList4.add(c44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean o3 = ab7.o3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (o3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        c44 c44Var4 = new c44();
                        c44Var4.b = tL_messages_stickerSet3.set;
                        c44Var4.c = new ArrayList(arrayList5);
                        c44Var4.e = true;
                        c44Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        c44Var4.g = false;
                        c44Var4.h = true;
                        arrayList4.add(c44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        c44 c44Var5 = new c44();
                        c44Var5.b = tL_messages_stickerSet3.set;
                        c44Var5.c = new ArrayList(arrayList6);
                        c44Var5.e = false;
                        c44Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        c44Var5.g = false;
                        c44Var5.h = arrayList3.contains(Long.valueOf(c44Var5.b.id));
                        arrayList4.add(c44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                c44 c44Var6 = new c44();
                c44Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                c44Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    c44Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(py6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        c44Var6.c = m0.documents;
                    } else {
                        c44Var6.d = py6.b0(stickerSetCovered.set);
                    }
                } else {
                    c44Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = c44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < c44Var6.c.size()) {
                            if (!ab7.o3((TLRPC.Document) c44Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    c44Var6.e = !z3;
                    c44Var6.h = arrayList3.contains(Long.valueOf(c44Var6.b.id));
                    c44Var6.g = true;
                    arrayList4.add(c44Var6);
                }
            }
            t34 t34Var = o54Var.J;
            if (t34Var != null) {
                t34Var.p(o54Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y34.H():void");
    }

    @Override
    public final int b() {
        return this.E;
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        if (i == this.d) {
            return 4;
        }
        if (i != this.c && i != this.f) {
            SparseIntArray sparseIntArray = this.r;
            if (sparseIntArray.indexOfKey(i) >= 0) {
                int i2 = sparseIntArray.get(i);
                char[] cArr = k04.a;
                if (i2 >= 8) {
                    return 5;
                }
                return 1;
            } else if (this.G.e0 && i == 0) {
                return 2;
            } else {
                if (this.w.indexOfKey(i) >= 0) {
                    return 3;
                }
                if (this.x.indexOfKey(i) >= 0) {
                    return 6;
                }
                return 0;
            }
        }
        return 1;
    }

    @Override
    public final void f() {
        F(false);
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        c44 c44Var;
        int i3 = i;
        o54 o54Var = this.G;
        String[] strArr = o54Var.b1;
        p34 p34Var = o54Var.R;
        int i4 = o54Var.d1;
        ArrayList arrayList = o54Var.r1;
        int i5 = eh9Var.f;
        View view = eh9Var.a;
        int i6 = 8;
        boolean z = true;
        c44 c44Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        e44 e44Var = (e44) view;
                        int i7 = this.x.get(i3);
                        int i8 = p34Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            c44Var2 = (c44) arrayList.get(i7);
                        }
                        if (c44Var2 != null) {
                            e44Var.a.setText("+" + ((c44Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                g44 g44Var = (g44) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                c44 c44Var3 = (c44) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    c44Var = (c44) arrayList.get(i9);
                } else {
                    c44Var = null;
                }
                if (c44Var3 == null || !c44Var3.g || (c44Var != null && !c44Var.e && c44Var.f && !dlc.h(i4).p())) {
                    z = false;
                }
                if (c44Var3 != null && c44Var3.d != null) {
                    py6.d0(i4).n0(c44Var3.d, false);
                    c44Var3.d = null;
                }
                it8 it8Var = g44Var.r;
                if (c44Var3 != null) {
                    g44Var.x = c44Var3;
                    g44Var.y = z;
                    g44Var.d.l(c44Var3.b.title, false);
                    TextView textView = g44Var.e;
                    if (c44Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (c44Var3.f && !c44Var3.b.official) {
                        it8Var.b(hi6.M0(2131745721, null), new f44(g44Var, (byte) 5), false);
                    } else {
                        it8Var.b(hi6.M0(2131743434, null), new f44(g44Var, (byte) 6), false);
                    }
                    g44Var.a(false);
                    return;
                }
                return;
            }
            rdb rdbVar = (rdb) view;
            rdbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                rdbVar.b(hi6.M0(2131750794, null), 2131232106, hi6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                rdbVar.a(0, hi6.M0(2131746003, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    rdbVar.a(0, ((c44) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    rdbVar.a(0, "");
                    return;
                }
            } else {
                rdbVar.a(0, strArr[i10]);
                return;
            }
        }
        x44 x44Var = (x44) view;
        x44Var.a = i3;
        x44Var.e = null;
        if (o54Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = o54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = o54Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                document = null;
            }
            str = str3;
            l = null;
            str2 = str;
            document = null;
        } else {
            int i11 = 0;
            while (true) {
                String[][] strArr2 = k04.e;
                if (i11 < 8) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) qy3.j.get(str);
                        if (str4 != null) {
                            String c = o54.c(str, str4);
                            str2 = str;
                            str = c;
                        }
                    } else {
                        size += length2;
                        i11++;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = dlc.h(i4).p();
                int i13 = p34Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    c44 c44Var4 = (c44) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((c44Var4.f && !c44Var4.g && (c44Var4.e || p)) || c44Var4.h) {
                        min = c44Var4.c.size();
                    } else {
                        min = Math.min(i13, c44Var4.c.size());
                    }
                    int i15 = x44Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        x44Var.e = c44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) c44Var4.c.get(i2);
                        if (document2 == null) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(document2.id);
                        }
                        Long l2 = valueOf;
                        document = document2;
                        l = l2;
                    } else {
                        i14++;
                    }
                }
            }
            l = null;
            document = null;
            z = false;
        }
        if (l != null) {
            x44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            x44Var.a(null, z);
            if (x44Var.getSpan() == null || x44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    x44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                } else {
                    x44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            x44Var.setPadding(0, 0, 0, 0);
            x44Var.a(qy3.f(str), z);
            x44Var.setSpan(null);
        }
        x44Var.setTag(str2);
        x44Var.setContentDescription(str);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        rdb rdbVar;
        o54 o54Var = this.G;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(o54Var.getContext());
                                view.setLayoutParams(new qg9(-1, o54Var.c1));
                                rdbVar = view;
                            } else {
                                Context context = o54Var.getContext();
                                yxb yxbVar = o54Var.a2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                ezb.X(textView, cyb.X5, yxbVar);
                                int M = bm.M(11.0f);
                                int i2 = cyb.Ff;
                                ShapeDrawable Y = cyb.Y(M, hp2.o(cyb.u0(i2, yxbVar), 99));
                                azb g = ezb.g(i2, 99);
                                textView.setBackground(Y);
                                ezb.j(textView, Y, g, null, yxbVar);
                                textView.setTypeface(bm.o());
                                textView.setPadding(bm.M(6.0f), bm.M(1.66f), bm.M(6.0f), bm.M(2.0f));
                                frameLayout.addView(textView, h3f.e(-2, -2, 17));
                                rdbVar = frameLayout;
                            }
                        } else {
                            rdbVar = new g44(o54Var, o54Var.getContext());
                        }
                    } else {
                        Context context2 = o54Var.getContext();
                        m54 m54Var = new m54(o54Var, true);
                        o54Var.U = m54Var;
                        cv cvVar = new cv(o54Var, context2, m54Var);
                        cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        cvVar.setClipToPadding(false);
                        cvVar.i(new js1((byte) 2));
                        cvVar.setOnItemClickListener(new u(this, (byte) 24));
                        rdbVar = cvVar;
                    }
                } else {
                    rdbVar = new d44(o54Var, o54Var.getContext());
                }
            } else {
                rdb rdbVar2 = new rdb(o54Var.getContext(), true, false, o54Var.a2, o54Var.j2);
                rdbVar2.setOnIconClickListener(new vh3(this, (byte) 8));
                rdbVar = rdbVar2;
            }
        } else {
            rdbVar = new x44(o54Var.getContext());
        }
        return new eh9(rdbVar);
    }
}
