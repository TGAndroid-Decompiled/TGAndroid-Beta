package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class wr6 implements aw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final vt4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public pp6 e;
    public String f;
    public int g;
    public jh3 h;
    public j01 i;

    public wr6(vt4 vt4Var, ArrayList arrayList, ArrayList arrayList2) {
        c0b c0bVar;
        this.a = vt4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dw5 dw5Var = (dw5) obj;
            char c = dw5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(dw5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            kh3 kh3Var = (kh3) obj2;
            char e = kh3Var.e();
            char b = kh3Var.b();
            if (e == b) {
                kh3 kh3Var2 = (kh3) hashMap2.get(Character.valueOf(e));
                if (kh3Var2 != null && kh3Var2.e() == kh3Var2.b()) {
                    if (kh3Var2 instanceof c0b) {
                        c0bVar = (c0b) kh3Var2;
                    } else {
                        c0b c0bVar2 = new c0b(e);
                        c0bVar2.f(kh3Var2);
                        c0bVar = c0bVar2;
                    }
                    c0bVar.f(kh3Var);
                    hashMap2.put(Character.valueOf(e), c0bVar);
                } else {
                    b(e, kh3Var, hashMap2);
                }
            } else {
                b(e, kh3Var, hashMap2);
                b(b, kh3Var, hashMap2);
            }
        }
        this.d = hashMap2;
        Set<Character> keySet = this.c.keySet();
        Set<Character> keySet2 = hashMap2.keySet();
        BitSet bitSet = new BitSet();
        for (Character ch : keySet) {
            bitSet.set(ch.charValue());
        }
        for (Character ch2 : keySet2) {
            bitSet.set(ch2.charValue());
        }
        this.b = bitSet;
    }

    public static void b(char c, kh3 kh3Var, HashMap hashMap) {
        if (((kh3) hashMap.put(Character.valueOf(c), kh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, pp6 pp6Var) {
        nub nubVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        b12 b12Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = pp6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                nubVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    nubVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        dw5 dw5Var = (dw5) it.next();
                        dw5Var.a = this;
                        dw5Var.b = this.e;
                        dw5Var.c = this.f;
                        dw5Var.d = this.g;
                        pp6 b = dw5Var.b();
                        this.g = dw5Var.d;
                        if (b != null) {
                            nubVar = b;
                            break;
                        } else {
                            this.g = i;
                            nubVar = b;
                        }
                    }
                } else {
                    kh3 kh3Var = (kh3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (kh3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < kh3Var.c()) {
                            this.g = i2;
                            b12Var = null;
                        } else {
                            String str2 = "\n";
                            if (i2 == 0) {
                                substring = "\n";
                            } else {
                                substring = this.f.substring(i2 - 1, i2);
                            }
                            char d2 = d();
                            if (d2 != 0) {
                                str2 = String.valueOf(d2);
                            }
                            Pattern pattern = j;
                            boolean matches = pattern.matcher(substring).matches();
                            Pattern pattern2 = l;
                            boolean matches2 = pattern2.matcher(substring).matches();
                            boolean matches3 = pattern.matcher(str2).matches();
                            boolean matches4 = pattern2.matcher(str2).matches();
                            if (!matches4 && (!matches3 || matches2 || matches)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!matches2 && (!matches || matches4 || matches3)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (d == '_') {
                                if (z && (!z2 || matches)) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z2 && (!z || matches3)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                if (z && d == kh3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == kh3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            b12Var = new b12(i3, z5, z4);
                        }
                        if (b12Var != null) {
                            int i4 = b12Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            nub nubVar2 = new nub(this.f.substring(i2, i5));
                            boolean z6 = b12Var.c;
                            boolean z7 = b12Var.b;
                            jh3 jh3Var = this.h;
                            jh3 jh3Var2 = new jh3(nubVar2, d, z6, z7, jh3Var);
                            this.h = jh3Var2;
                            jh3Var2.g = i4;
                            jh3Var2.h = i4;
                            if (jh3Var != null) {
                                jh3Var.f = jh3Var2;
                            }
                            nubVar = nubVar2;
                        }
                        nubVar = null;
                    } else {
                        int length = this.f.length();
                        while (true) {
                            int i6 = this.g;
                            if (i6 == length) {
                                break;
                            }
                            if (this.b.get(this.f.charAt(i6))) {
                                break;
                            }
                            this.g++;
                        }
                        int i7 = this.g;
                        if (i2 != i7) {
                            nubVar = new nub(this.f.substring(i2, i7));
                        }
                        nubVar = null;
                    }
                }
                if (nubVar == null) {
                    this.g++;
                    nubVar = new nub(String.valueOf(d));
                }
            }
            if (nubVar == null) {
                break;
            }
            pp6Var.b(nubVar);
        }
        e(null);
        pp6 pp6Var2 = (pp6) pp6Var.c;
        pp6 pp6Var3 = (pp6) pp6Var.d;
        if (pp6Var2 == pp6Var3) {
            return;
        }
        o0f.b(pp6Var2, pp6Var3);
    }

    public final String c(Pattern pattern) {
        if (this.g >= this.f.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f);
        matcher.region(this.g, this.f.length());
        if (!matcher.find()) {
            return null;
        }
        this.g = matcher.end();
        return matcher.group();
    }

    public final char d() {
        if (this.g < this.f.length()) {
            return this.f.charAt(this.g);
        }
        return (char) 0;
    }

    public final void e(jh3 jh3Var) {
        boolean z;
        pp6 pp6Var;
        HashMap hashMap = new HashMap();
        jh3 jh3Var2 = this.h;
        while (jh3Var2 != null) {
            jh3 jh3Var3 = jh3Var2.e;
            if (jh3Var3 == jh3Var) {
                break;
            }
            jh3Var2 = jh3Var3;
        }
        while (jh3Var2 != null) {
            nub nubVar = jh3Var2.a;
            char c = jh3Var2.b;
            kh3 kh3Var = (kh3) this.d.get(Character.valueOf(c));
            if (jh3Var2.d && kh3Var != null) {
                char e = kh3Var.e();
                jh3 jh3Var4 = jh3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    jh3Var4 = jh3Var4.e;
                    if (jh3Var4 == null || jh3Var4 == jh3Var || jh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (jh3Var4.c && jh3Var4.b == e) {
                        i = kh3Var.d(jh3Var4, jh3Var2);
                        z2 = true;
                        if (i > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (!z2) {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), jh3Var2.e);
                        if (!jh3Var2.c) {
                            f(jh3Var2);
                        }
                    }
                    jh3Var2 = jh3Var2.f;
                } else {
                    nub nubVar2 = jh3Var4.a;
                    jh3Var4.g -= i;
                    jh3Var2.g -= i;
                    nubVar2.g = zu2.l(i, 0, nubVar2.g);
                    nubVar.g = zu2.l(i, 0, nubVar.g);
                    jh3 jh3Var5 = jh3Var2.e;
                    while (jh3Var5 != null && jh3Var5 != jh3Var4) {
                        jh3 jh3Var6 = jh3Var5.e;
                        f(jh3Var5);
                        jh3Var5 = jh3Var6;
                    }
                    if (nubVar2 != nubVar && (pp6Var = (pp6) nubVar2.f) != nubVar) {
                        o0f.b(pp6Var, (pp6) nubVar.e);
                    }
                    kh3Var.a(nubVar2, nubVar, i);
                    if (jh3Var4.g == 0) {
                        jh3Var4.a.g();
                        f(jh3Var4);
                    }
                    if (jh3Var2.g == 0) {
                        jh3 jh3Var7 = jh3Var2.f;
                        nubVar.g();
                        f(jh3Var2);
                        jh3Var2 = jh3Var7;
                    }
                }
            } else {
                jh3Var2 = jh3Var2.f;
            }
        }
        while (true) {
            jh3 jh3Var8 = this.h;
            if (jh3Var8 != null && jh3Var8 != jh3Var) {
                f(jh3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(jh3 jh3Var) {
        jh3 jh3Var2 = jh3Var.e;
        if (jh3Var2 != null) {
            jh3Var2.f = jh3Var.f;
        }
        jh3 jh3Var3 = jh3Var.f;
        if (jh3Var3 == null) {
            this.h = jh3Var2;
        } else {
            jh3Var3.e = jh3Var2;
        }
    }
}
