package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class wp6 implements cu5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final et4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public pn6 e;
    public String f;
    public int g;
    public tg3 h;
    public e01 i;

    public wp6(et4 et4Var, ArrayList arrayList, ArrayList arrayList2) {
        cya cyaVar;
        this.a = et4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fu5 fu5Var = (fu5) obj;
            char c = fu5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(fu5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            ug3 ug3Var = (ug3) obj2;
            char e = ug3Var.e();
            char b = ug3Var.b();
            if (e == b) {
                ug3 ug3Var2 = (ug3) hashMap2.get(Character.valueOf(e));
                if (ug3Var2 != null && ug3Var2.e() == ug3Var2.b()) {
                    if (ug3Var2 instanceof cya) {
                        cyaVar = (cya) ug3Var2;
                    } else {
                        cya cyaVar2 = new cya(e);
                        cyaVar2.f(ug3Var2);
                        cyaVar = cyaVar2;
                    }
                    cyaVar.f(ug3Var);
                    hashMap2.put(Character.valueOf(e), cyaVar);
                } else {
                    b(e, ug3Var, hashMap2);
                }
            } else {
                b(e, ug3Var, hashMap2);
                b(b, ug3Var, hashMap2);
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

    public static void b(char c, ug3 ug3Var, HashMap hashMap) {
        if (((ug3) hashMap.put(Character.valueOf(c), ug3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, pn6 pn6Var) {
        isb isbVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        a12 a12Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = pn6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                isbVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    isbVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        fu5 fu5Var = (fu5) it.next();
                        fu5Var.a = this;
                        fu5Var.b = this.e;
                        fu5Var.c = this.f;
                        fu5Var.d = this.g;
                        pn6 b = fu5Var.b();
                        this.g = fu5Var.d;
                        if (b != null) {
                            isbVar = b;
                            break;
                        } else {
                            this.g = i;
                            isbVar = b;
                        }
                    }
                } else {
                    ug3 ug3Var = (ug3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (ug3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < ug3Var.c()) {
                            this.g = i2;
                            a12Var = null;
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
                                if (z && d == ug3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == ug3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            a12Var = new a12(i3, z5, z4);
                        }
                        if (a12Var != null) {
                            int i4 = a12Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            isb isbVar2 = new isb(this.f.substring(i2, i5));
                            boolean z6 = a12Var.c;
                            boolean z7 = a12Var.b;
                            tg3 tg3Var = this.h;
                            tg3 tg3Var2 = new tg3(isbVar2, d, z6, z7, tg3Var);
                            this.h = tg3Var2;
                            tg3Var2.g = i4;
                            tg3Var2.h = i4;
                            if (tg3Var != null) {
                                tg3Var.f = tg3Var2;
                            }
                            isbVar = isbVar2;
                        }
                        isbVar = null;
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
                            isbVar = new isb(this.f.substring(i2, i7));
                        }
                        isbVar = null;
                    }
                }
                if (isbVar == null) {
                    this.g++;
                    isbVar = new isb(String.valueOf(d));
                }
            }
            if (isbVar == null) {
                break;
            }
            pn6Var.b(isbVar);
        }
        e(null);
        pn6 pn6Var2 = (pn6) pn6Var.c;
        pn6 pn6Var3 = (pn6) pn6Var.d;
        if (pn6Var2 == pn6Var3) {
            return;
        }
        iye.b(pn6Var2, pn6Var3);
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

    public final void e(tg3 tg3Var) {
        boolean z;
        pn6 pn6Var;
        HashMap hashMap = new HashMap();
        tg3 tg3Var2 = this.h;
        while (tg3Var2 != null) {
            tg3 tg3Var3 = tg3Var2.e;
            if (tg3Var3 == tg3Var) {
                break;
            }
            tg3Var2 = tg3Var3;
        }
        while (tg3Var2 != null) {
            isb isbVar = tg3Var2.a;
            char c = tg3Var2.b;
            ug3 ug3Var = (ug3) this.d.get(Character.valueOf(c));
            if (tg3Var2.d && ug3Var != null) {
                char e = ug3Var.e();
                tg3 tg3Var4 = tg3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    tg3Var4 = tg3Var4.e;
                    if (tg3Var4 == null || tg3Var4 == tg3Var || tg3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (tg3Var4.c && tg3Var4.b == e) {
                        i = ug3Var.d(tg3Var4, tg3Var2);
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
                        hashMap.put(Character.valueOf(c), tg3Var2.e);
                        if (!tg3Var2.c) {
                            f(tg3Var2);
                        }
                    }
                    tg3Var2 = tg3Var2.f;
                } else {
                    isb isbVar2 = tg3Var4.a;
                    tg3Var4.g -= i;
                    tg3Var2.g -= i;
                    isbVar2.g = gu2.m(i, 0, isbVar2.g);
                    isbVar.g = gu2.m(i, 0, isbVar.g);
                    tg3 tg3Var5 = tg3Var2.e;
                    while (tg3Var5 != null && tg3Var5 != tg3Var4) {
                        tg3 tg3Var6 = tg3Var5.e;
                        f(tg3Var5);
                        tg3Var5 = tg3Var6;
                    }
                    if (isbVar2 != isbVar && (pn6Var = (pn6) isbVar2.f) != isbVar) {
                        iye.b(pn6Var, (pn6) isbVar.e);
                    }
                    ug3Var.a(isbVar2, isbVar, i);
                    if (tg3Var4.g == 0) {
                        tg3Var4.a.g();
                        f(tg3Var4);
                    }
                    if (tg3Var2.g == 0) {
                        tg3 tg3Var7 = tg3Var2.f;
                        isbVar.g();
                        f(tg3Var2);
                        tg3Var2 = tg3Var7;
                    }
                }
            } else {
                tg3Var2 = tg3Var2.f;
            }
        }
        while (true) {
            tg3 tg3Var8 = this.h;
            if (tg3Var8 != null && tg3Var8 != tg3Var) {
                f(tg3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(tg3 tg3Var) {
        tg3 tg3Var2 = tg3Var.e;
        if (tg3Var2 != null) {
            tg3Var2.f = tg3Var.f;
        }
        tg3 tg3Var3 = tg3Var.f;
        if (tg3Var3 == null) {
            this.h = tg3Var2;
        } else {
            tg3Var3.e = tg3Var2;
        }
    }
}
