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
public final class zl3 {
    public final am3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public zl3(am3 am3Var) {
        this.a = am3Var;
    }

    public final void a(int i, qh7 qh7Var, TLRPC.Chat chat) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        long j;
        boolean z;
        int i5;
        boolean z2;
        if (qh7Var != null && chat != null) {
            i2 = qh7Var.i1();
        } else {
            i2 = 0;
        }
        if (this.b != i2 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i2;
            TextPaint textPaint = d7c.C0[0];
            if (chat != null) {
                ArrayList m = cq7.w1(i).m4.m(chat.id);
                if (m != null && !m.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(m);
                    Collections.sort(arrayList2, Comparator$CC.comparingInt(new jo((byte) 4)));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (qh7Var != null && !fh2.p0(chat)) {
                        j = qh7.i2(i, qh7Var.k, true, false);
                        i4 = 1;
                        arrayList = arrayList2;
                        TLRPC.TL_forumTopic g = cq7.w1(i).m4.g(chat.id, j);
                        if (g != null) {
                            CharSequence j2 = nx4.j(g, textPaint, null);
                            spannableStringBuilder.append(j2);
                            if (g.unread_count > 0) {
                                i5 = j2.length();
                            } else {
                                i5 = 0;
                            }
                            this.c = j2.length();
                            if (qh7Var.a4()) {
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
                            spannableStringBuilder.setSpan(new yl3(cn.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
                    if (fh2.p0(chat)) {
                        this.f = new HashMap();
                        int i6 = 0;
                        while (i6 < Math.min(4, arrayList.size())) {
                            if (spannableStringBuilder.length() != 0) {
                                spannableStringBuilder.append((CharSequence) "  ");
                            }
                            ArrayList arrayList3 = arrayList;
                            long n = im3.n(((TLRPC.TL_forumTopic) arrayList3.get(i6)).from_id);
                            af0 af0Var = new af0(i, this.a);
                            af0Var.h = false;
                            af0Var.c(n);
                            this.f.put(Long.valueOf(n), af0Var);
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(im3.k(yuc.w0, n));
                            valueOf.insert(0, (CharSequence) "  ");
                            valueOf.setSpan(af0Var, 0, i4, 33);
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
                                spannableStringBuilder.append(nx4.j((TLRPC.ForumTopic) arrayList4.get(i7), textPaint, null));
                                z3 = false;
                            }
                        }
                    }
                    if (i5 > 0) {
                        Typeface o = cn.o();
                        int i8 = d7c.R8;
                        ?? metricAffectingSpan = new MetricAffectingSpan();
                        metricAffectingSpan.a = o;
                        metricAffectingSpan.c = i8;
                        metricAffectingSpan.b = d7c.v0(null, i8, false);
                        spannableStringBuilder.setSpan(metricAffectingSpan, 0, Math.min(spannableStringBuilder.length(), i5 + 2), 0);
                    }
                    this.g = spannableStringBuilder;
                } else if (!cq7.w1(i).m4.f(chat.id)) {
                    cq7.w1(i).m4.o(0, chat.id, true);
                    this.g = uo6.M0(2131748418, null);
                    this.e = true;
                } else {
                    if (fh2.p0(chat)) {
                        i3 = 2131747759;
                    } else {
                        i3 = 2131747706;
                    }
                    this.g = uo6.M0(i3, null);
                }
            }
        }
    }
}
