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
public final class xt5 implements vt5 {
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
    public final cq4 d;
    public String e;
    public int f;
    public ng3 g;
    public zz0 h;

    public xt5(cq4 cq4Var) {
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new yx((byte) 0), new yx((byte) 1)), hashMap);
        c((ArrayList) cq4Var.b, hashMap);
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
        this.d = cq4Var;
    }

    public static void b(char c, og3 og3Var, HashMap hashMap) {
        if (((og3) hashMap.put(Character.valueOf(c), og3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        sxa sxaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            og3 og3Var = (og3) it.next();
            char e = og3Var.e();
            char b = og3Var.b();
            if (e == b) {
                og3 og3Var2 = (og3) hashMap.get(Character.valueOf(e));
                if (og3Var2 != null && og3Var2.e() == og3Var2.b()) {
                    if (og3Var2 instanceof sxa) {
                        sxaVar = (sxa) og3Var2;
                    } else {
                        sxa sxaVar2 = new sxa(e);
                        sxaVar2.f(og3Var2);
                        sxaVar = sxaVar2;
                    }
                    sxaVar.f(og3Var);
                    hashMap.put(Character.valueOf(e), sxaVar);
                } else {
                    b(e, og3Var, hashMap);
                }
            } else {
                b(e, og3Var, hashMap);
                b(b, og3Var, hashMap);
            }
        }
    }

    public static void e(bsb bsbVar, bsb bsbVar2, int i2) {
        if (bsbVar != null && bsbVar2 != null && bsbVar != bsbVar2) {
            StringBuilder sb = new StringBuilder(i2);
            sb.append(bsbVar.g);
            jn6 jn6Var = (jn6) bsbVar2.f;
            for (jn6 jn6Var2 = (jn6) bsbVar.f; jn6Var2 != jn6Var; jn6Var2 = (jn6) jn6Var2.f) {
                sb.append(((bsb) jn6Var2).g);
                jn6Var2.g();
            }
            bsbVar.g = sb.toString();
        }
    }

    public static void f(jn6 jn6Var, jn6 jn6Var2) {
        bsb bsbVar = null;
        bsb bsbVar2 = null;
        int i2 = 0;
        while (jn6Var != null) {
            if (jn6Var instanceof bsb) {
                bsbVar2 = (bsb) jn6Var;
                if (bsbVar == null) {
                    bsbVar = bsbVar2;
                }
                i2 = bsbVar2.g.length() + i2;
            } else {
                e(bsbVar, bsbVar2, i2);
                bsbVar = null;
                bsbVar2 = null;
                i2 = 0;
            }
            if (jn6Var == jn6Var2) {
                break;
            }
            jn6Var = (jn6) jn6Var.f;
        }
        e(bsbVar, bsbVar2, i2);
    }

    @Override
    public final void a(java.lang.String r26, defpackage.jn6 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt5.a(java.lang.String, jn6):void");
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

    public final void h(ng3 ng3Var) {
        boolean z;
        jn6 jn6Var;
        HashMap hashMap = new HashMap();
        ng3 ng3Var2 = this.g;
        while (ng3Var2 != null) {
            ng3 ng3Var3 = ng3Var2.e;
            if (ng3Var3 == ng3Var) {
                break;
            }
            ng3Var2 = ng3Var3;
        }
        while (ng3Var2 != null) {
            bsb bsbVar = ng3Var2.a;
            char c = ng3Var2.b;
            og3 og3Var = (og3) this.c.get(Character.valueOf(c));
            if (ng3Var2.d && og3Var != null) {
                char e = og3Var.e();
                ng3 ng3Var4 = ng3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ng3Var4 = ng3Var4.e;
                    if (ng3Var4 == null || ng3Var4 == ng3Var || ng3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (ng3Var4.c && ng3Var4.b == e) {
                        i2 = og3Var.d(ng3Var4, ng3Var2);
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
                        hashMap.put(Character.valueOf(c), ng3Var2.e);
                        if (!ng3Var2.c) {
                            i(ng3Var2);
                        }
                    }
                    ng3Var2 = ng3Var2.f;
                } else {
                    bsb bsbVar2 = ng3Var4.a;
                    ng3Var4.g -= i2;
                    ng3Var2.g -= i2;
                    bsbVar2.g = zt2.m(i2, 0, bsbVar2.g);
                    bsbVar.g = zt2.m(i2, 0, bsbVar.g);
                    ng3 ng3Var5 = ng3Var2.e;
                    while (ng3Var5 != null && ng3Var5 != ng3Var4) {
                        ng3 ng3Var6 = ng3Var5.e;
                        i(ng3Var5);
                        ng3Var5 = ng3Var6;
                    }
                    if (bsbVar2 != bsbVar && (jn6Var = (jn6) bsbVar2.f) != bsbVar) {
                        f(jn6Var, (jn6) bsbVar.e);
                    }
                    og3Var.a(bsbVar2, bsbVar, i2);
                    if (ng3Var4.g == 0) {
                        ng3Var4.a.g();
                        i(ng3Var4);
                    }
                    if (ng3Var2.g == 0) {
                        ng3 ng3Var7 = ng3Var2.f;
                        bsbVar.g();
                        i(ng3Var2);
                        ng3Var2 = ng3Var7;
                    }
                }
            } else {
                ng3Var2 = ng3Var2.f;
            }
        }
        while (true) {
            ng3 ng3Var8 = this.g;
            if (ng3Var8 != null && ng3Var8 != ng3Var) {
                i(ng3Var8);
            } else {
                return;
            }
        }
    }

    public final void i(ng3 ng3Var) {
        ng3 ng3Var2 = ng3Var.e;
        if (ng3Var2 != null) {
            ng3Var2.f = ng3Var.f;
        }
        ng3 ng3Var3 = ng3Var.f;
        if (ng3Var3 == null) {
            this.g = ng3Var2;
        } else {
            ng3Var3.e = ng3Var2;
        }
    }
}
