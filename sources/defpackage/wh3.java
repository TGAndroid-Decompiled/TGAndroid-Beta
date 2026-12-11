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
public final class wh3 {
    public final xh3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public wh3(xh3 xh3Var) {
        this.a = xh3Var;
    }

    public final void a(int i, ca7 ca7Var, TLRPC.Chat chat) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        long j;
        boolean z;
        int i5;
        boolean z2;
        if (ca7Var != null && chat != null) {
            i2 = ca7Var.f1();
        } else {
            i2 = 0;
        }
        if (this.b != i2 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = i2;
            TextPaint textPaint = jwb.E0[0];
            if (chat != null) {
                ArrayList l = li7.s1(i).j4.l(chat.id);
                if (l != null && !l.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(l);
                    Collections.sort(arrayList2, Comparator$CC.comparingInt(new gn((byte) 4)));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (ca7Var != null && !ve2.p0(chat)) {
                        j = ca7.c2(i, ca7Var.k, true, false);
                        i4 = 1;
                        arrayList = arrayList2;
                        TLRPC.TL_forumTopic f = li7.s1(i).j4.f(chat.id, j);
                        if (f != null) {
                            CharSequence k = zr4.k(f, textPaint, null);
                            spannableStringBuilder.append(k);
                            if (f.unread_count > 0) {
                                i5 = k.length();
                            } else {
                                i5 = 0;
                            }
                            this.c = k.length();
                            if (ca7Var.P3()) {
                                this.d = false;
                                z2 = false;
                            } else {
                                if (f.unread_count > 0) {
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
                            spannableStringBuilder.setSpan(new vh3(am.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
                    if (ve2.p0(chat)) {
                        this.f = new HashMap();
                        int i6 = 0;
                        while (i6 < Math.min(4, arrayList.size())) {
                            if (spannableStringBuilder.length() != 0) {
                                spannableStringBuilder.append((CharSequence) "  ");
                            }
                            ArrayList arrayList3 = arrayList;
                            long n = fi3.n(((TLRPC.TL_forumTopic) arrayList3.get(i6)).from_id);
                            od0 od0Var = new od0(i, this.a);
                            od0Var.h = false;
                            od0Var.c(n);
                            this.f.put(Long.valueOf(n), od0Var);
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fi3.k(djc.t0, n));
                            valueOf.insert(0, (CharSequence) "  ");
                            valueOf.setSpan(od0Var, 0, i4, 33);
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
                                spannableStringBuilder.append(zr4.k((TLRPC.ForumTopic) arrayList4.get(i7), textPaint, null));
                                z3 = false;
                            }
                        }
                    }
                    if (i5 > 0) {
                        Typeface o = am.o();
                        int i8 = jwb.X8;
                        ?? metricAffectingSpan = new MetricAffectingSpan();
                        metricAffectingSpan.a = o;
                        metricAffectingSpan.c = i8;
                        metricAffectingSpan.b = jwb.x0(null, i8, false);
                        spannableStringBuilder.setSpan(metricAffectingSpan, 0, Math.min(spannableStringBuilder.length(), i5 + 2), 0);
                    }
                    this.g = spannableStringBuilder;
                } else if (!li7.s1(i).j4.e(chat.id)) {
                    li7.s1(i).j4.n(0, chat.id, true);
                    this.g = jh6.M0(2131748506, null);
                    this.e = true;
                } else {
                    if (ve2.p0(chat)) {
                        i3 = 2131747852;
                    } else {
                        i3 = 2131747799;
                    }
                    this.g = jh6.M0(i3, null);
                }
            }
        }
    }
}
