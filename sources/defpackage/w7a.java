package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class w7a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public znb l;
    public znb m;
    public ohc n;
    public ohc o;
    public View p;

    public w7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static w7a b(String str) {
        w7a w7aVar = new w7a(8, false);
        w7aVar.f = str;
        return w7aVar;
    }

    public static w7a c(TLRPC.User user, boolean z) {
        w7a w7aVar = new w7a(3, true);
        w7aVar.c = user;
        w7aVar.d = null;
        w7aVar.j = z;
        return w7aVar;
    }

    @Override
    public final boolean a(ka kaVar) {
        boolean z;
        boolean z2;
        if (this != kaVar) {
            if (w7a.class == kaVar.getClass()) {
                w7a w7aVar = (w7a) kaVar;
                if (this.j == w7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, w7aVar.g)) {
                            if (this.l == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (w7aVar.l == null) {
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
            if (obj != null && w7a.class == obj.getClass()) {
                w7a w7aVar = (w7a) obj;
                int i = this.a;
                if (i == w7aVar.a) {
                    if (i != -1 || this.k == w7aVar.k) {
                        if (i == 3) {
                            TLRPC.User user = this.c;
                            long j2 = 0;
                            if (user != null) {
                                j = user.id;
                            } else {
                                TLRPC.InputPeer inputPeer = this.d;
                                if (inputPeer != null) {
                                    j = uh3.m(inputPeer);
                                } else {
                                    j = 0;
                                }
                            }
                            TLRPC.User user2 = w7aVar.c;
                            if (user2 != null) {
                                j2 = user2.id;
                            } else {
                                TLRPC.InputPeer inputPeer2 = w7aVar.d;
                                if (inputPeer2 != null) {
                                    j2 = uh3.m(inputPeer2);
                                }
                            }
                            if (j != j2) {
                                return false;
                            }
                        }
                        int i2 = this.a;
                        if (i2 != 6 || this.e == w7aVar.e) {
                            if (i2 != 7 || TextUtils.equals(this.f, w7aVar.f)) {
                                if (this.a != 8 || TextUtils.equals(this.f, w7aVar.f)) {
                                    if (this.a != 9 || (TextUtils.equals(this.f, w7aVar.f) && this.h == w7aVar.h && this.i == w7aVar.i)) {
                                        if (this.a != 10 || this.p == w7aVar.p) {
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
