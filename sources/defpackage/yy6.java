package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
public final class yy6 {
    public static final yy6 g = new ly6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ty6 b;
    public final sy6 c;
    public final gz6 d;
    public final oy6 e;
    public final uy6 f;

    public yy6(String str, oy6 oy6Var, ty6 ty6Var, sy6 sy6Var, gz6 gz6Var, uy6 uy6Var) {
        this.a = str;
        this.b = ty6Var;
        this.c = sy6Var;
        this.d = gz6Var;
        this.e = oy6Var;
        this.f = uy6Var;
    }

    public static yy6 a(int i2, Bundle bundle) {
        sy6 sy6Var;
        gz6 b;
        boolean z;
        boolean z2;
        boolean z3;
        oy6 oy6Var;
        uy6 uy6Var;
        Map b2;
        byte[] bArr;
        qy6 qy6Var;
        ky6 ky6Var;
        mh9 f;
        mh9 b3;
        ty6 ty6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            sy6Var = sy6.f;
        } else {
            ry6 ry6Var = new ry6();
            String str = sy6.g;
            sy6 sy6Var2 = sy6.f;
            ry6Var.a = bundle2.getLong(str, sy6Var2.a);
            ry6Var.b = bundle2.getLong(sy6.h, sy6Var2.b);
            ry6Var.c = bundle2.getLong(sy6.i, sy6Var2.c);
            ry6Var.d = bundle2.getFloat(sy6.j, sy6Var2.d);
            ry6Var.e = bundle2.getFloat(sy6.k, sy6Var2.e);
            sy6Var = new sy6(ry6Var);
        }
        sy6 sy6Var3 = sy6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = gz6.M;
        } else {
            b = gz6.b(i2, bundle3);
        }
        gz6 gz6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            oy6Var = oy6.r;
        } else {
            my6 my6Var = new my6();
            String str2 = ny6.j;
            ny6 ny6Var = ny6.i;
            long j2 = ny6Var.a;
            long j3 = ny6Var.d;
            long j4 = ny6Var.b;
            long T = wkc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            p5f.f(z);
            my6Var.a = T;
            long T2 = wkc.T(bundle4.getLong(ny6.k, ny6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            p5f.f(z2);
            my6Var.b = T2;
            my6Var.c = bundle4.getBoolean(ny6.l, ny6Var.e);
            my6Var.d = bundle4.getBoolean(ny6.m, ny6Var.f);
            my6Var.e = bundle4.getBoolean(ny6.n, ny6Var.g);
            my6Var.f = bundle4.getBoolean(ny6.q, ny6Var.h);
            long j5 = bundle4.getLong(ny6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p5f.f(z3);
                my6Var.a = j5;
            }
            long j6 = bundle4.getLong(ny6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                p5f.f(z4);
                my6Var.b = j6;
            }
            oy6Var = new ny6(my6Var);
        }
        oy6 oy6Var2 = oy6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            uy6Var = uy6.d;
        } else {
            xo3 xo3Var = new xo3((byte) 17, false);
            xo3Var.b = (Uri) bundle5.getParcelable(uy6.e);
            xo3Var.c = bundle5.getString(uy6.f);
            xo3Var.d = wkc.o(bundle5.getBundle(uy6.g));
            uy6Var = new uy6(xo3Var);
        }
        uy6 uy6Var2 = uy6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ty6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ty6.k);
            if (bundle7 == null) {
                qy6Var = null;
            } else {
                String string2 = bundle7.getString(qy6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(qy6.j);
                String str3 = qy6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = rh9.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    b2 = gu5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(qy6.l, false);
                boolean z6 = bundle7.getBoolean(qy6.m, false);
                boolean z7 = bundle7.getBoolean(qy6.n, false);
                String str5 = qy6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                cu5 q = cu5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(qy6.p);
                py6 py6Var = new py6();
                py6Var.a = fromString;
                py6Var.b = uri;
                py6Var.c = gu5.b(b2);
                py6Var.d = z5;
                py6Var.f = z7;
                py6Var.e = z6;
                py6Var.g = cu5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                py6Var.h = bArr;
                qy6Var = new qy6(py6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ty6.l);
            if (bundle10 == null) {
                ky6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(ky6.b);
                uri2.getClass();
                so4 so4Var = new so4((byte) 16, false);
                so4Var.b = uri2;
                ky6Var = new ky6(so4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ty6.m);
            if (parcelableArrayList == null) {
                au5 au5Var = cu5.b;
                f = mh9.e;
            } else {
                zt5 p = cu5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new glb(bundle11.getInt(glb.d, 0), bundle11.getInt(glb.e, 0), bundle11.getInt(glb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            mh9 mh9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ty6.o);
            if (parcelableArrayList2 == null) {
                au5 au5Var2 = cu5.b;
                b3 = mh9.e;
            } else {
                b3 = n41.b(new y41((byte) 11), parcelableArrayList2);
            }
            mh9 mh9Var2 = b3;
            long j7 = bundle6.getLong(ty6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ty6.i);
            uri3.getClass();
            ty6Var = new ty6(uri3, bundle6.getString(ty6.j), qy6Var, ky6Var, mh9Var, bundle6.getString(ty6.n), mh9Var2, j7);
        }
        return new yy6(string, oy6Var2, ty6Var, sy6Var3, gz6Var, uy6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ty6 ty6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        sy6 sy6Var = sy6.f;
        sy6 sy6Var2 = this.c;
        if (!sy6Var2.equals(sy6Var)) {
            bundle.putBundle(i, sy6Var2.b());
        }
        gz6 gz6Var = gz6.M;
        gz6 gz6Var2 = this.d;
        if (!gz6Var2.equals(gz6Var)) {
            bundle.putBundle(j, gz6Var2.c(i2));
        }
        ny6 ny6Var = ny6.i;
        oy6 oy6Var = this.e;
        if (!oy6Var.equals(ny6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = oy6Var.a;
            if (j2 != ny6Var.a) {
                bundle2.putLong(ny6.j, j2);
            }
            long j3 = oy6Var.c;
            if (j3 != ny6Var.c) {
                bundle2.putLong(ny6.k, j3);
            }
            long j4 = oy6Var.b;
            if (j4 != ny6Var.b) {
                bundle2.putLong(ny6.o, j4);
            }
            long j5 = oy6Var.d;
            if (j5 != ny6Var.d) {
                bundle2.putLong(ny6.p, j5);
            }
            boolean z2 = oy6Var.e;
            if (z2 != ny6Var.e) {
                bundle2.putBoolean(ny6.l, z2);
            }
            boolean z3 = oy6Var.f;
            if (z3 != ny6Var.f) {
                bundle2.putBoolean(ny6.m, z3);
            }
            boolean z4 = oy6Var.g;
            if (z4 != ny6Var.g) {
                bundle2.putBoolean(ny6.n, z4);
            }
            boolean z5 = oy6Var.h;
            if (z5 != ny6Var.h) {
                bundle2.putBoolean(ny6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        uy6 uy6Var = uy6.d;
        uy6 uy6Var2 = this.f;
        if (!uy6Var2.equals(uy6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = uy6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(uy6.e, uri);
            }
            String str2 = uy6Var2.b;
            if (str2 != null) {
                bundle3.putString(uy6.f, str2);
            }
            Bundle bundle4 = uy6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(uy6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ty6Var = this.b) != null) {
            cu5 cu5Var = ty6Var.g;
            List list = ty6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ty6.i, ty6Var.a);
            String str3 = ty6Var.b;
            if (str3 != null) {
                bundle5.putString(ty6.j, str3);
            }
            qy6 qy6Var = ty6Var.c;
            if (qy6Var != null) {
                String str4 = ty6.k;
                cu5 cu5Var2 = qy6Var.g;
                gu5 gu5Var = qy6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(qy6.i, qy6Var.a.toString());
                Uri uri2 = qy6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(qy6.j, uri2);
                }
                if (!gu5Var.isEmpty()) {
                    String str5 = qy6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : gu5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = qy6Var.d;
                if (z6) {
                    bundle6.putBoolean(qy6.l, z6);
                }
                boolean z7 = qy6Var.e;
                if (z7) {
                    bundle6.putBoolean(qy6.m, z7);
                }
                boolean z8 = qy6Var.f;
                if (z8) {
                    bundle6.putBoolean(qy6.n, z8);
                }
                if (!cu5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(qy6.o, new ArrayList<>(cu5Var2));
                }
                byte[] bArr = qy6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(qy6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            ky6 ky6Var = ty6Var.d;
            if (ky6Var != null) {
                String str6 = ty6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(ky6.b, ky6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ty6.m, n41.c(list, new y41((byte) 9)));
            }
            String str7 = ty6Var.f;
            if (str7 != null) {
                bundle5.putString(ty6.n, str7);
            }
            if (!cu5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ty6.o, n41.c(cu5Var, new y41((byte) 10)));
            }
            long j6 = ty6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ty6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yy6) {
                yy6 yy6Var = (yy6) obj;
                if (Objects.equals(this.a, yy6Var.a) && this.e.equals(yy6Var.e) && Objects.equals(this.b, yy6Var.b) && this.c.equals(yy6Var.c) && Objects.equals(this.d, yy6Var.d) && Objects.equals(this.f, yy6Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        ty6 ty6Var = this.b;
        if (ty6Var != null) {
            i2 = ty6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
