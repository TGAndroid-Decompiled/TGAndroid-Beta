package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class wm2 {
    public static int c;
    public static final mx8 a = new mx8(new i32((byte) 15), new i32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, n96 n96Var) {
        Object[] spans;
        pm2[] pm2VarArr;
        Object[] spans2;
        um2[] um2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof qm2;
            if (z) {
                int i3 = qm2.b;
                spans = ((qm2) spannable).c(i, i2, pm2.class);
            } else {
                spans = spannable.getSpans(i, i2, pm2.class);
            }
            for (pm2 pm2Var : (pm2[]) spans) {
                d(spannable, i, i2, pm2Var);
                spannable.removeSpan(pm2Var);
            }
            if (z) {
                int i4 = qm2.b;
                spans2 = ((qm2) spannable).c(i, i2, um2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, um2.class);
            }
            for (um2 um2Var : (um2[]) spans2) {
                d(spannable, i, i2, um2Var);
                spannable.removeSpan(um2Var);
            }
            if (n96Var != null) {
                int[] b2 = n96Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new pm2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new um2(i8), i6, i7, 33);
                        }
                    }
                }
            }
        }
    }

    public static SpannableString b(CharSequence charSequence, String str) {
        boolean z;
        if (charSequence == null) {
            charSequence = "";
        }
        String b2 = mx8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            om2 om2Var = new om2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(om2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                qm2 qm2Var = new qm2(charSequence);
                if (z) {
                    linkedHashMap.put(om2Var, qm2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((om2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(qm2Var, 0, qm2Var.length(), b2);
                return qm2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        vm2 vm2Var;
        lx8 lx8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final sm2 sm2Var = new sm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        vm2Var = (vm2) it.next();
                        Spannable spannable2 = (Spannable) vm2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        vm2Var = new vm2(spannable);
                        arrayList.add(vm2Var);
                        break;
                    }
                }
                sm2 sm2Var2 = (sm2) vm2Var.b.put(Long.valueOf(j), sm2Var);
                if (sm2Var2 != null && (lx8Var = sm2Var2.b) != null) {
                    lx8Var.a = null;
                }
            }
            final vm2 vm2Var2 = vm2Var;
            lx8 e2 = a.e(sm2Var.a, str, new jx8() {
                @Override
                public final void a(xq4 xq4Var) {
                    boolean z;
                    vm2 vm2Var3 = vm2.this;
                    long j2 = j;
                    sm2 sm2Var3 = sm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (wm2.d) {
                        Spannable spannable3 = (Spannable) vm2Var3.a.get();
                        if (spannable3 != null && vm2Var3.b.get(Long.valueOf(j2)) == sm2Var3) {
                            if ((spannable3 instanceof qm2) && !((qm2) spannable3).a) {
                                wm2.a(spannable3, i3, i4, (n96) xq4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            bm.g3(new bx6(vm2Var3, j2, sm2Var3, i3, i4, z, xq4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (vm2Var2.b.get(Long.valueOf(j)) == sm2Var) {
                    sm2Var.b = e2;
                } else {
                    e2.a = null;
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        Object um2Var;
        Object um2Var2;
        if (spannable instanceof qm2) {
            qm2 qm2Var = (qm2) spannable;
            int i3 = qm2.b;
            spanStart = qm2Var.b(characterStyle);
            spanEnd = qm2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof pm2) {
                um2Var2 = new pm2(((pm2) characterStyle).a);
            } else {
                um2Var2 = new um2(((um2) characterStyle).b);
            }
            spannable.setSpan(um2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof pm2) {
                um2Var = new pm2(((pm2) characterStyle).a);
            } else {
                um2Var = new um2(((um2) characterStyle).b);
            }
            spannable.setSpan(um2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
