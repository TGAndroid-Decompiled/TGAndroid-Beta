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
public final class ww6 {
    public static final ww6 g = new kw6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final sw6 b;
    public final rw6 c;
    public final ex6 d;
    public final nw6 e;
    public final tw6 f;

    public ww6(String str, nw6 nw6Var, sw6 sw6Var, rw6 rw6Var, ex6 ex6Var, tw6 tw6Var) {
        this.a = str;
        this.b = sw6Var;
        this.c = rw6Var;
        this.d = ex6Var;
        this.e = nw6Var;
        this.f = tw6Var;
    }

    public static ww6 a(int i2, Bundle bundle) {
        rw6 rw6Var;
        ex6 b;
        boolean z;
        nw6 nw6Var;
        tw6 tw6Var;
        Map b2;
        byte[] bArr;
        pw6 pw6Var;
        jw6 jw6Var;
        wd9 g2;
        wd9 b3;
        sw6 sw6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            rw6Var = rw6.f;
        } else {
            qw6 qw6Var = new qw6();
            String str = rw6.g;
            rw6 rw6Var2 = rw6.f;
            qw6Var.a = bundle2.getLong(str, rw6Var2.a);
            qw6Var.b = bundle2.getLong(rw6.h, rw6Var2.b);
            qw6Var.c = bundle2.getLong(rw6.i, rw6Var2.c);
            qw6Var.d = bundle2.getFloat(rw6.j, rw6Var2.d);
            qw6Var.e = bundle2.getFloat(rw6.k, rw6Var2.e);
            rw6Var = new rw6(qw6Var);
        }
        rw6 rw6Var3 = rw6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = ex6.M;
        } else {
            b = ex6.b(i2, bundle3);
        }
        ex6 ex6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            nw6Var = nw6.r;
        } else {
            lw6 lw6Var = new lw6();
            String str2 = mw6.j;
            mw6 mw6Var = mw6.i;
            long j2 = mw6Var.a;
            long j3 = mw6Var.d;
            long j4 = mw6Var.b;
            long X = pjf.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.f(z);
            lw6Var.a = X;
            lw6Var.a(pjf.X(bundle4.getLong(mw6.k, mw6Var.c)));
            lw6Var.c = bundle4.getBoolean(mw6.l, mw6Var.e);
            lw6Var.d = bundle4.getBoolean(mw6.m, mw6Var.f);
            lw6Var.e = bundle4.getBoolean(mw6.n, mw6Var.g);
            lw6Var.f = bundle4.getBoolean(mw6.q, mw6Var.h);
            long j5 = bundle4.getLong(mw6.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                a7i.f(z2);
                lw6Var.a = j5;
            }
            long j6 = bundle4.getLong(mw6.p, j3);
            if (j6 != j3) {
                lw6Var.a(j6);
            }
            nw6Var = new mw6(lw6Var);
        }
        nw6 nw6Var2 = nw6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            tw6Var = tw6.d;
        } else {
            oh2 oh2Var = new oh2((byte) 29, false);
            oh2Var.b = (Uri) bundle5.getParcelable(tw6.e);
            oh2Var.c = bundle5.getString(tw6.f);
            oh2Var.d = pjf.p(bundle5.getBundle(tw6.g));
            tw6Var = new tw6(oh2Var);
        }
        tw6 tw6Var2 = tw6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            sw6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(sw6.k);
            if (bundle7 == null) {
                pw6Var = null;
            } else {
                String string2 = bundle7.getString(pw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(pw6.j);
                String str3 = pw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = be9.h;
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
                    b2 = zr5.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(pw6.l, false);
                boolean z4 = bundle7.getBoolean(pw6.m, false);
                boolean z5 = bundle7.getBoolean(pw6.n, false);
                String str5 = pw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                vr5 q = vr5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(pw6.p);
                ow6 ow6Var = new ow6();
                ow6Var.a = fromString;
                ow6Var.b = uri;
                ow6Var.c = zr5.b(b2);
                ow6Var.d = z3;
                ow6Var.f = z5;
                ow6Var.e = z4;
                ow6Var.g = vr5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                ow6Var.h = bArr;
                pw6Var = new pw6(ow6Var);
            }
            Bundle bundle10 = bundle6.getBundle(sw6.l);
            if (bundle10 == null) {
                jw6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(jw6.b);
                uri2.getClass();
                lh3 lh3Var = new lh3((byte) 23, false);
                lh3Var.b = uri2;
                jw6Var = new jw6(lh3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(sw6.m);
            if (parcelableArrayList == null) {
                mp4 mp4Var = vr5.b;
                g2 = wd9.e;
            } else {
                tr5 p = vr5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new jfb(bundle11.getInt(jfb.d, 0), bundle11.getInt(jfb.e, 0), bundle11.getInt(jfb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            wd9 wd9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(sw6.o);
            if (parcelableArrayList2 == null) {
                mp4 mp4Var2 = vr5.b;
                b3 = wd9.e;
            } else {
                b3 = k41.b(new v41((byte) 11), parcelableArrayList2);
            }
            wd9 wd9Var2 = b3;
            long j7 = bundle6.getLong(sw6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(sw6.i);
            uri3.getClass();
            sw6Var = new sw6(uri3, bundle6.getString(sw6.j), pw6Var, jw6Var, wd9Var, bundle6.getString(sw6.n), wd9Var2, j7);
        }
        return new ww6(string, nw6Var2, sw6Var, rw6Var3, ex6Var, tw6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        sw6 sw6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        rw6 rw6Var = rw6.f;
        rw6 rw6Var2 = this.c;
        if (!rw6Var2.equals(rw6Var)) {
            bundle.putBundle(i, rw6Var2.b());
        }
        ex6 ex6Var = ex6.M;
        ex6 ex6Var2 = this.d;
        if (!ex6Var2.equals(ex6Var)) {
            bundle.putBundle(j, ex6Var2.c(i2));
        }
        mw6 mw6Var = mw6.i;
        nw6 nw6Var = this.e;
        if (!nw6Var.equals(mw6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = nw6Var.a;
            if (j2 != mw6Var.a) {
                bundle2.putLong(mw6.j, j2);
            }
            long j3 = nw6Var.c;
            if (j3 != mw6Var.c) {
                bundle2.putLong(mw6.k, j3);
            }
            long j4 = nw6Var.b;
            if (j4 != mw6Var.b) {
                bundle2.putLong(mw6.o, j4);
            }
            long j5 = nw6Var.d;
            if (j5 != mw6Var.d) {
                bundle2.putLong(mw6.p, j5);
            }
            boolean z2 = nw6Var.e;
            if (z2 != mw6Var.e) {
                bundle2.putBoolean(mw6.l, z2);
            }
            boolean z3 = nw6Var.f;
            if (z3 != mw6Var.f) {
                bundle2.putBoolean(mw6.m, z3);
            }
            boolean z4 = nw6Var.g;
            if (z4 != mw6Var.g) {
                bundle2.putBoolean(mw6.n, z4);
            }
            boolean z5 = nw6Var.h;
            if (z5 != mw6Var.h) {
                bundle2.putBoolean(mw6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        tw6 tw6Var = tw6.d;
        tw6 tw6Var2 = this.f;
        if (!tw6Var2.equals(tw6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = tw6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(tw6.e, uri);
            }
            String str2 = tw6Var2.b;
            if (str2 != null) {
                bundle3.putString(tw6.f, str2);
            }
            Bundle bundle4 = tw6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(tw6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (sw6Var = this.b) != null) {
            vr5 vr5Var = sw6Var.g;
            List list = sw6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(sw6.i, sw6Var.a);
            String str3 = sw6Var.b;
            if (str3 != null) {
                bundle5.putString(sw6.j, str3);
            }
            pw6 pw6Var = sw6Var.c;
            if (pw6Var != null) {
                String str4 = sw6.k;
                vr5 vr5Var2 = pw6Var.g;
                zr5 zr5Var = pw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(pw6.i, pw6Var.a.toString());
                Uri uri2 = pw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(pw6.j, uri2);
                }
                if (!zr5Var.isEmpty()) {
                    String str5 = pw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : zr5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = pw6Var.d;
                if (z6) {
                    bundle6.putBoolean(pw6.l, z6);
                }
                boolean z7 = pw6Var.e;
                if (z7) {
                    bundle6.putBoolean(pw6.m, z7);
                }
                boolean z8 = pw6Var.f;
                if (z8) {
                    bundle6.putBoolean(pw6.n, z8);
                }
                if (!vr5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(pw6.o, new ArrayList<>(vr5Var2));
                }
                byte[] bArr = pw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(pw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            jw6 jw6Var = sw6Var.d;
            if (jw6Var != null) {
                String str6 = sw6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(jw6.b, jw6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(sw6.m, k41.e(list, new v41((byte) 9)));
            }
            String str7 = sw6Var.f;
            if (str7 != null) {
                bundle5.putString(sw6.n, str7);
            }
            if (!vr5Var.isEmpty()) {
                bundle5.putParcelableArrayList(sw6.o, k41.e(vr5Var, new v41((byte) 10)));
            }
            long j6 = sw6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(sw6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ww6) {
                ww6 ww6Var = (ww6) obj;
                if (Objects.equals(this.a, ww6Var.a) && this.e.equals(ww6Var.e) && Objects.equals(this.b, ww6Var.b) && this.c.equals(ww6Var.c) && Objects.equals(this.d, ww6Var.d) && Objects.equals(this.f, ww6Var.f)) {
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
        sw6 sw6Var = this.b;
        if (sw6Var != null) {
            i2 = sw6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
