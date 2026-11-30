package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class yr5 implements wr5 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final HashMap c;
    public final wn4 d;
    public String e;
    public int f;
    public af3 g;
    public bz0 h;

    public yr5(wn4 wn4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new lx((byte) 0), new lx((byte) 1)), hashMap);
        c((ArrayList) wn4Var.b, hashMap);
        this.c = hashMap;
        Set<Character> keySet = hashMap.keySet();
        BitSet bitSet = new BitSet();
        for (Character ch : keySet) {
            bitSet.set(ch.charValue());
        }
        this.b = bitSet;
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        this.a = bitSet2;
        this.d = wn4Var;
    }

    public static void b(char c, bf3 bf3Var, HashMap hashMap) {
        if (((bf3) hashMap.put(Character.valueOf(c), bf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        hua huaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bf3 bf3Var = (bf3) it.next();
            char e = bf3Var.e();
            char b = bf3Var.b();
            if (e == b) {
                bf3 bf3Var2 = (bf3) hashMap.get(Character.valueOf(e));
                if (bf3Var2 != null && bf3Var2.e() == bf3Var2.b()) {
                    if (bf3Var2 instanceof hua) {
                        huaVar = (hua) bf3Var2;
                    } else {
                        hua huaVar2 = new hua(e);
                        huaVar2.f(bf3Var2);
                        huaVar = huaVar2;
                    }
                    huaVar.f(bf3Var);
                    hashMap.put(Character.valueOf(e), huaVar);
                } else {
                    b(e, bf3Var, hashMap);
                }
            } else {
                b(e, bf3Var, hashMap);
                b(b, bf3Var, hashMap);
            }
        }
    }

    public static void e(nob nobVar, nob nobVar2, int i2) {
        if (nobVar != null && nobVar2 != null && nobVar != nobVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(nobVar.g);
            hl6 hl6Var = (hl6) nobVar2.f;
            for (hl6 hl6Var2 = (hl6) nobVar.f; hl6Var2 != hl6Var; hl6Var2 = (hl6) hl6Var2.f) {
                sb.append(((nob) hl6Var2).g);
                hl6Var2.g();
            }
            nobVar.g = sb.toString();
        }
    }

    public static void f(hl6 hl6Var, hl6 hl6Var2) {
        nob nobVar = null;
        nob nobVar2 = null;
        int i2 = 0;
        while (hl6Var != null) {
            if (hl6Var instanceof nob) {
                nobVar2 = (nob) hl6Var;
                if (nobVar == null) {
                    nobVar = nobVar2;
                }
                i2 = nobVar2.g.length() + i2;
            } else {
                e(nobVar, nobVar2, i2);
                nobVar = null;
                nobVar2 = null;
                i2 = 0;
            }
            if (hl6Var == hl6Var2) {
                break;
            }
            hl6Var = (hl6) hl6Var.f;
        }
        e(nobVar, nobVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.hl6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr5.a(java.lang.String, hl6):void");
    }

    public final String d(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final char g() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void h(af3 af3Var) {
        boolean z;
        hl6 hl6Var;
        HashMap hashMap = new HashMap();
        af3 af3Var2 = this.g;
        while (af3Var2 != null) {
            af3 af3Var3 = af3Var2.e;
            if (af3Var3 == af3Var) {
                break;
            }
            af3Var2 = af3Var3;
        }
        while (af3Var2 != null) {
            nob nobVar = af3Var2.a;
            char c = af3Var2.b;
            bf3 bf3Var = (bf3) this.c.get(Character.valueOf(c));
            if (af3Var2.d && bf3Var != null) {
                char e = bf3Var.e();
                af3 af3Var4 = af3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    af3Var4 = af3Var4.e;
                    if (af3Var4 == null || af3Var4 == af3Var || af3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (af3Var4.c && af3Var4.b == e) {
                        i2 = bf3Var.d(af3Var4, af3Var2);
                        z2 = true;
                        if (i2 > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (!z2) {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), af3Var2.e);
                        if (!af3Var2.c) {
                            i(af3Var2);
                        }
                    }
                    af3Var2 = af3Var2.f;
                } else {
                    nob nobVar2 = af3Var4.a;
                    af3Var4.g -= i2;
                    af3Var2.g -= i2;
                    nobVar2.g = ls2.m(i2, 0, nobVar2.g);
                    nobVar.g = ls2.m(i2, 0, nobVar.g);
                    af3 af3Var5 = af3Var2.e;
                    while (af3Var5 != null && af3Var5 != af3Var4) {
                        af3 af3Var6 = af3Var5.e;
                        i(af3Var5);
                        af3Var5 = af3Var6;
                    }
                    if (nobVar2 != nobVar && (hl6Var = (hl6) nobVar2.f) != nobVar) {
                        f(hl6Var, (hl6) nobVar.e);
                    }
                    bf3Var.a(nobVar2, nobVar, i2);
                    if (af3Var4.g == 0) {
                        af3Var4.a.g();
                        i(af3Var4);
                    }
                    if (af3Var2.g == 0) {
                        af3 af3Var7 = af3Var2.f;
                        nobVar.g();
                        i(af3Var2);
                        af3Var2 = af3Var7;
                    }
                }
            } else {
                af3Var2 = af3Var2.f;
            }
        }
        while (true) {
            af3 af3Var8 = this.g;
            if (af3Var8 != null && af3Var8 != af3Var) {
                i(af3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(af3 af3Var) {
        af3 af3Var2 = af3Var.e;
        if (af3Var2 != null) {
            af3Var2.f = af3Var.f;
        }
        af3 af3Var3 = af3Var.f;
        if (af3Var3 == null) {
            this.g = af3Var2;
        } else {
            af3Var3.e = af3Var2;
        }
    }
}
