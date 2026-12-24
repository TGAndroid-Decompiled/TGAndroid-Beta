package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zka extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public o2c l;
    public o2c m;
    public xwc n;
    public xwc o;
    public View p;

    public zka(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static zka b(String str) {
        zka zkaVar = new zka(8, false);
        zkaVar.f = str;
        return zkaVar;
    }

    public static zka c(TLRPC.User user, boolean z) {
        zka zkaVar = new zka(3, true);
        zkaVar.c = user;
        zkaVar.d = null;
        zkaVar.j = z;
        return zkaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (zka.class == naVar.getClass()) {
                zka zkaVar = (zka) naVar;
                if (this.j == zkaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, zkaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (zkaVar.l == null) {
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
            if (obj != null && zka.class == obj.getClass()) {
                zka zkaVar = (zka) obj;
                int i = this.a;
                if (i == zkaVar.a) {
                    if (i != -1 || this.k == zkaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = km3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = zkaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = zkaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = km3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == zkaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, zkaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, zkaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, zkaVar.f) && this.h == zkaVar.h && this.i == zkaVar.i)) {
                                        if (this.a != 10 || this.p == zkaVar.p) {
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
