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
public final class y74 extends tn9 {
    public int H;
    public int I;
    public final n94 J;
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

    public y74(n94 n94Var) {
        this.J = n94Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        n94 n94Var = this.J;
        ArrayList arrayList = n94Var.u1;
        int i2 = this.x.get(i);
        if (i2 >= 0 && i2 < arrayList.size()) {
            b84 b84Var = (b84) arrayList.get(i2);
            if (!b84Var.h) {
                if (i2 + 1 == arrayList.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int intValue = ((Integer) this.y.get(i2)).intValue();
                n94Var.s1.add(Long.valueOf(b84Var.b.id));
                if (!yuc.h(n94Var.g1).p() && !n94Var.Y0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i3 = n94Var.U.J * 3;
                if ((b84Var.f && !b84Var.g && (b84Var.e || z2)) || b84Var.h) {
                    min = b84Var.c.size();
                } else {
                    min = Math.min(i3, b84Var.c.size());
                }
                Integer num2 = null;
                if (b84Var.c.size() > i3) {
                    num = Integer.valueOf(intValue + 1 + min);
                } else {
                    num = null;
                }
                b84Var.h = true;
                int size = b84Var.c.size() - min;
                if (size > 0) {
                    num = Integer.valueOf(intValue + 1 + min);
                    num2 = Integer.valueOf(size);
                }
                G(false);
                H();
                if (num != null && num2 != null) {
                    n94Var.u2 = view;
                    n94Var.v2 = num.intValue();
                    n94Var.w2 = num2.intValue() + num.intValue();
                    n94Var.x2 = SystemClock.elapsedRealtime();
                    p(num.intValue(), num2.intValue());
                    g(num.intValue());
                    if (z) {
                        int intValue2 = num.intValue();
                        if (num2.intValue() > i3 / 2) {
                            f = 1.5f;
                        } else {
                            f = 4.0f;
                        }
                        n94Var.post(new x74(this, f, intValue2, (byte) 0));
                    }
                }
            }
        }
    }

    public final void F(boolean z) {
        n94 n94Var = this.J;
        ArrayList arrayList = n94Var.r1;
        if (n94Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        i57 e0 = i57.e0(n94Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || n94Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        l94 l94Var = n94Var.a0;
        if (l94Var != null) {
            l94Var.f();
        }
        wd8.a(new x82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        n94 n94Var = this.J;
        ArrayList arrayList2 = n94Var.r1;
        ArrayList arrayList3 = n94Var.s1;
        int i = n94Var.g1;
        ArrayList arrayList4 = n94Var.u1;
        arrayList4.clear();
        if (n94Var.g2) {
            i57 e0 = i57.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            if (!yuc.h(i).p() && !n94Var.Y0) {
                z2 = false;
            } else {
                z2 = true;
            }
            TLRPC.ChatFull chatFull = n94Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                b84 b84Var = new b84();
                b84Var.b = n94Var.N1.emojiset;
                b84Var.c = new ArrayList(b0.documents);
                b84Var.e = true;
                b84Var.f = true;
                b84Var.g = false;
                b84Var.h = true;
                b84Var.i = true;
                arrayList4.add(b84Var);
                TLRPC.StickerSet stickerSet2 = b84Var.b;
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
                    if (tL_messages_stickerSet2 != null && !qh7.g4(tL_messages_stickerSet2)) {
                        b84 b84Var2 = new b84();
                        b84Var2.b = tL_messages_stickerSet2.set;
                        b84Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        b84Var2.e = true;
                        b84Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        b84Var2.g = false;
                        b84Var2.h = true;
                        arrayList4.add(b84Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z2) {
                    b84 b84Var3 = new b84();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    b84Var3.b = stickerSet3;
                    b84Var3.c = tL_messages_stickerSet3.documents;
                    b84Var3.e = false;
                    b84Var3.f = e0.E0(stickerSet3.id, true);
                    b84Var3.g = false;
                    b84Var3.h = true;
                    arrayList4.add(b84Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean y3 = qh7.y3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (y3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        b84 b84Var4 = new b84();
                        b84Var4.b = tL_messages_stickerSet3.set;
                        b84Var4.c = new ArrayList(arrayList5);
                        b84Var4.e = true;
                        b84Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b84Var4.g = false;
                        b84Var4.h = true;
                        arrayList4.add(b84Var4);
                    }
                    if (arrayList6.size() > 0) {
                        b84 b84Var5 = new b84();
                        b84Var5.b = tL_messages_stickerSet3.set;
                        b84Var5.c = new ArrayList(arrayList6);
                        b84Var5.e = false;
                        b84Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b84Var5.g = false;
                        b84Var5.h = arrayList3.contains(Long.valueOf(b84Var5.b.id));
                        arrayList4.add(b84Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                b84 b84Var6 = new b84();
                b84Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                b84Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    b84Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(i57.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        b84Var6.c = n0.documents;
                    } else {
                        b84Var6.d = i57.c0(stickerSetCovered.set);
                    }
                } else {
                    b84Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = b84Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < b84Var6.c.size()) {
                            if (!qh7.y3((TLRPC.Document) b84Var6.c.get(i7))) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    b84Var6.e = !z3;
                    b84Var6.h = arrayList3.contains(Long.valueOf(b84Var6.b.id));
                    b84Var6.g = true;
                    arrayList4.add(b84Var6);
                }
            }
            t74 t74Var = n94Var.M;
            if (t74Var != null) {
                t74Var.p(n94Var.getEmojipacks());
            }
        }
    }

    public final void H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y74.H():void");
    }

    @Override
    public final int b() {
        return this.H;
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
                char[] cArr = l44.a;
                if (i2 >= 8) {
                    return 5;
                }
                return 1;
            } else if (this.J.h0 && i == 0) {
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
    public final void t(vo9 vo9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int min;
        int i2;
        Long valueOf;
        b84 b84Var;
        int i3 = i;
        n94 n94Var = this.J;
        String[] strArr = n94Var.e1;
        p74 p74Var = n94Var.U;
        int i4 = n94Var.g1;
        ArrayList arrayList = n94Var.u1;
        int i5 = vo9Var.f;
        View view = vo9Var.a;
        int i6 = 8;
        boolean z = true;
        b84 b84Var2 = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 != 1) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        d84 d84Var = (d84) view;
                        int i7 = this.x.get(i3);
                        int i8 = p74Var.J * 3;
                        if (i7 >= 0 && i7 < arrayList.size()) {
                            b84Var2 = (b84) arrayList.get(i7);
                        }
                        if (b84Var2 != null) {
                            d84Var.a.setText("+" + ((b84Var2.c.size() - i8) + 1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                f84 f84Var = (f84) view;
                int length = sparseIntArray.get(i3) - strArr.length;
                b84 b84Var3 = (b84) arrayList.get(length);
                int i9 = length - 1;
                if (i9 >= 0) {
                    b84Var = (b84) arrayList.get(i9);
                } else {
                    b84Var = null;
                }
                if (b84Var3 == null || !b84Var3.g || (b84Var != null && !b84Var.e && b84Var.f && !yuc.h(i4).p())) {
                    z = false;
                }
                if (b84Var3 != null && b84Var3.d != null) {
                    i57.e0(i4).o0(b84Var3.d, false);
                    b84Var3.d = null;
                }
                r09 r09Var = f84Var.r;
                if (b84Var3 != null) {
                    f84Var.x = b84Var3;
                    f84Var.y = z;
                    f84Var.d.l(b84Var3.b.title, false);
                    TextView textView = f84Var.e;
                    if (b84Var3.i) {
                        i6 = 0;
                    }
                    textView.setVisibility(i6);
                    if (b84Var3.f && !b84Var3.b.official) {
                        r09Var.b(uo6.M0(2131745643, null), new e84(f84Var, (byte) 5), false);
                    } else {
                        r09Var.b(uo6.M0(2131743325, null), new e84(f84Var, (byte) 6), false);
                    }
                    f84Var.a(false);
                    return;
                }
                return;
            }
            lmb lmbVar = (lmb) view;
            lmbVar.getClass();
            int i10 = sparseIntArray.get(i3);
            if (i3 == this.c) {
                lmbVar.b(uo6.M0(2131750758, null), 2131232111, uo6.M0(2131754895, null), 0, 0);
                return;
            } else if (i3 == this.f) {
                lmbVar.a(0, uo6.M0(2131745925, null));
                return;
            } else if (i10 >= strArr.length) {
                try {
                    lmbVar.a(0, ((b84) arrayList.get(i10 - strArr.length)).b.title);
                    return;
                } catch (Exception unused) {
                    lmbVar.a(0, "");
                    return;
                }
            } else {
                lmbVar.a(0, strArr[i10]);
                return;
            }
        }
        w84 w84Var = (w84) view;
        w84Var.a = i3;
        w84Var.e = null;
        if (n94Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = n94Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = n94Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = l44.e;
                if (i11 < i6) {
                    String[] strArr3 = strArr2[i11];
                    int length2 = strArr3.length + 1;
                    int i12 = (i3 - size) - 1;
                    if (i12 >= 0 && i3 < size + length2) {
                        str = strArr3[i12];
                        String str4 = (String) s24.j.get(str);
                        if (str4 != null) {
                            String c = n94.c(str, str4);
                            str2 = str;
                            str = c;
                        }
                    } else {
                        size += length2;
                        i11++;
                        i6 = 8;
                    }
                } else {
                    str = null;
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = yuc.h(i4).p();
                int i13 = p74Var.J * 3;
                int i14 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i14 >= arrayList2.size()) {
                        break;
                    }
                    b84 b84Var4 = (b84) arrayList.get(i14);
                    int intValue = ((Integer) arrayList2.get(i14)).intValue() + 1;
                    if ((b84Var4.f && !b84Var4.g && (b84Var4.e || p)) || b84Var4.h) {
                        min = b84Var4.c.size();
                    } else {
                        min = Math.min(i13, b84Var4.c.size());
                    }
                    int i15 = w84Var.a;
                    if (i15 >= intValue && (i2 = i15 - intValue) < min) {
                        w84Var.e = b84Var4;
                        TLRPC.Document document2 = (TLRPC.Document) b84Var4.c.get(i2);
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
            w84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            w84Var.a(null, z);
            if (w84Var.getSpan() == null || w84Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    w84Var.b(new co(document, (Paint.FontMetricsInt) null), n94Var.c);
                } else {
                    w84Var.b(new co(l.longValue(), (Paint.FontMetricsInt) null), n94Var.c);
                }
            }
        } else {
            w84Var.setPadding(0, 0, 0, 0);
            w84Var.a(s24.f(str), z);
            w84Var.b(null, n94Var.c);
        }
        w84Var.setTag(str2);
        w84Var.setContentDescription(str);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        lmb lmbVar;
        n94 n94Var = this.J;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                View view = new View(n94Var.getContext());
                                view.setLayoutParams(new ho9(-1, n94Var.f1));
                                lmbVar = view;
                            } else {
                                Context context = n94Var.getContext();
                                z6c z6cVar = n94Var.d2;
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                textView.setTextSize(1, 13.0f);
                                f8c.X(textView, d7c.X5, z6cVar);
                                int M = cn.M(11.0f);
                                int i2 = d7c.Ff;
                                ShapeDrawable Z = d7c.Z(M, mr2.p(d7c.u0(i2, z6cVar), 99));
                                b8c g = f8c.g(i2, 99);
                                textView.setBackground(Z);
                                f8c.j(textView, Z, g, null, z6cVar);
                                textView.setTypeface(cn.o());
                                textView.setPadding(cn.M(6.0f), cn.M(1.66f), cn.M(6.0f), cn.M(2.0f));
                                frameLayout.addView(textView, eff.e(-2, -2, 17));
                                lmbVar = frameLayout;
                            }
                        } else {
                            lmbVar = new f84(n94Var, n94Var.getContext());
                        }
                    } else {
                        Context context2 = n94Var.getContext();
                        l94 l94Var = new l94(n94Var, true);
                        n94Var.a0 = l94Var;
                        ew ewVar = new ew(n94Var, context2, l94Var);
                        ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                        ewVar.setClipToPadding(false);
                        ewVar.i(new wm3((byte) 1));
                        ewVar.setOnItemClickListener(new t(this, (byte) 25));
                        lmbVar = ewVar;
                    }
                } else {
                    lmbVar = new c84(n94Var, n94Var.getContext());
                }
            } else {
                lmb lmbVar2 = new lmb(n94Var.getContext(), true, false, n94Var.d2, n94Var.l2);
                lmbVar2.setOnIconClickListener(new vk3(this, (byte) 9));
                lmbVar = lmbVar2;
            }
        } else {
            lmbVar = new w84(n94Var.getContext());
        }
        return new vo9(lmbVar);
    }
}
