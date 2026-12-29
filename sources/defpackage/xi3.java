package defpackage;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class xi3 {
    public final yi3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public xi3(yi3 yi3Var) {
        this.a = yi3Var;
    }

    public final void a(int i, dc7 dc7Var, bxb bxbVar) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        long j;
        boolean z;
        int i5;
        boolean z2;
        if (dc7Var != null && bxbVar != null) {
            i2 = dc7Var.j1();
        } else {
            i2 = 0;
        }
        if (this.b != i2 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i2;
            TextPaint textPaint = yle.C0[0];
            if (bxbVar != null) {
                ArrayList m = mk7.w1(i).m4.m(bxbVar.id);
                if (m != null && !m.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(m);
                    Collections.sort(arrayList2, Comparator$CC.comparingInt(new tn((byte) 4)));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (dc7Var != null && !qe2.p0(bxbVar)) {
                        j = dc7.j2(i, dc7Var.k, true, false);
                        i4 = 1;
                        arrayList = arrayList2;
                        TLRPC.TL_forumTopic g = mk7.w1(i).m4.g(bxbVar.id, j);
                        if (g != null) {
                            CharSequence j2 = lt4.j(g, textPaint, null);
                            spannableStringBuilder.append(j2);
                            if (g.unread_count > 0) {
                                i5 = j2.length();
                            } else {
                                i5 = 0;
                            }
                            this.c = j2.length();
                            if (dc7Var.c4()) {
                                this.d = false;
                                z2 = false;
                            } else {
                                if (g.unread_count > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                this.d = z2;
                            }
                        } else {
                            this.d = false;
                            z2 = false;
                            i5 = 0;
                        }
                        if (z2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            spannableStringBuilder.setSpan(new wi3(nm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        i4 = 1;
                        arrayList = arrayList2;
                        j = 0;
                        z = false;
                        i5 = 0;
                    }
                    if (qe2.p0(bxbVar)) {
                        this.f = new HashMap();
                        int i6 = 0;
                        while (i6 < Math.min(4, arrayList.size())) {
                            if (spannableStringBuilder.length() != 0) {
                                spannableStringBuilder.append((CharSequence) "  ");
                            }
                            ArrayList arrayList3 = arrayList;
                            long n = gj3.n(((TLRPC.TL_forumTopic) arrayList3.get(i6)).from_id);
                            fe0 fe0Var = new fe0(i, this.a);
                            fe0Var.h = false;
                            fe0Var.c(n);
                            this.f.put(Long.valueOf(n), fe0Var);
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(gj3.k(t9f.w0, n));
                            valueOf.insert(0, (CharSequence) "  ");
                            valueOf.setSpan(fe0Var, 0, i4, 33);
                            spannableStringBuilder.append((CharSequence) valueOf);
                            i6++;
                            arrayList = arrayList3;
                            i4 = 1;
                        }
                    } else {
                        ArrayList arrayList4 = arrayList;
                        boolean z3 = true;
                        for (int i7 = 0; i7 < Math.min(4, arrayList4.size()); i7++) {
                            TextPaint textPaint2 = textPaint;
                            if (((TLRPC.TL_forumTopic) arrayList4.get(i7)).id == j) {
                                textPaint = textPaint2;
                            } else {
                                if (spannableStringBuilder.length() != 0) {
                                    if (z3 && z) {
                                        spannableStringBuilder.append((CharSequence) " ");
                                    } else {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                }
                                textPaint = textPaint2;
                                spannableStringBuilder.append(lt4.j((TLRPC.ForumTopic) arrayList4.get(i7), textPaint, null));
                                z3 = false;
                            }
                        }
                    }
                    if (i5 > 0) {
                        Typeface o = nm.o();
                        int i8 = yle.R8;
                        ?? metricAffectingSpan = new MetricAffectingSpan();
                        metricAffectingSpan.a = o;
                        metricAffectingSpan.c = i8;
                        metricAffectingSpan.b = yle.v0(null, i8, false);
                        spannableStringBuilder.setSpan(metricAffectingSpan, 0, Math.min(spannableStringBuilder.length(), i5 + 2), 0);
                    }
                    this.g = spannableStringBuilder;
                } else if (!mk7.w1(i).m4.f(bxbVar.id)) {
                    mk7.w1(i).m4.o(0, bxbVar.id, true);
                    this.g = fj6.M0(2131748415, null);
                    this.e = true;
                } else {
                    if (qe2.p0(bxbVar)) {
                        i3 = 2131747726;
                    } else {
                        i3 = 2131747673;
                    }
                    this.g = fj6.M0(i3, null);
                }
            }
        }
    }
}
