package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class znb extends iz6 {
    public final aob g;

    public znb(aob aobVar) {
        super((byte) 1);
        this.g = aobVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            MediaController.z().k0(a77Var, (float) ((j / 1000.0d) / a77Var.L0()));
        }
    }

    @Override
    public final void M(int i) {
        int i2 = 2;
        if (i != 1) {
            if (i != 2 && i != 3) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        qia.D(i2);
        this.g.f();
        hl.d3(new qbb(this, (byte) 16));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != qia.J0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.s0(qia.J0 ? 1 : 0);
        hl.d3(new qbb(this, (byte) 16));
    }

    @Override
    public final void S() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && a77Var.I3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null && a77Var.I3()) {
            MediaController.z().Y();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        aob aobVar = this.g;
        if (equals) {
            qia.D((qia.O0 + 1) % 3);
            aobVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (qia.J0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            aobVar.b.s0(qia.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null) {
            aob aobVar = this.g;
            if (aobVar.d != 0) {
                q(uv6.q(new StringBuilder(), aobVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(a77Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        aob aobVar = this.g;
        wz6 wz6Var = aobVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) aobVar.j.f(parseLong);
                    if (arrayList == null) {
                        aobVar.e(new lwa(this, str, bundle, (byte) 25), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) aobVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        aobVar.d = parseLong;
                        ef7.s1(aobVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (a77) arrayList.get(parseInt), 0L, false, null, 0L);
                        wz6Var.q0(arrayList2);
                        if (ig3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) aobVar.h.f(parseLong);
                            if (user != null) {
                                str3 = wv2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((jz6) wz6Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) aobVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((jz6) wz6Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        aob aobVar = this.g;
        ArrayList arrayList = aobVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (ig3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) aobVar.h.f(longValue);
                    if (user == null) {
                        continue;
                    } else {
                        String str5 = user.first_name;
                        if (str5 != null) {
                            str3 = str5.toLowerCase();
                        } else {
                            str3 = null;
                        }
                        String str6 = user.last_name;
                        if (str6 != null) {
                            str4 = str6.toLowerCase();
                        } else {
                            str4 = null;
                        }
                        if ((str3 != null && str3.contains(lowerCase)) || (str4 != null && str4.contains(lowerCase))) {
                            q(longValue + "_0", null);
                            return;
                        }
                    }
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) aobVar.i.f(-longValue);
                    if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                        q(longValue + "_0", null);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
