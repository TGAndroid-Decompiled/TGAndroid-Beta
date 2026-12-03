package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class zpb extends z07 {
    public final aqb g;

    public zpb(aqb aqbVar) {
        super((byte) 1);
        this.g = aqbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            MediaController.y().j0(s87Var, (float) ((j / 1000.0d) / s87Var.L0()));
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
        lka.D(i2);
        this.g.f();
        ol.d3(new ncb(this, (byte) 18));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != lka.I0) {
            MediaController y = MediaController.y();
            if (z) {
                i2 = 2;
            }
            y.m0(i2);
        }
        this.g.b.x0(lka.I0 ? 1 : 0);
        ol.d3(new ncb(this, (byte) 18));
    }

    @Override
    public final void S() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && s87Var.I3()) {
            MediaController.y().W(false);
        }
    }

    @Override
    public final void V() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null && s87Var.I3()) {
            MediaController.y().X();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.y().V((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        aqb aqbVar = this.g;
        if (equals) {
            lka.D((lka.N0 + 1) % 3);
            aqbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController y = MediaController.y();
            if (lka.I0) {
                i = 0;
            } else {
                i = 2;
            }
            y.m0(i);
            aqbVar.b.x0(lka.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.y().T(MediaController.y().v0, true);
    }

    @Override
    public final void n() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null) {
            aqb aqbVar = this.g;
            if (aqbVar.d != 0) {
                q(my6.p(new StringBuilder(), aqbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.y().U(s87Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        aqb aqbVar = this.g;
        n17 n17Var = aqbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) aqbVar.j.f(parseLong);
                    if (arrayList == null) {
                        aqbVar.e(new iya(this, str, bundle, (byte) 25), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) aqbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        aqbVar.d = parseLong;
                        yg7.s1(aqbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.y().p0(arrayList, (s87) arrayList.get(parseInt), 0L, false, null, 0L);
                        n17Var.v0(arrayList2);
                        if (uh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) aqbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = ix2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((a17) n17Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((a17) n17Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        aqb aqbVar = this.g;
        ArrayList arrayList = aqbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (uh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) aqbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-longValue);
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
