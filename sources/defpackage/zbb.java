package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class zbb extends ja {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public TLRPC.User g;
    public TLRPC.Chat h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public zbb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static zbb b(String str, CharSequence charSequence, int i) {
        zbb zbbVar = new zbb(9, false);
        zbbVar.e = str;
        zbbVar.f = charSequence;
        zbbVar.q = i;
        return zbbVar;
    }

    public static zbb c() {
        return new zbb(0, false);
    }

    public static zbb d() {
        zbb zbbVar = new zbb(-1, false);
        zbbVar.o = -1;
        return zbbVar;
    }

    public static zbb e() {
        return new zbb(1, false);
    }

    public static zbb f() {
        return new zbb(2, false);
    }

    public static zbb g(CharSequence charSequence) {
        zbb zbbVar = new zbb(6, false);
        zbbVar.e = charSequence;
        return zbbVar;
    }

    public static zbb h(int i, int i2, boolean z) {
        zbb zbbVar = new zbb(3, false);
        zbbVar.i = i;
        zbbVar.k = z;
        zbbVar.j = i2;
        return zbbVar;
    }

    public static zbb i(TLRPC.User user, boolean z, boolean z2) {
        zbb zbbVar = new zbb(3, true);
        zbbVar.g = user;
        zbbVar.k = z;
        zbbVar.l = z2;
        return zbbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zbb.class == obj.getClass()) {
                zbb zbbVar = (zbb) obj;
                int i = this.a;
                if (i == zbbVar.a) {
                    if (i != -1 || (this.o == zbbVar.o && this.p == zbbVar.p)) {
                        if (i != 3 || (this.g == zbbVar.g && this.h == zbbVar.h && this.i == zbbVar.i && this.j == zbbVar.j && this.k == zbbVar.k && this.m == zbbVar.m && this.n == zbbVar.n)) {
                            if (i != 0 || this.c == zbbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, zbbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, zbbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, zbbVar.e) && TextUtils.equals(this.f, zbbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, zbbVar.e) && this.c == zbbVar.c)) {
                                                if (this.a != 7 || (this.c == zbbVar.c && TextUtils.equals(this.e, zbbVar.e) && this.k == zbbVar.k)) {
                                                    if (this.a != 9 || (this.q == zbbVar.q && this.d == zbbVar.d && TextUtils.equals(this.e, zbbVar.e) && TextUtils.equals(this.f, zbbVar.f))) {
                                                        if (this.a != 10 || this.q == zbbVar.q) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                    return false;
                                                }
                                                return false;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
