package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xja extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public i1c l;
    public i1c m;
    public ovc n;
    public ovc o;
    public View p;

    public xja(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static xja b(String str) {
        xja xjaVar = new xja(8, false);
        xjaVar.f = str;
        return xjaVar;
    }

    public static xja c(TLRPC.User user, boolean z) {
        xja xjaVar = new xja(3, true);
        xjaVar.c = user;
        xjaVar.d = null;
        xjaVar.j = z;
        return xjaVar;
    }

    @Override
    public final boolean a(na naVar) {
        boolean z;
        boolean z2;
        if (this != naVar) {
            if (xja.class == naVar.getClass()) {
                xja xjaVar = (xja) naVar;
                if (this.j == xjaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, xjaVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (xjaVar.l == null) {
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
            if (obj != null && xja.class == obj.getClass()) {
                xja xjaVar = (xja) obj;
                int i = this.a;
                if (i == xjaVar.a) {
                    if (i != -1 || this.k == xjaVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = im3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = xjaVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = xjaVar.d;
                                if (inputPeer2 != null) {
                                    j2 = im3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == xjaVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, xjaVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, xjaVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, xjaVar.f) && this.h == xjaVar.h && this.i == xjaVar.i)) {
                                        if (this.a != 10 || this.p == xjaVar.p) {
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
