package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class yy6 implements z16 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final ti4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public ew6 e;
    public String f;
    public int g;
    public vk3 h;
    public t11 i;

    public yy6(ti4 ti4Var, ArrayList arrayList, ArrayList arrayList2) {
        s9b s9bVar;
        this.a = ti4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c26 c26Var = (c26) obj;
            char c = c26Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(c26Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            wk3 wk3Var = (wk3) obj2;
            char e = wk3Var.e();
            char b = wk3Var.b();
            if (e == b) {
                wk3 wk3Var2 = (wk3) hashMap2.get(Character.valueOf(e));
                if (wk3Var2 != null && wk3Var2.e() == wk3Var2.b()) {
                    if (wk3Var2 instanceof s9b) {
                        s9bVar = (s9b) wk3Var2;
                    } else {
                        s9b s9bVar2 = new s9b(e);
                        s9bVar2.f(wk3Var2);
                        s9bVar = s9bVar2;
                    }
                    s9bVar.f(wk3Var);
                    hashMap2.put(Character.valueOf(e), s9bVar);
                } else {
                    b(e, wk3Var, hashMap2);
                }
            } else {
                b(e, wk3Var, hashMap2);
                b(b, wk3Var, hashMap2);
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

    public static void b(char c, wk3 wk3Var, HashMap hashMap) {
        if (((wk3) hashMap.put(Character.valueOf(c), wk3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override
    public final void a(String str, ew6 ew6Var) {
        fod fodVar;
        String substring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        t22 t22Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = ew6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                fodVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    fodVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        c26 c26Var = (c26) it.next();
                        c26Var.a = this;
                        c26Var.b = this.e;
                        c26Var.c = this.f;
                        c26Var.d = this.g;
                        ew6 b = c26Var.b();
                        this.g = c26Var.d;
                        if (b != null) {
                            fodVar = b;
                            break;
                        } else {
                            this.g = i;
                            fodVar = b;
                        }
                    }
                } else {
                    wk3 wk3Var = (wk3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (wk3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < wk3Var.c()) {
                            this.g = i2;
                            t22Var = null;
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
                                if (z && d == wk3Var.e()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z2 && d == wk3Var.b()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z3;
                            }
                            this.g = i2;
                            t22Var = new t22(i3, z5, z4);
                        }
                        if (t22Var != null) {
                            int i4 = t22Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            fod fodVar2 = new fod(this.f.substring(i2, i5));
                            boolean z6 = t22Var.c;
                            boolean z7 = t22Var.b;
                            vk3 vk3Var = this.h;
                            vk3 vk3Var2 = new vk3(fodVar2, d, z6, z7, vk3Var);
                            this.h = vk3Var2;
                            vk3Var2.g = i4;
                            vk3Var2.h = i4;
                            if (vk3Var != null) {
                                vk3Var.f = vk3Var2;
                            }
                            fodVar = fodVar2;
                        }
                        fodVar = null;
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
                            fodVar = new fod(this.f.substring(i2, i7));
                        }
                        fodVar = null;
                    }
                }
                if (fodVar == null) {
                    this.g++;
                    fodVar = new fod(String.valueOf(d));
                }
            }
            if (fodVar == null) {
                break;
            }
            ew6Var.b(fodVar);
        }
        e(null);
        ew6 ew6Var2 = (ew6) ew6Var.c;
        ew6 ew6Var3 = (ew6) ew6Var.d;
        if (ew6Var2 == ew6Var3) {
            return;
        }
        kxg.b(ew6Var2, ew6Var3);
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

    public final void e(vk3 vk3Var) {
        boolean z;
        ew6 ew6Var;
        HashMap hashMap = new HashMap();
        vk3 vk3Var2 = this.h;
        while (vk3Var2 != null) {
            vk3 vk3Var3 = vk3Var2.e;
            if (vk3Var3 == vk3Var) {
                break;
            }
            vk3Var2 = vk3Var3;
        }
        while (vk3Var2 != null) {
            fod fodVar = vk3Var2.a;
            char c = vk3Var2.b;
            wk3 wk3Var = (wk3) this.d.get(Character.valueOf(c));
            if (vk3Var2.d && wk3Var != null) {
                char e = wk3Var.e();
                vk3 vk3Var4 = vk3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    vk3Var4 = vk3Var4.e;
                    if (vk3Var4 == null || vk3Var4 == vk3Var || vk3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    } else if (vk3Var4.c && vk3Var4.b == e) {
                        i = wk3Var.d(vk3Var4, vk3Var2);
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
                        hashMap.put(Character.valueOf(c), vk3Var2.e);
                        if (!vk3Var2.c) {
                            f(vk3Var2);
                        }
                    }
                    vk3Var2 = vk3Var2.f;
                } else {
                    fod fodVar2 = vk3Var4.a;
                    vk3Var4.g -= i;
                    vk3Var2.g -= i;
                    fodVar2.g = sw2.n(i, 0, fodVar2.g);
                    fodVar.g = sw2.n(i, 0, fodVar.g);
                    vk3 vk3Var5 = vk3Var2.e;
                    while (vk3Var5 != null && vk3Var5 != vk3Var4) {
                        vk3 vk3Var6 = vk3Var5.e;
                        f(vk3Var5);
                        vk3Var5 = vk3Var6;
                    }
                    if (fodVar2 != fodVar && (ew6Var = (ew6) fodVar2.f) != fodVar) {
                        kxg.b(ew6Var, (ew6) fodVar.e);
                    }
                    wk3Var.a(fodVar2, fodVar, i);
                    if (vk3Var4.g == 0) {
                        vk3Var4.a.g();
                        f(vk3Var4);
                    }
                    if (vk3Var2.g == 0) {
                        vk3 vk3Var7 = vk3Var2.f;
                        fodVar.g();
                        f(vk3Var2);
                        vk3Var2 = vk3Var7;
                    }
                }
            } else {
                vk3Var2 = vk3Var2.f;
            }
        }
        while (true) {
            vk3 vk3Var8 = this.h;
            if (vk3Var8 != null && vk3Var8 != vk3Var) {
                f(vk3Var8);
            } else {
                return;
            }
        }
    }

    public final void f(vk3 vk3Var) {
        vk3 vk3Var2 = vk3Var.e;
        if (vk3Var2 != null) {
            vk3Var2.f = vk3Var.f;
        }
        vk3 vk3Var3 = vk3Var.f;
        if (vk3Var3 == null) {
            this.h = vk3Var2;
        } else {
            vk3Var3.e = vk3Var2;
        }
    }
}
