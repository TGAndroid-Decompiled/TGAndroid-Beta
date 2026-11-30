package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class zc2 implements RequestDelegate {
    public final byte a;
    public final ed2 b;

    public zc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ef7.s1(ed2Var2.C.a).j4(groupparticipants.users, false);
                                    ef7.s1(ed2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ed2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        lq7.f(ed2Var2.C.a).k(166, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ed2 ed2Var3 = ed2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ed2Var3.b = groupcall.call;
                                    ef7.s1(ed2Var3.C.a).j4(groupcall.users, false);
                                    ef7.s1(ed2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ed2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                ed2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                ed2Var.getClass();
                if (tLObject != null) {
                    ef7.s1(ed2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 2:
                ed2Var.getClass();
                if (tLObject != null) {
                    ef7.s1(ed2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                ed2Var.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ef7.s1(ed2Var2.C.a).j4(groupparticipants.users, false);
                                    ef7.s1(ed2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ed2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        lq7.f(ed2Var2.C.a).k(166, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ed2 ed2Var3 = ed2Var;
                                if (z) {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ed2Var3.b = groupcall.call;
                                    ef7.s1(ed2Var3.C.a).j4(groupcall.users, false);
                                    ef7.s1(ed2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ed2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    return;
                                }
                                ed2Var3.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
