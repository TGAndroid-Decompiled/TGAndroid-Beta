package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class zgb extends ma {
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

    public zgb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    public static zgb b(String str, CharSequence charSequence, int i) {
        zgb zgbVar = new zgb(9, false);
        zgbVar.e = str;
        zgbVar.f = charSequence;
        zgbVar.q = i;
        return zgbVar;
    }

    public static zgb c() {
        return new zgb(0, false);
    }

    public static zgb d() {
        zgb zgbVar = new zgb(-1, false);
        zgbVar.o = -1;
        return zgbVar;
    }

    public static zgb e() {
        return new zgb(1, false);
    }

    public static zgb f() {
        return new zgb(2, false);
    }

    public static zgb g(CharSequence charSequence) {
        zgb zgbVar = new zgb(6, false);
        zgbVar.e = charSequence;
        return zgbVar;
    }

    public static zgb h(int i, int i2, boolean z) {
        zgb zgbVar = new zgb(3, false);
        zgbVar.i = i;
        zgbVar.k = z;
        zgbVar.j = i2;
        return zgbVar;
    }

    public static zgb i(TLRPC.User user, boolean z, boolean z2) {
        zgb zgbVar = new zgb(3, true);
        zgbVar.g = user;
        zgbVar.k = z;
        zgbVar.l = z2;
        return zgbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zgb.class == obj.getClass()) {
                zgb zgbVar = (zgb) obj;
                int i = this.a;
                if (i == zgbVar.a) {
                    if (i != -1 || (this.o == zgbVar.o && this.p == zgbVar.p)) {
                        if (i != 3 || (this.g == zgbVar.g && this.h == zgbVar.h && this.i == zgbVar.i && this.j == zgbVar.j && this.k == zgbVar.k && this.m == zgbVar.m && this.n == zgbVar.n)) {
                            if (i != 0 || this.c == zgbVar.c) {
                                if (i != 2 || TextUtils.equals(this.e, zgbVar.e)) {
                                    if (this.a != 8 || TextUtils.equals(this.e, zgbVar.e)) {
                                        int i2 = this.a;
                                        if ((i2 != 4 && i2 != 11) || (TextUtils.equals(this.e, zgbVar.e) && TextUtils.equals(this.f, zgbVar.f))) {
                                            if (this.a != 6 || (TextUtils.equals(this.e, zgbVar.e) && this.c == zgbVar.c)) {
                                                if (this.a != 7 || (this.c == zgbVar.c && TextUtils.equals(this.e, zgbVar.e) && this.k == zgbVar.k)) {
                                                    if (this.a != 9 || (this.q == zgbVar.q && this.d == zgbVar.d && TextUtils.equals(this.e, zgbVar.e) && TextUtils.equals(this.f, zgbVar.f))) {
                                                        if (this.a != 10 || this.q == zgbVar.q) {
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
