package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class wl1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public wl1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i = 0;
        switch (this.a) {
            case 0:
                an.h3(new io7((jm1) this.c, tL_error, tLObject, (TwoStepVerificationActivity) this.d, this.b, (byte) 6));
                return;
            case 1:
                an.h3(new fi((wg2) this.c, this.b, tLObject, (ggd) this.d, (byte) 12));
                return;
            case 2:
                an.h3(new io7((kp3) this.c, tL_error, tLObject, (String) this.d, this.b, (byte) 8));
                return;
            case 3:
                an.h3(new fi((f34) this.c, tLObject, (String) this.d, this.b, (byte) 16));
                return;
            case 4:
                an.h3(new fi((pl5) this.c, tLObject, (TLRPC.ChatFull) this.d, this.b, (byte) 20));
                return;
            case 5:
                jx6 jx6Var = (jx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    ulc ulcVar = (ulc) tLObject;
                    if (ulcVar.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < ulcVar.invites.size()) {
                            if (ulcVar.invites.get(i).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = ulcVar.invites.remove(i);
                                an.h3(new yw6(jx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                return;
                            }
                            i++;
                        }
                    }
                }
                tL_chatInviteExported = null;
                an.h3(new yw6(jx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                return;
            case 6:
                an.h3(new fi((q57) this.c, tL_error, tLObject, (String) this.d, this.b));
                return;
            case 7:
                an.h3(new fi((q57) this.c, tLObject, (SharedPreferences) this.d, this.b, (byte) 26));
                return;
            case 8:
                kq7 kq7Var = (kq7) this.c;
                kq7Var.getClass();
                an.h3(new fi(kq7Var, tLObject, this.b, (c1d) this.d, (byte) 28));
                return;
            case 9:
                an.h3(new y47((kq7) this.c, this.b, (wi8) this.d, (byte) 2));
                return;
            case 10:
                an.h3(new np7((op7) this.c, (int[]) this.d, tLObject, this.b, (byte) 0));
                return;
            case 11:
                an.h3(new np7((e18) this.c, (String) this.d, tLObject, this.b, (byte) 2));
                return;
            case 12:
                m18 m18Var = (m18) this.c;
                boolean z2 = this.b;
                m18Var.getClass();
                an.h3(new np7((Object) m18Var, tLObject, (Object) ((kp1) this.d), z2, (byte) 4));
                return;
            case 13:
                an.h3(new io7((p) this.c, tL_error, this.b, tLObject, (String) this.d, (byte) 16));
                return;
            case 14:
                oda odaVar = (oda) this.c;
                String str = (String) this.d;
                boolean z3 = this.b;
                fv6 fv6Var = odaVar.h;
                ArrayList arrayList = odaVar.g;
                int i2 = odaVar.m;
                if (tL_error == null) {
                    pic picVar = (pic) tLObject;
                    odaVar.n = str.toLowerCase();
                    kq7.w1(i2).q4(picVar.users, false);
                    kq7.w1(i2).j4(picVar.chats, false);
                    arrayList.clear();
                    fv6Var.b();
                    arrayList.addAll(picVar.participants);
                    long e = mfe.h(i2).e();
                    int size = picVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
                        long F1 = vh7.F1(channelParticipant.peer);
                        if (!z3 && F1 == e) {
                            arrayList.remove(channelParticipant);
                        } else {
                            fv6Var.k(F1, channelParticipant);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 15:
                Utilities.d.b(new io7((c4b) this.c, this.b, tLObject, tL_error, (y3b) this.d));
                return;
            default:
                an.h3(new np7((qnb) this.c, tLObject, this.b, (df) this.d));
                return;
        }
    }

    public wl1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
