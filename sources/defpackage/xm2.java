package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
public abstract class xm2 {
    public static int c;
    public static final tv8 a = new tv8(new p32((byte) 15), new p32((byte) 16));
    public static final LinkedHashMap b = new LinkedHashMap(8, 0.75f, true);
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    public static void a(Spannable spannable, int i, int i2, y86 y86Var) {
        Object[] spans;
        qm2[] qm2VarArr;
        Object[] spans2;
        vm2[] vm2VarArr;
        if (i != i2) {
            boolean z = spannable instanceof rm2;
            if (z) {
                int i3 = rm2.b;
                spans = ((rm2) spannable).c(i, i2, qm2.class);
            } else {
                spans = spannable.getSpans(i, i2, qm2.class);
            }
            for (qm2 qm2Var : (qm2[]) spans) {
                d(spannable, i, i2, qm2Var);
                spannable.removeSpan(qm2Var);
            }
            if (z) {
                int i4 = rm2.b;
                spans2 = ((rm2) spannable).c(i, i2, vm2.class);
            } else {
                spans2 = spannable.getSpans(i, i2, vm2.class);
            }
            for (vm2 vm2Var : (vm2[]) spans2) {
                d(spannable, i, i2, vm2Var);
                spannable.removeSpan(vm2Var);
            }
            if (y86Var != null) {
                int[] b2 = y86Var.b();
                for (int i5 = 0; i5 < b2.length; i5 += 3) {
                    int i6 = b2[i5] + i;
                    int i7 = b2[i5 + 1] + i;
                    int i8 = b2[i5 + 2];
                    if (i6 >= i && i7 <= i2 && i6 < i7) {
                        int i9 = i8 & 255;
                        if (i9 != 0) {
                            spannable.setSpan(new qm2(i9), i6, i7, 33);
                        }
                        if ((i8 & 768) != 0) {
                            spannable.setSpan(new vm2(i8), i6, i7, 33);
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
        String b2 = tv8.b(str);
        if (!b2.isEmpty() && charSequence.length() != 0) {
            String charSequence2 = charSequence.toString();
            pm2 pm2Var = new pm2(b2, charSequence2);
            if (!(charSequence instanceof Spanned) && charSequence2.length() <= 65536) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                if (z) {
                    SpannableString spannableString = (SpannableString) linkedHashMap.get(pm2Var);
                    if (spannableString != null) {
                        return spannableString;
                    }
                }
                rm2 rm2Var = new rm2(charSequence);
                if (z) {
                    linkedHashMap.put(pm2Var, rm2Var);
                    c += charSequence2.length();
                    while (true) {
                        LinkedHashMap linkedHashMap2 = b;
                        if (linkedHashMap2.size() <= 8 && c <= 65536) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
                        c -= ((pm2) entry.getKey()).b.length();
                        linkedHashMap2.remove(entry.getKey());
                    }
                }
                c(rm2Var, 0, rm2Var.length(), b2);
                return rm2Var;
            }
        }
        return new SpannableString(charSequence);
    }

    public static void c(Spannable spannable, final int i, final int i2, String str) {
        wm2 wm2Var;
        sv8 sv8Var;
        if (spannable == null) {
            return;
        }
        if (i >= 0 && i2 >= i && i2 <= spannable.length()) {
            final tm2 tm2Var = new tm2(spannable.subSequence(i, i2).toString());
            final long j = (i << 32) | (i2 & 4294967295L);
            synchronized (d) {
                ArrayList arrayList = e;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        wm2Var = (wm2) it.next();
                        Spannable spannable2 = (Spannable) wm2Var.a.get();
                        if (spannable2 == null) {
                            it.remove();
                        } else if (spannable2 == spannable) {
                            break;
                        }
                    } else {
                        wm2Var = new wm2(spannable);
                        arrayList.add(wm2Var);
                        break;
                    }
                }
                tm2 tm2Var2 = (tm2) wm2Var.b.put(Long.valueOf(j), tm2Var);
                if (tm2Var2 != null && (sv8Var = tm2Var2.b) != null) {
                    sv8Var.a = null;
                }
            }
            final wm2 wm2Var2 = wm2Var;
            sv8 d2 = a.d(tm2Var.a, str, new qv8() {
                @Override
                public final void a(xt4 xt4Var) {
                    boolean z;
                    wm2 wm2Var3 = wm2.this;
                    long j2 = j;
                    tm2 tm2Var3 = tm2Var;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (xm2.d) {
                        Spannable spannable3 = (Spannable) wm2Var3.a.get();
                        if (spannable3 != null && wm2Var3.b.get(Long.valueOf(j2)) == tm2Var3) {
                            if ((spannable3 instanceof rm2) && !((rm2) spannable3).a) {
                                xm2.a(spannable3, i3, i4, (y86) xt4Var.b);
                                z = true;
                            } else {
                                z = false;
                            }
                            bm.f3(new nm2(wm2Var3, j2, tm2Var3, i3, i4, z, xt4Var));
                        }
                    }
                }
            });
            synchronized (d) {
                if (wm2Var2.b.get(Long.valueOf(j)) == tm2Var) {
                    tm2Var.b = d2;
                } else {
                    d2.a = null;
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public static void d(Spannable spannable, int i, int i2, CharacterStyle characterStyle) {
        int spanStart;
        int spanEnd;
        Object vm2Var;
        Object vm2Var2;
        if (spannable instanceof rm2) {
            rm2 rm2Var = (rm2) spannable;
            int i3 = rm2.b;
            spanStart = rm2Var.b(characterStyle);
            spanEnd = rm2Var.a(characterStyle);
        } else {
            spanStart = spannable.getSpanStart(characterStyle);
            spanEnd = spannable.getSpanEnd(characterStyle);
        }
        if (spanStart >= 0 && spanStart < i) {
            if (characterStyle instanceof qm2) {
                vm2Var2 = new qm2(((qm2) characterStyle).a);
            } else {
                vm2Var2 = new vm2(((vm2) characterStyle).b);
            }
            spannable.setSpan(vm2Var2, spanStart, Math.min(i, spanEnd), 33);
        }
        if (spanEnd > i2) {
            if (characterStyle instanceof qm2) {
                vm2Var = new qm2(((qm2) characterStyle).a);
            } else {
                vm2Var = new vm2(((vm2) characterStyle).b);
            }
            spannable.setSpan(vm2Var, Math.max(i2, spanStart), spanEnd, 33);
        }
    }
}
