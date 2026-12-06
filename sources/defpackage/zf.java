package defpackage;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class zf implements td, pc6, xr5, a47, d47, ek7, ov2 {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public zf(ik ikVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ikVar;
        this.c = i;
        this.b = j;
    }

    @Override
    public final void a(String str) {
        ((oqa) this.d).J0(this.c, str, this.b);
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        kmb kmbVar = (kmb) this.d;
        s63 s63Var = (s63) obj;
        kmbVar.h.getClass();
        byte[] k3 = lff.k3(s63Var.a, s63Var.c);
        r48 r48Var = kmbVar.c;
        r48Var.L(k3.length, k3);
        kmbVar.a.e(k3.length, r48Var);
        long j = s63Var.b;
        int i = (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1));
        or4 or4Var = kmbVar.h;
        long j2 = this.b;
        if (i == 0) {
            if (or4Var.y == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        } else {
            long j3 = or4Var.y;
            if (j3 == Long.MAX_VALUE) {
                j2 += j;
            } else {
                j2 = j + j3;
            }
        }
        kmbVar.a.a(j2, this.c | 1, k3.length, 0, null);
    }

    @Override
    public final void c(in8 in8Var, l17 l17Var) {
        in8Var.p(((g47) this.d).f(l17Var, in8Var, this.c), this.b);
    }

    @Override
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        jkVar.n((ik) this.d, this.c, this.b);
    }

    @Override
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        long j;
        try {
            ys5 a = j41.a((IBinder) this.d);
            vs5 p = ys5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(tx6.a(l17Var.c, bundle));
            }
            ig9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                m27Var.t();
                i3 = m27Var.t.l0();
                m27Var.t();
                j = m27Var.t.k();
            } else {
                j = this.b;
            }
            return m27Var.o(l17Var, f, i3, j);
        } catch (RuntimeException e) {
            vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return yve.b(e);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                String str = "";
                if (j > 0) {
                    TLRPC.UserFull Y1 = qh7.s1(i2).Y1(uic.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str2 = Y1.about;
                        if (str2 != null) {
                            str = str2;
                        }
                        if (str.equals(trim)) {
                            ul.v1(editText);
                            wdVar.dismiss();
                            return;
                        }
                        Y1.about = trim;
                        yt7.f(i2).k(70, Long.valueOf(j), Y1);
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    yt7.e().k(298, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new sg2((byte) 0), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = qh7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str3 = N0.about;
                        if (str3 != null) {
                            str = str3;
                        }
                        if (str.equals(obj2)) {
                            ul.v1(editText);
                            wdVar.dismiss();
                            return;
                        }
                        N0.about = obj2;
                        yt7 f = yt7.f(i2);
                        Boolean bool = Boolean.FALSE;
                        f.k(33, N0, 0, bool, bool);
                    }
                    yt7.e().k(298, 2, Long.valueOf(j));
                    qh7 s1 = qh7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ua5(s1, N0, obj2, (byte) 20), 64);
                }
                wdVar.dismiss();
                return;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 != 5 && i2 != 4) {
                    edit.putInt("ChannelLed", 0);
                } else {
                    edit.putInt("ReactionsLed", 0);
                }
                edit.commit();
                runnable.run();
                return;
        }
    }

    @Override
    public final void y(org.telegram.messenger.ImageReceiver r4, boolean r5, boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf.y(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public zf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public zf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public zf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
