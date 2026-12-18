package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class vx6 implements a16 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final bb4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public bv6 e;
    public String f;
    public int g;
    public yj3 h;
    public z01 i;

    public vx6(bb4 bb4Var, ArrayList arrayList, ArrayList arrayList2) {
        c8b c8bVar;
        this.a = bb4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            d16 d16Var = (d16) obj;
            char c = d16Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(d16Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            zj3 zj3Var = (zj3) obj2;
            char e = zj3Var.e();
            char b = zj3Var.b();
            if (e == b) {
                zj3 zj3Var2 = (zj3) hashMap2.get(Character.valueOf(e));
                if (zj3Var2 != null && zj3Var2.e() == zj3Var2.b()) {
                    if (zj3Var2 instanceof c8b) {
                        c8bVar = (c8b) zj3Var2;
                    } else {
                        c8b c8bVar2 = new c8b(e);
                        c8bVar2.f(zj3Var2);
                        c8bVar = c8bVar2;
                    }
                    c8bVar.f(zj3Var);
                    hashMap2.put(Character.valueOf(e), c8bVar);
                } else {
                    b(e, zj3Var, hashMap2);
                }
            } else {
                b(e, zj3Var, hashMap2);
                b(b, zj3Var, hashMap2);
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

    public static void b(char c, zj3 zj3Var, HashMap hashMap) {
        if (((zj3) hashMap.put(Character.valueOf(c), zj3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, bv6 bv6Var) {
        z2c z2cVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        d22 d22Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = bv6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                z2cVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    z2cVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        d16 d16Var = (d16) it.next();
                        d16Var.a = this;
                        d16Var.b = this.e;
                        d16Var.c = this.f;
                        d16Var.d = this.g;
                        bv6 b = d16Var.b();
                        this.g = d16Var.d;
                        if (b != null) {
                            z2cVar = b;
                            break;
                        } else {
                            this.g = i;
                            z2cVar = b;
                        }
                    }
                } else {
                    zj3 zj3Var = (zj3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (zj3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < zj3Var.c()) {
                            this.g = i2;
                            d22Var = null;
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
                                if (z && d == zj3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == zj3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            d22Var = new d22(i3, z5, z4);
                        }
                        if (d22Var != null) {
                            int i4 = d22Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            z2c z2cVar2 = new z2c(this.f.substring(i2, i5));
                            boolean z6 = d22Var.c;
                            boolean z7 = d22Var.b;
                            yj3 yj3Var = this.h;
                            yj3 yj3Var2 = new yj3(z2cVar2, d, z6, z7, yj3Var);
                            this.h = yj3Var2;
                            yj3Var2.g = i4;
                            yj3Var2.h = i4;
                            if (yj3Var != null) {
                                yj3Var.f = yj3Var2;
                            }
                            z2cVar = z2cVar2;
                        }
                        z2cVar = null;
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
                            z2cVar = new z2c(this.f.substring(i2, i7));
                        }
                        z2cVar = null;
                    }
                }
                if (z2cVar == null) {
                    this.g++;
                    z2cVar = new z2c(String.valueOf(d));
                }
            }
            if (z2cVar == null) {
                break;
            }
            bv6Var.b(z2cVar);
        }
        e(null);
        bv6 bv6Var2 = (bv6) bv6Var.c;
        bv6 bv6Var3 = (bv6) bv6Var.d;
        if (bv6Var2 == bv6Var3) {
            return;
        }
        qbf.b(bv6Var2, bv6Var3);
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

    public final void e(yj3 yj3Var) {
        boolean z;
        bv6 bv6Var;
        HashMap hashMap = new HashMap();
        yj3 yj3Var2 = this.h;
        while (yj3Var2 != null) {
            yj3 yj3Var3 = yj3Var2.e;
            if (yj3Var3 == yj3Var) {
                break;
            }
            yj3Var2 = yj3Var3;
        }
        while (yj3Var2 != null) {
            z2c z2cVar = yj3Var2.a;
            char c = yj3Var2.b;
            zj3 zj3Var = (zj3) this.d.get(Character.valueOf(c));
            if (yj3Var2.d && zj3Var != null) {
                char e = zj3Var.e();
                yj3 yj3Var4 = yj3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    yj3Var4 = yj3Var4.e;
                    if (yj3Var4 == null || yj3Var4 == yj3Var || yj3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (yj3Var4.c && yj3Var4.b == e) {
                        i = zj3Var.d(yj3Var4, yj3Var2);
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
                        hashMap.put(Character.valueOf(c), yj3Var2.e);
                        if (!yj3Var2.c) {
                            f(yj3Var2);
                        }
                    }
                    yj3Var2 = yj3Var2.f;
                } else {
                    z2c z2cVar2 = yj3Var4.a;
                    yj3Var4.g -= i;
                    yj3Var2.g -= i;
                    z2cVar2.g = xv2.n(i, 0, z2cVar2.g);
                    z2cVar.g = xv2.n(i, 0, z2cVar.g);
                    yj3 yj3Var5 = yj3Var2.e;
                    while (yj3Var5 != null && yj3Var5 != yj3Var4) {
                        yj3 yj3Var6 = yj3Var5.e;
                        f(yj3Var5);
                        yj3Var5 = yj3Var6;
                    }
                    if (z2cVar2 != z2cVar && (bv6Var = (bv6) z2cVar2.f) != z2cVar) {
                        qbf.b(bv6Var, (bv6) z2cVar.e);
                    }
                    zj3Var.a(z2cVar2, z2cVar, i);
                    if (yj3Var4.g == 0) {
                        yj3Var4.a.g();
                        f(yj3Var4);
                    }
                    if (yj3Var2.g == 0) {
                        yj3 yj3Var7 = yj3Var2.f;
                        z2cVar.g();
                        f(yj3Var2);
                        yj3Var2 = yj3Var7;
                    }
                }
            } else {
                yj3Var2 = yj3Var2.f;
            }
        }
        while (true) {
            yj3 yj3Var8 = this.h;
            if (yj3Var8 != null && yj3Var8 != yj3Var) {
                f(yj3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(yj3 yj3Var) {
        yj3 yj3Var2 = yj3Var.e;
        if (yj3Var2 != null) {
            yj3Var2.f = yj3Var.f;
        }
        yj3 yj3Var3 = yj3Var.f;
        if (yj3Var3 == null) {
            this.h = yj3Var2;
        } else {
            yj3Var3.e = yj3Var2;
        }
    }
}
