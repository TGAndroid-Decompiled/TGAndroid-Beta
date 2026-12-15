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
public final class w9a extends dg9 {
    public int c;
    public int d;
    public int h;
    public final naa s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public w9a(naa naaVar) {
        this.s = naaVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void E(boolean z) {
        naa naaVar = this.s;
        int i = naaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = naaVar.C1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < naaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, naaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = naaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < naaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, naaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = naaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < naaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, naaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = naaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (naaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (naaVar.I1 != z2) {
            naaVar.I1 = z2;
            ValueAnimator valueAnimator = naaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            naaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new s8a(naaVar, z2, (byte) 1));
            naaVar.J1.addListener(new f9a(naaVar, z2, (byte) 1));
            naaVar.J1.setInterpolator(f73.h);
            naaVar.J1.setDuration(100L);
            naaVar.J1.start();
            if (z2) {
                naa.D(naaVar.W, naaVar.m0);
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
        naa naaVar = this.s;
        int i3 = naaVar.a0;
        if (i != this.e && i != this.f) {
            if (i3 == 14) {
                ArrayList arrayList = naaVar.D1;
                if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                    return 4;
                }
            } else {
                int i4 = this.c;
                if (i > i4 && (i - i4) - 1 < naaVar.E1.size()) {
                    return 5;
                }
            }
            ArrayList arrayList2 = naaVar.C1;
            if (arrayList2 != null) {
                int i5 = this.d;
                if (i <= i5 || (i - i5) - 1 >= arrayList2.size() || (i3 != 13 && ((yd9) naaVar.C1.get((i - this.d) - 1)).g == 0)) {
                    int i6 = i - this.h;
                    if (i6 >= 0 && i6 < naaVar.F1.size()) {
                        if (!(naaVar.F1.get(i - this.h) instanceof kaa)) {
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
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        yd9 yd9Var;
        int cacheType2;
        int i4;
        int indexOf;
        naa naaVar = this.s;
        HashSet hashSet = naaVar.L;
        int i5 = naaVar.a0;
        int i6 = naaVar.W;
        z8a z8aVar = naaVar.j0;
        int i7 = fh9Var.f;
        View view = fh9Var.a;
        if (i7 == 6) {
            r9a r9aVar = (r9a) view;
            ArrayList arrayList = naaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) naaVar.F1.get(i - this.h);
                if (document2 instanceof kaa) {
                    CharSequence charSequence = ((kaa) document2).a;
                    String str = naaVar.B1;
                    r9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(eyb.u0(eyb.Gf, r9aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    r9aVar.a.setText(charSequence);
                    r9aVar.b(false);
                }
            } else if (i == this.e) {
                r9aVar.a(ii6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                r9aVar.a(ii6.M0(2131744436, null), false);
            } else {
                r9aVar.a(ii6.M0(2131754751, null), false);
            }
            r9aVar.c.setVisibility(8);
        } else if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) naaVar.E1.get((i - this.c) - 1);
            v9a v9aVar = (v9a) view;
            v9aVar.a(z8aVar);
            v9aVar.h.Z(tt5.b(document3), "100_100_firstframe", null, null, ls3.f(document3, eyb.g6, 0.2f, null), 0L, "tgs", document3, 0);
            v9aVar.R = true;
            v9aVar.d = document3;
            v9aVar.e = null;
        } else if (i7 == 4) {
            v9a v9aVar2 = (v9a) view;
            v9aVar2.c = i;
            ImageReceiver imageReceiver = v9aVar2.n;
            ArrayList arrayList2 = naaVar.C1;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                yd9Var = (yd9) naaVar.C1.get(i);
            } else {
                ArrayList arrayList3 = naaVar.D1;
                if (arrayList3 != null && i >= (i3 = this.c) && i - i3 < arrayList3.size()) {
                    yd9Var = (yd9) naaVar.D1.get(i - this.c);
                } else {
                    return;
                }
            }
            if (v9aVar2.h == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(v9aVar2);
                v9aVar2.h = imageReceiver2;
                imageReceiver2.m0(7);
                v9aVar2.h.I();
            }
            v9aVar2.h.p0(z8aVar);
            v9aVar2.y = yd9Var;
            v9aVar2.E = false;
            v9aVar2.d(naaVar.K.contains(yd9Var), false);
            v9aVar2.b = false;
            v9aVar2.invalidate();
            if (i5 == 13) {
                v9aVar2.setDrawable(ry3.g(yd9Var.f));
            } else if (!yd9Var.b && yd9Var.f != null) {
                v9aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(i6).r.get(yd9Var.f);
                if (tL_availableReaction != null) {
                    lqb f = ls3.f(tL_availableReaction.activate_animation, eyb.g6, 0.2f, null);
                    boolean e = ze6.e(8200);
                    ImageReceiver imageReceiver3 = v9aVar2.h;
                    TLRPC.Document document4 = tL_availableReaction.select_animation;
                    if (!e) {
                        imageReceiver3.Z(tt5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", yd9Var, 0);
                    } else {
                        yd9 yd9Var2 = yd9Var;
                        imageReceiver3.Y(tt5.b(document4), "60_60_pcache", tt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", yd9Var2, 0);
                        yd9Var = yd9Var2;
                    }
                    qy6.d0(i6);
                    qy6.o1(imageReceiver, tt5.b(tL_availableReaction.around_animation), ud9.a());
                } else {
                    v9aVar2.h.f();
                    imageReceiver.f();
                }
                v9aVar2.e = null;
                v9aVar2.d = null;
                v9aVar2.setDrawable(null);
                u9a u9aVar = v9aVar2.K;
                if (u9aVar != null) {
                    u9aVar.setVisibility(8);
                    v9aVar2.K.setImageReceiver(null);
                }
                if (tL_availableReaction == null && yd9Var.b) {
                    v9aVar2.setDrawable(ry3.g(yd9Var.f));
                }
            } else {
                v9aVar2.s = false;
                v9aVar2.e = new bn(yd9Var.g, (Paint.FontMetricsInt) null);
                v9aVar2.d = null;
                v9aVar2.h.f();
                imageReceiver.f();
                qm qmVar = (qm) z8aVar.m3.get(v9aVar2.e.getDocumentId());
                if (qmVar == null) {
                    cacheType2 = naaVar.getCacheType();
                    qmVar = qm.m(i6, v9aVar2.e.getDocumentId(), null, cacheType2);
                    z8aVar.m3.put(v9aVar2.e.getDocumentId(), qmVar);
                }
                v9aVar2.setDrawable(qmVar);
            }
            if (!glc.h(i6).p() && i5 == 14 && yd9Var.b && yd9Var.d) {
                v9aVar2.b();
                v9aVar2.K.setVisibility(0);
                v9aVar2.setEmojicon(null);
                return;
            }
            if (yd9Var.e) {
                v9aVar2.setEmojicon(yd9Var.f);
            } else {
                v9aVar2.setEmojicon(null);
            }
            u9a u9aVar2 = v9aVar2.K;
            if (u9aVar2 != null) {
                u9aVar2.setVisibility(4);
            }
        } else if (i7 == 3) {
            v9a v9aVar3 = (v9a) view;
            v9aVar3.a = false;
            v9aVar3.c = i;
            v9aVar3.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
            v9aVar3.setDrawable(null);
            ArrayList arrayList4 = naaVar.C1;
            if (arrayList4 != null && i >= 0 && i < arrayList4.size()) {
                yd9 yd9Var3 = (yd9) naaVar.C1.get(i);
                v9aVar3.y = yd9Var3;
                long j = yd9Var3.g;
                if (j == 0) {
                    boolean contains2 = naaVar.K.contains(yd9Var3);
                    v9aVar3.E = true;
                    v9aVar3.setDrawable(ry3.g(yd9Var3.f));
                    v9aVar3.d(contains2, false);
                    return;
                }
                l = Long.valueOf(j);
                if (i5 == 14 && !glc.h(i6).p() && yd9Var3.b && yd9Var3.d) {
                    v9aVar3.b();
                    v9aVar3.K.setVisibility(0);
                } else {
                    u9a u9aVar3 = v9aVar3.K;
                    if (u9aVar3 != null) {
                        u9aVar3.setVisibility(4);
                    }
                }
                document = null;
            } else {
                ArrayList arrayList5 = naaVar.F1;
                if (arrayList5 != null && (i2 = i - this.h) >= 0 && i2 < arrayList5.size()) {
                    document = (TLRPC.Document) naaVar.F1.get(i - this.h);
                    if (!(document instanceof kaa)) {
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
                    v9aVar3.e = new bn(document, (Paint.FontMetricsInt) null);
                    v9aVar3.d = document;
                    contains = hashSet.contains(Long.valueOf(document.id));
                } else {
                    bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                    v9aVar3.e = bnVar;
                    v9aVar3.d = bnVar.document;
                    contains = hashSet.contains(l);
                }
                qm qmVar2 = (qm) z8aVar.m3.get(v9aVar3.e.getDocumentId());
                if (qmVar2 == null) {
                    cacheType = naaVar.getCacheType();
                    qmVar2 = qm.m(i6, v9aVar3.e.getDocumentId(), null, cacheType);
                    z8aVar.m3.put(v9aVar3.e.getDocumentId(), qmVar2);
                }
                v9aVar3.setDrawable(qmVar2);
            }
            v9aVar3.d(contains, false);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View v9aVar;
        boolean z;
        naa naaVar = this.s;
        if (i == 6) {
            Context context = naaVar.getContext();
            if (naaVar.a0 == 6) {
                z = true;
            } else {
                z = false;
            }
            v9aVar = new r9a(naaVar, context, z);
        } else if (i == 7) {
            v9aVar = new n82(naaVar.getContext(), (byte) 25);
            v9aVar.setTag("searchbox");
        } else {
            v9aVar = new v9a(naaVar, naaVar.getContext());
        }
        if (naaVar.g()) {
            v9aVar.setScaleX(0.0f);
            v9aVar.setScaleY(0.0f);
        }
        return new fh9(v9aVar);
    }
}
