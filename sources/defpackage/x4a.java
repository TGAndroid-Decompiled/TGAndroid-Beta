package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x4a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public slb l;
    public slb m;
    public fec n;
    public fec o;
    public View p;

    public x4a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static x4a b(String str) {
        x4a x4aVar = new x4a(8, false);
        x4aVar.f = str;
        return x4aVar;
    }

    public static x4a c(TLRPC.User user, boolean z) {
        x4a x4aVar = new x4a(3, true);
        x4aVar.c = user;
        x4aVar.d = null;
        x4aVar.j = z;
        return x4aVar;
    }

    @Override
    public final boolean a(ja jaVar) {
        boolean z;
        boolean z2;
        if (this != jaVar) {
            if (x4a.class == jaVar.getClass()) {
                x4a x4aVar = (x4a) jaVar;
                if (this.j == x4aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, x4aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (x4aVar.l == null) {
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
            if (obj != null && x4a.class == obj.getClass()) {
                x4a x4aVar = (x4a) obj;
                int i = this.a;
                if (i == x4aVar.a) {
                    if (i != -1 || this.k == x4aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = fg3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = x4aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = x4aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = fg3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == x4aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, x4aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, x4aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, x4aVar.f) && this.h == x4aVar.h && this.i == x4aVar.i)) {
                                        if (this.a != 10 || this.p == x4aVar.p) {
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
