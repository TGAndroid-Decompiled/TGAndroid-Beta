package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class yc2 implements RequestDelegate {
    public final byte a;
    public final dd2 b;

    public yc2(dd2 dd2Var, byte b) {
        this.a = b;
        this.b = dd2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dd2 dd2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                dd2 dd2Var2 = dd2Var;
                                dd2Var2.N = elapsedRealtime;
                                dd2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ce7.s1(dd2Var2.C.a).j4(groupparticipants.users, false);
                                    ce7.s1(dd2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = dd2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(dd2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ep7.f(dd2Var2.C.a).k(167, Long.valueOf(dd2Var2.c), Long.valueOf(dd2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                dd2 dd2Var3 = dd2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    dd2Var3.b = groupcall.call;
                                    ce7.s1(dd2Var3.C.a).j4(groupcall.users, false);
                                    ce7.s1(dd2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    dd2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                dd2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                dd2Var.getClass();
                if (tLObject != null) {
                    ce7.s1(dd2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                dd2Var.getClass();
                if (tLObject != null) {
                    ce7.s1(dd2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                dd2Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                dd2 dd2Var2 = dd2Var;
                                dd2Var2.N = elapsedRealtime;
                                dd2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ce7.s1(dd2Var2.C.a).j4(groupparticipants.users, false);
                                    ce7.s1(dd2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = dd2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(dd2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        ep7.f(dd2Var2.C.a).k(167, Long.valueOf(dd2Var2.c), Long.valueOf(dd2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                dd2 dd2Var3 = dd2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    dd2Var3.b = groupcall.call;
                                    ce7.s1(dd2Var3.C.a).j4(groupcall.users, false);
                                    ce7.s1(dd2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    dd2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                dd2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
