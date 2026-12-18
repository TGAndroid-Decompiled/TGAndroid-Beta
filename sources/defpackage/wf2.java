package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class wf2 implements RequestDelegate {
    public final byte a;
    public final bg2 b;

    public wf2(bg2 bg2Var, byte b) {
        this.a = b;
        this.b = bg2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bg2 bg2Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                bg2 bg2Var2 = bg2Var;
                                bg2Var2.N = elapsedRealtime;
                                bg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ep7.s1(bg2Var2.C.a).k4(groupparticipants.users, false);
                                    ep7.s1(bg2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = bg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g31.a) {
                                            y40.q(bg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        v18.f(bg2Var2.C.a).k(168, Long.valueOf(bg2Var2.c), Long.valueOf(bg2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                bg2 bg2Var3 = bg2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    bg2Var3.b = groupcall.call;
                                    ep7.s1(bg2Var3.C.a).k4(groupcall.users, false);
                                    ep7.s1(bg2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    bg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                bg2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                bg2Var.getClass();
                if (tLObject != null) {
                    ep7.s1(bg2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                bg2Var.getClass();
                if (tLObject != null) {
                    ep7.s1(bg2Var.C.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                bg2Var.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                bg2 bg2Var2 = bg2Var;
                                bg2Var2.N = elapsedRealtime;
                                bg2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ep7.s1(bg2Var2.C.a).k4(groupparticipants.users, false);
                                    ep7.s1(bg2Var2.C.a).d4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = bg2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g31.a) {
                                            y40.q(bg2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        v18.f(bg2Var2.C.a).k(168, Long.valueOf(bg2Var2.c), Long.valueOf(bg2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                bg2 bg2Var3 = bg2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    bg2Var3.b = groupcall.call;
                                    ep7.s1(bg2Var3.C.a).k4(groupcall.users, false);
                                    ep7.s1(bg2Var3.C.a).d4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    bg2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                bg2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
