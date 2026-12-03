package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x7a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public aob l;
    public aob m;
    public phc n;
    public phc o;
    public View p;

    public x7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static x7a b(String str) {
        x7a x7aVar = new x7a(8, false);
        x7aVar.f = str;
        return x7aVar;
    }

    public static x7a c(TLRPC.User user, boolean z) {
        x7a x7aVar = new x7a(3, true);
        x7aVar.c = user;
        x7aVar.d = null;
        x7aVar.j = z;
        return x7aVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        boolean z;
        boolean z2;
        if (this != kaVar) {
            if (x7a.class == kaVar.getClass()) {
                x7a x7aVar = (x7a) kaVar;
                if (this.j == x7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, x7aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (x7aVar.l == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long j;
        if (this != obj) {
            if (obj != null && x7a.class == obj.getClass()) {
                x7a x7aVar = (x7a) obj;
                int i = this.a;
                if (i == x7aVar.a) {
                    if (i != -1 || this.k == x7aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = vh3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = x7aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = x7aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = vh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == x7aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, x7aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, x7aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, x7aVar.f) && this.h == x7aVar.h && this.i == x7aVar.i)) {
                                        if (this.a != 10 || this.p == x7aVar.p) {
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
        return true;
    }
}
