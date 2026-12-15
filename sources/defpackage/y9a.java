package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class y9a extends fg9 {
    public int c;
    public int d;
    public int h;
    public final paa s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public y9a(paa paaVar) {
        this.s = paaVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        paa paaVar = this.s;
        int i = paaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = paaVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < paaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, paaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = paaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < paaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, paaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = paaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < paaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, paaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = paaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (paaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (paaVar.I1 != z2) {
            paaVar.I1 = z2;
            ValueAnimator valueAnimator = paaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            paaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new u8a(paaVar, z2, (byte) 1));
            paaVar.J1.addListener(new h9a(paaVar, z2, (byte) 1));
            paaVar.J1.setInterpolator(f73.h);
            paaVar.J1.setDuration(100L);
            paaVar.J1.start();
            if (z2) {
                paa.D(paaVar.W, paaVar.m0);
            }
        }
    }

    @Override
    public final int b() {
        return this.n;
    }

    @Override
    public final int d(int i) {
        int i2;
        paa paaVar = this.s;
        int i3 = paaVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = paaVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < paaVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = paaVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((ae9) paaVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < paaVar.F1.size()) {
                        if (!(paaVar.F1.get(i - this.h) instanceof maa)) {
                            return 3;
                        }
                        return 6;
                    }
                    return 4;
                }
                return 3;
            }
            return 3;
        }
        return 6;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        ae9 ae9Var;
        int cacheType2;
        int i4;
        int indexOf;
        paa paaVar = this.s;
        HashSet hashSet = paaVar.L;
        int i5 = paaVar.a0;
        int i6 = paaVar.W;
        b9a b9aVar = paaVar.j0;
        int i7 = hh9Var.f;
        View view = hh9Var.a;
        if (i7 == 6) {
            t9a t9aVar = (t9a) view;
            ArrayList arrayList = paaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) paaVar.F1.get(i - this.h);
                if (document2 instanceof maa) {
                    CharSequence charSequence = ((maa) document2).a;
                    String str = paaVar.B1;
                    t9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(gyb.u0(gyb.Gf, t9aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    t9aVar.a.setText(charSequence);
                    t9aVar.b(false);
                }
            } else if (i == this.e) {
                t9aVar.a(ki6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                t9aVar.a(ki6.M0(2131744436, null), false);
            } else {
                t9aVar.a(ki6.M0(2131754751, null), false);
            }
            t9aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) paaVar.E1.get((i - this.c) - 1);
            x9a x9aVar = (x9a) view;
            x9aVar.a(b9aVar);
            x9aVar.h.Z(vt5.b(document3), "100_100_firstframe", null, null, ls3.f(document3, gyb.g6, 0.2f, null), 0L, "tgs", document3, 0);
            x9aVar.R = true;
            x9aVar.d = document3;
            x9aVar.e = null;
        } else if (i7 == 4) {
            x9a x9aVar2 = (x9a) view;
            x9aVar2.c = i;
            ImageReceiver imageReceiver = x9aVar2.n;
            ArrayList arrayList2 = paaVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                ae9Var = (ae9) paaVar.C1.get(i);
            } else {
                ArrayList arrayList3 = paaVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    ae9Var = (ae9) paaVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (x9aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(x9aVar2);
                x9aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                x9aVar2.h.I();
            }
            x9aVar2.h.p0(b9aVar);
            x9aVar2.y = ae9Var;
            x9aVar2.E = false;
            x9aVar2.d(paaVar.K.contains(ae9Var), false);
            x9aVar2.b = false;
            x9aVar2.invalidate();
            if (i5 == 13) {
                x9aVar2.setDrawable(ry3.g(ae9Var.f));
            } else if (!ae9Var.b && ae9Var.f != null) {
                x9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i6).r.get(ae9Var.f);
                if (tL_availableReaction != null) {
                    nqb f = ls3.f(tL_availableReaction.activate_animation, gyb.g6, 0.2f, null);
                    boolean e = bf6.e(8200);
                    ImageReceiver imageReceiver3 = x9aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(vt5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", ae9Var, 0);
                    } else {
                        ae9 ae9Var2 = ae9Var;
                        imageReceiver3.Y(vt5.b(document4), "60_60_pcache", vt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ae9Var2, 0);
                        ae9Var = ae9Var2;
                    }
                    sy6.d0(i6);
                    sy6.o1(imageReceiver, vt5.b(tL_availableReaction.around_animation), wd9.a());
                } else {
                    x9aVar2.h.f();
                    imageReceiver.f();
                }
                x9aVar2.e = null;
                x9aVar2.d = null;
                x9aVar2.setDrawable(null);
                w9a w9aVar = x9aVar2.K;
                if (w9aVar != null) {
                    w9aVar.setVisibility(8);
                    x9aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && ae9Var.b) {
                    x9aVar2.setDrawable(ry3.g(ae9Var.f));
                }
            } else {
                x9aVar2.s = false;
                x9aVar2.e = new bn(ae9Var.g, (Paint.FontMetricsInt) null);
                x9aVar2.d = null;
                x9aVar2.h.f();
                imageReceiver.f();
                qm qmVar = (qm) b9aVar.m3.get(x9aVar2.e.getDocumentId());
                if (qmVar == null) {
                    cacheType2 = paaVar.getCacheType();
                    qmVar = qm.m(i6, x9aVar2.e.getDocumentId(), null, cacheType2);
                    b9aVar.m3.put(x9aVar2.e.getDocumentId(), qmVar);
                }
                x9aVar2.setDrawable(qmVar);
            }
            if (!ilc.h(i6).p() && i5 == 14 && ae9Var.b && ae9Var.d) {
                x9aVar2.b();
                x9aVar2.K.setVisibility(0);
                x9aVar2.setEmojicon(null);
                return;
            }
            if (ae9Var.e) {
                x9aVar2.setEmojicon(ae9Var.f);
            } else {
                x9aVar2.setEmojicon(null);
            }
            w9a w9aVar2 = x9aVar2.K;
            if (w9aVar2 != null) {
                w9aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            x9a x9aVar3 = (x9a) view;
            x9aVar3.a = false;
            x9aVar3.c = i;
            x9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
            x9aVar3.setDrawable(null);
            ArrayList arrayList4 = paaVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                ae9 ae9Var3 = (ae9) paaVar.C1.get(i);
                x9aVar3.y = ae9Var3;
                long j = ae9Var3.g;
                if (j == 0) {
                    boolean contains2 = paaVar.K.contains(ae9Var3);
                    x9aVar3.E = true;
                    x9aVar3.setDrawable(ry3.g(ae9Var3.f));
                    x9aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !ilc.h(i6).p() && ae9Var3.b && ae9Var3.d) {
                    x9aVar3.b();
                    x9aVar3.K.setVisibility(0);
                } else {
                    w9a w9aVar3 = x9aVar3.K;
                    if (w9aVar3 != null) {
                        w9aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = paaVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) paaVar.F1.get(i - this.h);
                    if (!(document instanceof maa)) {
                        l = null;
                    }
                }
                document = null;
                l = null;
            }
            if (l == null && document == null) {
                contains = false;
            } else {
                if (document != null) {
                    x9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                    x9aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                    x9aVar3.e = bnVar;
                    x9aVar3.d = bnVar.document;
                    contains = hashSet.contains(l);
                }
                qm qmVar2 = (qm) b9aVar.m3.get(x9aVar3.e.getDocumentId());
                if (qmVar2 == null) {
                    cacheType = paaVar.getCacheType();
                    qmVar2 = qm.m(i6, x9aVar3.e.getDocumentId(), null, cacheType);
                    b9aVar.m3.put(x9aVar3.e.getDocumentId(), qmVar2);
                }
                x9aVar3.setDrawable(qmVar2);
            }
            x9aVar3.d(contains, false);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View x9aVar;
        boolean z;
        paa paaVar = this.s;
        if (i == 6) {
            Context context = paaVar.getContext();
            if (paaVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            x9aVar = new t9a(paaVar, context, z);
        } else if (i == 7) {
            x9aVar = new n82(paaVar.getContext(), (byte) 25);
            x9aVar.setTag("searchbox");
        } else {
            x9aVar = new x9a(paaVar, paaVar.getContext());
        }
        if (paaVar.g()) {
            x9aVar.setScaleX(0.0f);
            x9aVar.setScaleY(0.0f);
        }
        return new hh9(x9aVar);
    }
}
